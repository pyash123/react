package com.ecommerce.backend.config;

import com.ecommerce.backend.model.Product;
import com.ecommerce.backend.model.User;
import com.ecommerce.backend.repository.ProductRepository;
import com.ecommerce.backend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(ProductRepository productRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() == 0) {
                User admin = new User("admin", "admin@ecommerce.com", passwordEncoder.encode("admin123"), "Admin", "User");
                admin.setRole(User.Role.ADMIN);
                userRepository.save(admin);

                User customer = new User("john", "john@example.com", passwordEncoder.encode("password"), "John", "Doe");
                userRepository.save(customer);
            }

            if (productRepository.count() == 0) {
                productRepository.save(new Product(
                    "Wireless Bluetooth Headphones",
                    "Premium noise-cancelling wireless headphones with 30-hour battery life, comfortable over-ear design, and crystal-clear audio quality.",
                    new BigDecimal("79.99"),
                    "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400",
                    "Electronics",
                    50
                ));
                productRepository.save(new Product(
                    "Smartphone Stand & Charger",
                    "Adjustable aluminum smartphone stand with built-in wireless charging pad. Compatible with all Qi-enabled devices.",
                    new BigDecimal("34.99"),
                    "https://images.unsplash.com/photo-1586953208270-767889fa9b0e?w=400",
                    "Electronics",
                    100
                ));
                productRepository.save(new Product(
                    "Classic Leather Backpack",
                    "Handcrafted genuine leather backpack with laptop compartment, multiple pockets, and vintage brass buckles.",
                    new BigDecimal("129.99"),
                    "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=400",
                    "Fashion",
                    30
                ));
                productRepository.save(new Product(
                    "Running Shoes Pro",
                    "Lightweight performance running shoes with responsive cushioning, breathable mesh upper, and durable rubber outsole.",
                    new BigDecimal("119.99"),
                    "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400",
                    "Fashion",
                    45
                ));
                productRepository.save(new Product(
                    "Organic Green Tea Set",
                    "Premium Japanese organic green tea collection with 5 varieties, ceramic teapot, and two matching cups.",
                    new BigDecimal("49.99"),
                    "https://images.unsplash.com/photo-1556679343-c7306c1976bc?w=400",
                    "Food & Drinks",
                    80
                ));
                productRepository.save(new Product(
                    "Smart Fitness Watch",
                    "Advanced fitness tracker with heart rate monitor, GPS, sleep tracking, and 7-day battery life. Water-resistant to 50m.",
                    new BigDecimal("199.99"),
                    "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=400",
                    "Electronics",
                    25
                ));
                productRepository.save(new Product(
                    "Yoga Mat Premium",
                    "Extra-thick non-slip yoga mat made from eco-friendly TPE material. Includes carrying strap and alignment guides.",
                    new BigDecimal("39.99"),
                    "https://images.unsplash.com/photo-1601925260368-ae2f83cf8b7f?w=400",
                    "Sports",
                    60
                ));
                productRepository.save(new Product(
                    "Stainless Steel Water Bottle",
                    "Double-wall vacuum insulated water bottle that keeps drinks cold for 24h or hot for 12h. BPA-free, 750ml capacity.",
                    new BigDecimal("24.99"),
                    "https://images.unsplash.com/photo-1602143407151-7111542de6e8?w=400",
                    "Sports",
                    120
                ));
                productRepository.save(new Product(
                    "Desk Lamp LED",
                    "Modern LED desk lamp with 5 brightness levels, 3 color temperatures, USB charging port, and flexible gooseneck design.",
                    new BigDecimal("44.99"),
                    "https://images.unsplash.com/photo-1507473885765-e6ed057ab6fe?w=400",
                    "Home",
                    40
                ));
                productRepository.save(new Product(
                    "Bestselling Novel Collection",
                    "Curated collection of 5 bestselling fiction novels from award-winning authors. Hardcover edition with premium binding.",
                    new BigDecimal("59.99"),
                    "https://images.unsplash.com/photo-1544947950-fa07a98d237f?w=400",
                    "Books",
                    35
                ));
                productRepository.save(new Product(
                    "Mechanical Keyboard RGB",
                    "Full-size mechanical gaming keyboard with Cherry MX switches, per-key RGB backlighting, and detachable wrist rest.",
                    new BigDecimal("89.99"),
                    "https://images.unsplash.com/photo-1595225476474-87563907a212?w=400",
                    "Electronics",
                    55
                ));
                productRepository.save(new Product(
                    "Scented Candle Set",
                    "Set of 4 hand-poured soy wax candles in lavender, vanilla, sandalwood, and ocean breeze. 40-hour burn time each.",
                    new BigDecimal("29.99"),
                    "https://images.unsplash.com/photo-1602607688679-92285e398972?w=400",
                    "Home",
                    70
                ));
            }
        };
    }
}
