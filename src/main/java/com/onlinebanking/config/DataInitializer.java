package com.onlinebanking.config;

import com.onlinebanking.entity.*;
import com.onlinebanking.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.util.Set;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final CustomerRepository customerRepository;
    private final EmployeeRepository employeeRepository;
    private final BranchRepository branchRepository;
    private final PasswordEncoder encoder;

    @Override
    public void run(String... args) {
        // Create roles
        Role adminRole = getOrCreateRole("ROLE_ADMIN");
        Role customerRole = getOrCreateRole("ROLE_CUSTOMER");
        Role employeeRole = getOrCreateRole("ROLE_EMPLOYEE");

        // Create head office branch
        Branch branch = null;
        if (branchRepository.count() == 0) {
            branch = branchRepository.save(Branch.builder()
                .branchId("BR001").branchName("Head Office")
                .ifscCode("SBNK0001").address("123 Main Street")
                .city("Mumbai").state("Maharashtra").manager("Admin").active(true).build());
            log.info("Head Office branch created");
        } else {
            branch = branchRepository.findAll().get(0);
        }

        // Create admin user
        if (!userRepository.existsByUsername("admin")) {
            User adminUser = userRepository.save(User.builder()
                .username("admin").email("admin@smartbank.com")
                .password(encoder.encode("Admin@123")).enabled(true)
                .accountNonLocked(true).roles(Set.of(adminRole)).build());
            Employee emp = employeeRepository.save(Employee.builder()
                .employeeId("EMP001").fullName("System Administrator")
                .email("admin@smartbank.com").mobileNumber("9000000001")
                .designation("Administrator").joiningDate(LocalDate.now())
                .branch(branch).user(adminUser).active(true).build());
            log.info("Admin user created: admin / Admin@123");
        }

        // Create demo customer
        if (!userRepository.existsByUsername("customer1")) {
            User custUser = userRepository.save(User.builder()
                .username("customer1").email("customer@smartbank.com")
                .password(encoder.encode("Customer@123")).enabled(true)
                .accountNonLocked(true).roles(Set.of(customerRole)).build());
            customerRepository.save(Customer.builder()
                .customerId("CUST001").fullName("Rahul Sharma")
                .email("customer@smartbank.com").mobileNumber("9876543210")
                .aadhaarNumber("123456789012").panNumber("ABCDE1234F")
                .gender(Customer.Gender.MALE).dateOfBirth(LocalDate.of(1990, 1, 15))
                .address("456 Park Avenue").city("Delhi").state("Delhi").pincode("110001")
                .kycStatus(Customer.KycStatus.VERIFIED).user(custUser).build());
            log.info("Customer user created: customer1 / Customer@123");
        }

        // Create demo employee
        if (!userRepository.existsByUsername("employee1")) {
            User empUser = userRepository.save(User.builder()
                .username("employee1").email("employee@smartbank.com")
                .password(encoder.encode("Employee@123")).enabled(true)
                .accountNonLocked(true).roles(Set.of(employeeRole)).build());
            employeeRepository.save(Employee.builder()
                .employeeId("EMP002").fullName("Priya Patel")
                .email("employee@smartbank.com").mobileNumber("9111111111")
                .designation("Relationship Manager").joiningDate(LocalDate.now())
                .branch(branch).user(empUser).active(true).build());
            log.info("Employee user created: employee1 / Employee@123");
        }
    }

    private Role getOrCreateRole(String name) {
        return roleRepository.findByName(name).orElseGet(() ->
            roleRepository.save(new Role(null, name)));
    }
}
