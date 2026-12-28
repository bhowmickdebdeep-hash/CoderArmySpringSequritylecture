package com.example.SpringSequrityLec2.Service;

import com.example.SpringSequrityLec2.Entity.Role;
import com.example.SpringSequrityLec2.Repository.RoleRepository;
import org.springframework.stereotype.Service;

@Service
public class RoleService {

    private RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository){
        this.roleRepository = roleRepository;
    }

    public Role addRole(Role role){

        if (role.getEnabled() == null) {
            role.setEnabled(true);
        }

        return roleRepository.save(role);
    }
}
