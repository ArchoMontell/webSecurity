package edu.prydatkin.websecurity.config;


/*
    @author demxnplaya
    @project   webSecurity
    @class  AuditorAwareImpl
    @version  1.0.0 
    @since 11/22/2025 - 14.20
    
*/


import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

public class AuditorAwareImpl implements AuditorAware<String> {
    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of(System.getProperty("user.name"));
    }
}
