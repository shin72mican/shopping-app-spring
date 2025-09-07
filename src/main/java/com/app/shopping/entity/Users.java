package com.app.shopping.entity;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class Users {
	
	public Users() {
		
	}
	
	@JsonProperty("user_id")
	private String userId;
	@JsonProperty("first_name")
	private String firstName;
	@JsonProperty("last_name")
	private String lastName;
	@JsonProperty("first_name_kana")
	private String firstNameKana;
	@JsonProperty("last_name_kana")
	private String lastNameKana;
	private String email;
	@JsonProperty("tel_number")
	private String telNumber;
	private String password;
	private int status;
	@JsonProperty("create_id")
	private String createId;
	@JsonProperty("create_at")
	private LocalDateTime createAt;
	@JsonProperty("update_id")
	private String updateId;
	@JsonProperty("update_at")
	private LocalDateTime updateAt;
}
