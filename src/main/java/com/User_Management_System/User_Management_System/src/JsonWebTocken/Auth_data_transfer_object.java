package com.User_Management_System.User_Management_System.src.JsonWebTocken;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.springframework.core.StandardReflectionParameterNameDiscoverer;
import org.springframework.security.core.GrantedAuthority;

import java.util.List;
import java.util.UUID;

@Builder
@Getter
@Setter
public class Auth_data_transfer_object {
    private UUID id;
    private String email;
    private List<GrantedAuthority> roles;
}
