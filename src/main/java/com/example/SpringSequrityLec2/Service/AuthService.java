package com.example.SpringSequrityLec2.Service;

import com.example.SpringSequrityLec2.Dto.UserRegisterRequestDto;
import com.example.SpringSequrityLec2.Dto.UserRegisterResponseDto;
import com.example.SpringSequrityLec2.Entity.User;
import com.example.SpringSequrityLec2.Repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthService(UserRepository userRepository){
        this.userRepository = userRepository;
    }
    public UserRegisterResponseDto register(UserRegisterRequestDto registerRequestDto){
        User user = new User();
        user.setUserName(registerRequestDto.getUserName());

        String encodedPassword = passwordEncoder.encode(registerRequestDto.getPassword());

        user.setPassword(encodedPassword);
        user.setEnabled(true);
        userRepository.save(user);

        UserRegisterResponseDto responseDto = new UserRegisterResponseDto();

        responseDto.setUsername(user.getUserName());
        responseDto.setMessage("User saved Successfully");

        return responseDto;
    }
//    public Boolean login(UserRegisterRequestDto registerRequestDto) {
//        Optional<User> userOptional = userRepository.findByUserName(
//                registerRequestDto.getUserName());
//
//        User user = userOptional.get();
//
//        String encodedPassword = user.getPassword();
//
//        return passwordEncoder.matches(
//                registerRequestDto.getPassword(),
//                encodedPassword
//        );



}
