package com.smartvol.config;
import com.smartvol.model.AppUser; import com.smartvol.repo.UserRepository;
import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration
public class DataInitializer {
 @Bean CommandLineRunner createDemoAdmin(UserRepository users, PasswordEncoder encoder) {
  return args -> { if (!users.existsByEmail("admin@smartvol.org")) {
   AppUser u=new AppUser(); u.setName("SmartVol Admin"); u.setEmail("admin@smartvol.org");
   u.setPassword(encoder.encode("ChangeMe123!")); u.setRole("ADMIN"); users.save(u);
  }};
 }
}
