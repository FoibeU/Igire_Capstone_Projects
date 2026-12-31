package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import lombok.NonNull;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailService implements UserDetailsService{
   private  UserRepository userRepository;

   public CustomUserDetailService(UserRepository userRepository){
       this.userRepository=userRepository;
   }

    @Override
    public UserDetails loadUserByUsername(@NonNull String email) throws UsernameNotFoundException {
       User user;
       try{
           user= userRepository.findUserByEmail(email).orElseThrow(()->new UsernameNotFoundException((email+"user not found")));
       }catch (Exception e){
           throw new UsernameNotFoundException(e.getMessage());
       }

       SimpleGrantedAuthority authority=new SimpleGrantedAuthority("ROLE_"+ user.getRole().name());



        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getEmail())
                .password(user.getPasswordHash())
                .authorities(authority)
                .build();
    }
}
