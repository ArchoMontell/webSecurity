package edu.prydatkin.websecurity.config;


/*
    @author demxnplaya
    @project   webSecurity
    @class  AuditionConfig
    @version  1.0.0 
    @since 11/22/2025 - 14.24
    
*/

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@EnableMongoAuditing
@Configuration
public class AuditionConfig {

    @Bean
    public AuditorAware<String> auditorAware() {
        return new AuditorAwareImpl();
    }


}
