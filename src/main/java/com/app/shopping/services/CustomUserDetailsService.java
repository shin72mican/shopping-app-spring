package com.app.shopping.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.app.shopping.entity.Users;
import com.app.shopping.mapper.UsersMapper;

@Service
public class CustomUserDetailsService  implements UserDetailsService {
	@Autowired
	UsersMapper usersMapper;
	
	@Override
	public UserDetails loadUserByUsername(String email) {
		List<Users> users = usersMapper.find(email);
		if (users.size() == 0) {
			throw new UsernameNotFoundException("User not found");
		}
		return new org.springframework.security.core.userdetails.User(
		    users.get(0).getEmail(),
		    users.get(0).getPassword(),
		    List.of(new SimpleGrantedAuthority("ROLE_USER"))
		);
	}
}
