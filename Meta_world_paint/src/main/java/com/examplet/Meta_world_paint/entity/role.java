package com.examplet.Meta_world_paint.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class role {
    @id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String rollname;

}


//package com.example.Meta_world_paint.entity;
//
//import jakarta.persistence.*;
//        import lombok.*;
//
//@Entity
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//public class Role {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String roleName;
//}