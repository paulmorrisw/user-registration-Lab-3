package com.elkabani.userregistration;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final NotificationService notificationService;

    public UserService(UserRepository userRepository,
                       NotificationService notificationService) {
        this.userRepository = userRepository;
        this.notificationService = notificationService;
    }

    public void registerUser(User user) {

        //Ensure valid user passed
        if (user == null || user.getEmail() == null || user.getEmail().isBlank()) {
            System.out.println("Registration failed: a valid email is required.");
            return;
        }

        //Duplicate protection
        if (userRepository.findByEmail(user.getEmail()) != null) {
            System.out.println("Duplicate email rejected: " + user.getEmail()
                    + " is already registered.");
            return;
        }

        userRepository.save(user);

        notificationService.send(
                "Hello " + user.getName() + ", your registration is complete.",
                user.getEmail());

        System.out.println("Registration successful for " + user.getEmail());
    }
}