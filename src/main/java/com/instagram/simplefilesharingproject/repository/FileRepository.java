package com.instagram.simplefilesharingproject.repository;

import com.instagram.simplefilesharingproject.entity.fileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FileRepository extends JpaRepository<fileEntity, Long> {

    List<fileEntity> findAllByUserId(Integer userId);
}
