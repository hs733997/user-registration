package com.punyawati.userregistration.service.implementation;

import com.punyawati.userregistration.entity.RegisteredUserDetails;
import com.punyawati.userregistration.repository.RegistrationRepository;
import com.punyawati.userregistration.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private RegistrationRepository registrationRepository;
    @Override
    public void save(RegisteredUserDetails entity) {
        registrationRepository.save(entity);
    }

    @Override
    public void saveAll(List<RegisteredUserDetails> entities) {
        registrationRepository.saveAll(entities);
    }

    @Override
    public void deleteAll() {
        registrationRepository.deleteAll();
    }

    @Override
    public RegisteredUserDetails getUserById(Integer id) {
        return registrationRepository.findById(id).get();
    }
}
