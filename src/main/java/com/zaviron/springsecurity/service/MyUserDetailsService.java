package com.zaviron.springsecurity.service;

import com.zaviron.springsecurity.model.UserPrincipal;
import com.zaviron.springsecurity.model.Users;
import com.zaviron.springsecurity.repo.UserRepo;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsPasswordService;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService ,UserDetailsPasswordService {
    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user=userRepo.findByUsername(username);

        if (user==null) {
            System.out.println("User Not Found");
            throw new UsernameNotFoundException("User Not Found");
        }
      return new UserPrincipal(user);
    }

    @Override
    public UserDetails updatePassword(UserDetails user, @Nullable String newPassword) {
        return null;
    }
}
