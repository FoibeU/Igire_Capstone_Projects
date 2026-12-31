package com.example.demo.service;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Service
public class JwtAuthenticationFilter  extends OncePerRequestFilter {
    private CustomUserDetailService userDetailService;
    private JwtService jwtService;

public JwtAuthenticationFilter(CustomUserDetailService userDetailService,JwtService jwtService){
    this.userDetailService=userDetailService;
    this.jwtService=jwtService;
}


    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        //1.GET AUTHORISATION HEADER
        //---------------------------
        final String authHeader = request.getHeader("Authorisation");
        //2.IF THERE IS NO BEARER, MOVE ON OTHER FILTER
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }
        //3. Extract the token(remove "Bearer" , and the user email)
        final String jwt = authHeader.substring(7);
        final String userEmail = jwtService.extractUserName(jwt);

        // If We find that the user is not authenticated yet
        UserDetails userDetails;
        if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            userDetails = this.userDetailService.loadUserByUsername(userEmail);

            // validate token and set  authentication in spring security
            if (jwtService.validateToken(userDetails.getUsername(), jwt)) {
                //UserNamePasswordAuthenticationToken

            }
        }


    }


}
