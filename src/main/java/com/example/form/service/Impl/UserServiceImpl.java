package com.example.form.service.Impl;

import com.example.form.model.User;
import com.example.form.repository.UserRepository;
import com.example.form.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    User user;

    @Autowired
    UserRepository userRepository;

    @Override
    public User getUser(String firstname, String lastname, int age, String occupation) {
        //        user.setId(id);
        user.setFirstname(firstname);
        user.setLastname(lastname);
        user.setAge(age);
        user.setOccupation(occupation);

        userRepository.save(user);
        return user;
    }
}
