package com.mitocode.serviceImpl;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class AuthServiceImpl {

    public boolean hasAccess(String path){
        boolean rpta = false;
        String methodRole = switch (path) {
            case "findAll" -> "ADMIN";
            case "findById" -> "USER,DBA";
            default -> "";
        };
        String methodRoles[] = methodRole.split(",");
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        for (GrantedAuthority gra : auth.getAuthorities()) {
            String rolUser = gra.getAuthority();
            if (Arrays.stream(methodRoles).anyMatch(rolUser::equalsIgnoreCase)) {
                rpta = true;
            }
        }
        return rpta;
    }
}