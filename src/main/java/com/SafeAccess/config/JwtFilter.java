package com.SafeAccess.config;

import com.SafeAccess.entity.User;
import com.SafeAccess.repository.UserRepository;
import com.SafeAccess.services.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Optional;

@Component
public class JwtFilter extends OncePerRequestFilter {
    private JwtService jwtService;
    private UserRepository userRepository;

    public JwtFilter(JwtService jwtService, UserRepository userRepository) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String token = request.getHeader("Authorization");
        if (token != null && token.startsWith("Bearer ")){
            String jwtToken = token.substring(8, token.length());
            String username = jwtService.getUsername(jwtToken);
            Optional<User> byUsername = userRepository.findByUsername(username);
            if (byUsername.isPresent()){
                User user = byUsername.get();

                UsernamePasswordAuthenticationToken
                        authenticationToken = new UsernamePasswordAuthenticationToken(
                                user,
                        null,
                        null);

                authenticationToken.setDetails(new WebAuthenticationDetails(request));
            }

        }
        filterChain.doFilter(request,response);
    }
}
