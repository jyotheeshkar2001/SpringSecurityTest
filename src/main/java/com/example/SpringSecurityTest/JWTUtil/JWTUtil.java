package com.example.SpringSecurityTest.JWTUtil;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTUtil {

	public static final String Secret_key="qwertyiopasdfghjklzxcvbnmqwertyuiopqwertyuiop";
	public static final long Expiration_Date=1000*60*60;
	
	
	/*
	 * 
	 * generate the Cryptographic Key
	 * 
	 */
	public SecretKey signingKey() {
		 byte[] keyBytes=Decoders.BASE64.decode(Secret_key);
		 return Keys.hmacShaKeyFor(keyBytes);
	}
	/*
	 * to generate new claims
	 * 
	 */
	
	 public Map<String,Object> extraClaims(){
		 
	 Map<String,Object> extraClaims=new HashMap<>();
	 extraClaims.put("Role", "ADMIN");
	 extraClaims.put("department", "IT");
	 extraClaims.put("email", "jyo@12345");
	 
	 return extraClaims;
	 
	 }
	 
	 /*
	  * 
	  * generate Token
	  */
	 
	 
	 public String generateToken(UserDetails userd) {
		 return generateTokemImpl(extraClaims(),userd);
	 }
	 
	 /*
	  * 
	  * generate Token Implementation
	  * 
	  * 
	  */
	 
	 public String generateTokemImpl(Map<String,Object> extraClaims,UserDetails userdetails) {
		 
		 return Jwts.builder()
				 .claims(extraClaims)
				 .subject(userdetails.getUsername())
				 .issuedAt(new Date(System.currentTimeMillis()))
				 .expiration(new Date(System.currentTimeMillis()+Expiration_Date))
				 .signWith(signingKey(),SignatureAlgorithm.HS256)
				 .compact();
			
		  }
	 
	 /*
	  * 
	  * extract All claims
	  * 
	  * 
	  */
	 
	public Claims extrcatAllClaims(String token) {
		
		return Jwts.parser()
				.verifyWith(signingKey())
				.build()
				.parseSignedClaims(token)
				.getPayload();
		
	}
	
	/*
	 * 
	 * Extract each Claim
	 * 
	 * 
	 */
	
	
	public <T> T extractClaim(String token,Function<Claims,T> claim) {
		
		Claims claims=extrcatAllClaims(token);
		return claim.apply(claims);
	}
	
	/*
	 * extract username
	 * 
	 */
	
	public String extractUsername(String token) {
		return extractClaim(token, Claims::getSubject);
	}
	/*
	 * 
	 * extract expiration date
	 * 
	 */
	
	public Date extractExpirationdate(String token) {
		return extractClaim(token, Claims::getExpiration);
	}
	
	
	public String getDepartment(String token) {
		return extractClaim(token,claims->claims.get("department",String.class));
	}
	
	public Boolean isExpired(String token) {
		
		return extractExpirationdate(token).before(new Date());
		}
	
	
	public Boolean validateToken(String token,UserDetails userdetails) {
		return extractUsername(token).equals(userdetails.getUsername()) && !isExpired(token);
	}
	
	
	 
	
}
