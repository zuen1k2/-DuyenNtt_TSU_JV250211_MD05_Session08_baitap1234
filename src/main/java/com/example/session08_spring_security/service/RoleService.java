package com.example.session08_spring_security.service;

import com.example.session08_spring_security.model.entity.Role;
import com.example.session08_spring_security.repository.RoleRepository;
import com.example.session08_spring_security.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoleService {
    @Autowired
    private RoleRepository roleRepository;
    public Role findByRoleName (String roleName){
        return roleRepository.findByRoleName(roleName);
    }

}
