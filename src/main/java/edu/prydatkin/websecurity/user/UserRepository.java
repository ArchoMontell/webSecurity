package edu.prydatkin.websecurity.user;


/*
    @author demxnplaya
    @project   webSecurity
    @class  UserRepository
    @version  1.0.0 
    @since 11/30/2025 - 17.42
    
*/

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByEmail(String email);
}