package com.punyawati.userregistration.service;

import com.punyawati.userregistration.entity.RegisteredUserDetails;

import java.util.List;

public interface UserService {

    void save(RegisteredUserDetails entity);
    void saveAll(List<RegisteredUserDetails> entities);
    void deleteAll();
    RegisteredUserDetails getUserById(Integer id);
}
