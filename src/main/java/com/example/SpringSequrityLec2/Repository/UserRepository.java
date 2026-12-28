package com.example.SpringSequrityLec2.Repository;

import com.example.SpringSequrityLec2.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User> findByUserName(String UserName);
}
