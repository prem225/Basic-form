package com.example.form.service;

import com.example.form.model.User;

public interface UserService {
    User getUser(String firstname, String lastname, int age, String occupation);
}
