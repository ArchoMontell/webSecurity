package edu.prydatkin.websecurity.security;


/*
    @author demxnplaya
    @project   webSecurity
    @class  UserDetailsServiceImpl
    @version  1.0.0 
    @since 11/30/2025 - 17.44
    
*/

import edu.prydatkin.websecurity.user.Role;
import edu.prydatkin.websecurity.user.User;
import edu.prydatkin.websecurity.user.UserRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Component
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository repository;
//    private final PasswordEncoder passwordEncoder;
//
//    @PostConstruct
//    void init() {
//      User user = User.builder()
//              .firstName("John")
//              .lastName("Lennon")
//              .email("john@mail.com")
//              .password(passwordEncoder.encode("password"))
//              .enabled(true)
//              .accountLocked(false)
//              .roles(List.of(Role.USER))
//              .build();
//     repository.save(user);
//  }

    @Override
    public UserDetails loadUserByUsername(String userEmail) throws UsernameNotFoundException {
        return repository.findByEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("user not found"));
    }
}
