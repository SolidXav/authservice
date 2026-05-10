package com.iwarehouse.authserv.dto;

import com.iwarehouse.authserv.entity.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {
    private Long eid;
    private String password;
    private Role role;
    private String firstName;
    private String lastName;
}
