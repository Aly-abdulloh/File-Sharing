package com.instagram.simplefilesharingproject.service;

import com.instagram.simplefilesharingproject.entity.fileEntity;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

public interface fileService {
    fileEntity uploadFile(String title, MultipartFile file, Integer userId)
        throws IOException;
    List<fileEntity> getUserFiles(Integer userId);

    void deleteFile(Long id)
        throws IOException;

    fileEntity getFileById(Long id);

}
