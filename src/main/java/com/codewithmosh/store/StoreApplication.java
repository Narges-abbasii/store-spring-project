package com.codewithmosh.store;

import com.codewithmosh.store.entities.Address;
import com.codewithmosh.store.entities.Profile;
import com.codewithmosh.store.entities.Tag;
import com.codewithmosh.store.entities.User;
import com.codewithmosh.store.repositories.UserRepository;
import com.codewithmosh.store.services.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import java.math.BigDecimal;

@SpringBootApplication
public class StoreApplication {

	public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(StoreApplication.class, args);
        var service = context.getBean(UserService.class);
//        service.persistRelated();
//        service.deleteRelated();
//        service.manageProducts();
//        service.updateProductPrices();
//        service.fetchProducts();
//        service.fetchUser();
//        service.fetchUsers();
//        service.fetchProducts();
//        service.printLoyalProfiles();
//        service.fetchProducts();
//        service.findProductsByCriteria();
//        service.fetchProductsBySpecifications("prod", BigDecimal.valueOf(1), null);
//        service.fetchSortedProducts();
        service.fetchPaginatedProducts(0, 10);

//        service.fetchAddress();
//        service.showEntityStates();
//        service.showRelatedEntities();
//        var repository = context.getBean(UserRepository.class);
//        repository.deleteById(1L);
//        repository.findAll().forEach( u -> System.out.println(u.getEmail()));
//        var user = repository.findById(1L).orElseThrow();
//        System.out.println(user.getEmail());
//        var user = User.builder()
//                .name("John")
//                .email("john@example.com")
//                .password("password")
//                .build();
//        repository.save(user);
//        var address = Address.builder()
//                .street("street")
//                .city("city")
//                .state("state")
//                .zip("zip")
//                .build();
//        user.getAddresses().add(address);
//        address.setUser(user);
//        user.addAddress(address);
//        System.out.println(user);

//        user.addTag("tag1");
//        System.out.println(user);

//        var profile = Profile.builder()
//                .bio("bio")
//                .build();
//        user.setProfile(profile);
//        profile.setUser(user);
//        System.out.println(user);


//        var user = new User(1L, "name", "email", "password");
//        user.setName("John");
//        user.setPassword("1234");
//        user.setEmail("john@example.com");
//		ConfigurableApplicationContext context = SpringApplication.run(StoreApplication.class, args);
//        ApplicationContext context = SpringApplication.run(StoreApplication.class, args);
//        var orderService = context.getBean(OrderService.class);
//        var userService = context.getBean(UserService.class);
//        userService.registerUser(new User(1L, "narges@gmail.com", "12345", "narges"));
//        userService.registerUser(new User(1L, "narges@gmail.com", "12345", "narges"));

//        var manager = context.getBean(NotificationManager.class);
//        manager.sendNotification("This is a test");
//        var orderService = new OrderService(new StripePaymentService());
//        var orderService = new OrderService();
//        orderService.setPaymentService(new PayPalPaymentService());
//        orderService.placeOrder();
	}

}
