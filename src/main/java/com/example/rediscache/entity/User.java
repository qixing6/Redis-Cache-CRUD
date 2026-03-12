package com.example.rediscache.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;//使这个类的对象可以被序列化

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    //序列化版本ID
    private Long id;
    private String username;
    private String email;
    private Integer age;
}
