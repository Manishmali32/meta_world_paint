package com.examplet.Meta_world_paint.repository;
import com.examplet.Meta_world_paint.entity.user;
import com.examplet.Meta_world_paint.entity.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface userpo extends JpaRepository<user,Long> {

    Optional <user> findByEmail(String email);
    boolean existsByEmail(String email);

}
