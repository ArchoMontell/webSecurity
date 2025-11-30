package edu.prydatkin.websecurity.auth;


/*
    @author demxnplaya
    @project   webSecurity
    @class  AuthenticationResponse
    @version  1.0.0 
    @since 11/30/2025 - 16.11
    
*/

import lombok.*;

@Builder
@Getter
@Setter
public class AuthenticationResponse {
    private String token;
}