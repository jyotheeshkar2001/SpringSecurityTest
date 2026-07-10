package com.example.SpringSecurityTest.JWTUtil;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JWTFilter extends OncePerRequestFilter {

	@Autowired
	private JWTUtil util;
	
	@Autowired
	private UserDetailsService userdetailsService;
	
	

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		System.out.println("JWT Filter Called");
		String authHeader=request.getHeader("Authorization");
		System.out.println("Authorization Header = " + authHeader);
		
		if(authHeader==null || !authHeader.startsWith("Bearer ")) {
			
			
			filterChain.doFilter(request, response);
			return;
		}
		
		
		String token=authHeader.substring(7);
		String username=util.extractUsername(token);
		
		System.out.println("Username from token: " + username);

		UserDetails userDetails = userdetailsService.loadUserByUsername(username);

		System.out.println("Authorities: " + userDetails.getAuthorities());
		System.out.println("Token valid: " + util.validateToken(token, userDetails));
		
		if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null) {
			
			UserDetails userdetails=userdetailsService.loadUserByUsername(username);
			
			
			if(util.validateToken(token, userdetails)) {
				
				UsernamePasswordAuthenticationToken authentication=
						new UsernamePasswordAuthenticationToken(userdetails,null,userdetails.getAuthorities());
				
				
				authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				
				SecurityContextHolder.getContext().setAuthentication(authentication);
				
			}
			
			
			
		}
		
		
		filterChain.doFilter(request, response);
		
		
	}
	
	
	

}
