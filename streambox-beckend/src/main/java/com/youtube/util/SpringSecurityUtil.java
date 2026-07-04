package com.youtube.util;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import com.youtube.config.security.CustomUserDetails;

import java.util.ArrayList;
import java.util.List;

public class SpringSecurityUtil {

    public static Integer getCurrentProfileId(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        return userDetails.getId();
    }

    /**
     * getCurrentProfileId() bilan bir xil, lekin login qilmagan (mehmon)
     * foydalanuvchi uchun xato tashlamaydi — shunchaki null qaytaradi.
     * Login shart bo'lmagan ("public") endpointlarda shuni ishlating.
     */
    public static Integer getCurrentProfileIdOrNull(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof CustomUserDetails)) {
            return null;
        }
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        return userDetails.getId();
    }

    public static List<String> getCurrentProfileRoles(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

//        Collections<? extends GrantedAuthority> roles = userDetails.getAuthorities();
        List<String> roles = new ArrayList<>();
        for (GrantedAuthority authority : userDetails.getAuthorities()) {
            roles.add(authority.getAuthority());
        }
        return roles;
    }
}