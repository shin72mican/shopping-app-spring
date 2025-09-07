package com.app.shopping.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.SelectProvider;
import org.apache.ibatis.builder.annotation.ProviderMethodResolver;
import org.apache.ibatis.jdbc.SQL;

import com.app.shopping.entity.Users;

@Mapper
public interface UsersMapper {
	
	@SelectProvider(UserSqlProvider.class)
	List<Users> find(String email);
	
	public class UserSqlProvider implements ProviderMethodResolver {
		// ユーザーの取得
		public String findUser(String email) {
			return new SQL() {{
				SELECT("");
				FROM("users u");
				WHERE("u.email = #{email}");
			}}.toString();
		}
	}
}
