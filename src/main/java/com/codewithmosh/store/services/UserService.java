package com.codewithmosh.store.services;

import com.codewithmosh.store.entities.Address;
import com.codewithmosh.store.entities.Product;
import com.codewithmosh.store.entities.User;
import com.codewithmosh.store.repositories.*;
import com.codewithmosh.store.repositories.specifications.ProductSpec;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@AllArgsConstructor
public class UserService {
    private final CategoryRepository categoryRepository;
    private UserRepository userRepository;
    private final EntityManager entityManager;
    private final ProfileRepository profileRepository;
    private final AddressRepository addressRepository;
    private final ProductRepository productRepository;

    @Transactional()
    public void showEntityStates(){
        var user = User.builder()
                .name("John")
                .email("john.deo@example.com")
                .password("password")
                .build();
        if (entityManager.contains(user))
            System.out.println("Persistent");

        else
            System.out.println("Transient/ Detached");

        userRepository.save(user);

        if (entityManager.contains(user))
            System.out.println("Persistent");

        else
            System.out.println("Transient/ Detached");
    }

    @Transactional()
    public void showRelatedEntities(){
        var user = userRepository.findById(2L).orElseThrow();
        System.out.println(user.getEmail());
        var profile = profileRepository.findById(2L).orElseThrow();
        System.out.println(profile.getBio());
        System.out.println(profile.getUser().getEmail());
    }
    
    public void fetchAddress() {
        var address = addressRepository.findById(1L).orElseThrow();
    }

    public void persistRelated() {
        var user = User.builder()
                .name("John")
                .email("john.deo@example.com")
                .password("password")
                .build();
        var address = Address.builder()
                .street("123 Main St")
                .city("Main St")
                .state("Main St")
                .zip("12345")
                .build();
        user.addAddress(address);
        userRepository.save(user);

    }

    @Transactional
    public void deleteRelated() {
//        userRepository.deleteById(1L);
        var user = userRepository.findById(2L).orElseThrow();
        var address = user.getAddresses().getFirst();
        user.removeAddress(address);
        userRepository.save(user);
    }

    @Transactional
    public void manageProducts(){
//        // step 3
//        var user = userRepository.findById(2L).orElseThrow();
//        var products = productRepository.findAll();
//        products.forEach(user::addFavoriteProduct);
//        userRepository.save(user);

        // step 4
        productRepository.deleteById(2L);
//        var category = new Category("Category 1");
//        var category = categoryRepository.findById((byte) 1).orElseThrow();
//        var product = Product.builder()
//                .name("Product 1")
//                .description("Description 1")
//                .price(BigDecimal.valueOf(10.99))
//                .category(category)
//                .build();
//        var product = Product.builder()
//                .name("Product 2")
//                .description("Description 2")
//                .price(BigDecimal.valueOf(10.99))
//                .category(category)
//                .build();
//        productRepository.save(product);

    }

    @Transactional
    public void updateProductPrices() {
        productRepository.updatePriceByCategory(BigDecimal.valueOf(10), (byte)1);
    }

    @Transactional
    public void fetchProducts() {
//        var products = productRepository.findByCategory(new Category((byte)1));
//        var products = productRepository.findProducts(BigDecimal.valueOf(1), BigDecimal.valueOf(15));
//        products.forEach(System.out::println);
        var product = new Product();
        product.setName("product");
        var matcher = ExampleMatcher.matching()
                .withIncludeNullValues()
                .withIgnorePaths("id", "description")
                .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING);

        var example = Example.of(product, matcher);
        var products = productRepository.findAll(example);
       products.forEach(System.out::println);
    }

    public void findProductsByCriteria() {
        var products = productRepository.findProductsByCriteria("prod", BigDecimal.valueOf(1), null);
        products.forEach(System.out::println);
    }

    public void fetchProductsBySpecifications(String name, BigDecimal minPrice, BigDecimal maxPrice) {
        Specification<Product> spec= Specification.not(null);

        if (name != null) {
           spec = spec.and(ProductSpec.hasName(name));
        }
        if (minPrice != null) {
            spec = spec.and(ProductSpec.hasPriceLessThanOrEqualTo(minPrice));
        }
        if (maxPrice != null) {
            spec = spec.and(ProductSpec.hasPriceGreaterThanOrEqualTo(maxPrice));
        }
        productRepository.findAll(spec).forEach(System.out::println);
    }

    @Transactional
    public void fetchUsers() {
//        var user = userRepository.findByEmail("narges@gmail.com").orElseThrow();
//        System.out.println(user);
        var users = userRepository.findAllWithAddresses();
        users.forEach( u -> {
            System.out.println(u);
            u.getAddresses().forEach(System.out::println);
        });
    }

    public void fetchSortedProducts() {
        var sort = Sort.by("name").and(Sort.by("price").descending());
        productRepository.findAll(sort).forEach(System.out::println);
    }

    public void fetchPaginatedProducts(int pageNumber, int pageSize) {
        PageRequest pageRequest = PageRequest.of(pageNumber, pageSize);
        Page<Product> page = productRepository.findAll(pageRequest);
        var products = page.getContent();
        products.forEach(System.out::println);

        var totalPages = page.getTotalPages();
        var totalElements = page.getTotalElements();
        System.out.printf("Total Pages: " + totalPages);
        System.out.printf("Total Elements: " + totalElements);
    }

    @Transactional
    public void printLoyalProfiles() {
        var users = userRepository.findLoyalUsers(2);
        users.forEach(p -> System.out.println(p.getId() + ": " + p.getEmail() ));
    }
}
