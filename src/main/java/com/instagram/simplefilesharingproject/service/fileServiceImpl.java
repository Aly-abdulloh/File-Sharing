package com.instagram.simplefilesharingproject.service;

import com.instagram.simplefilesharingproject.entity.fileEntity;
import com.instagram.simplefilesharingproject.repository.FileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class fileServiceImpl implements fileService{
    private final FileRepository FileRepository;

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Override
    public fileEntity uploadFile(String title, MultipartFile file, Integer userId)
            throws IOException {
        if (file.isEmpty()){
            throw new IllegalArgumentException("Fayl bo'sh bo'lmasin!");
        }
        if(title == null || title.trim().isEmpty()){
            throw new IllegalArgumentException("File bo'sh bo'lmasin!");
        }
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)){
            Files.createDirectories(uploadPath);
        }
        String originalFileName = file.getOriginalFilename();
        String uniqueFileName = UUID.randomUUID() + "_" + originalFileName;
        Path filePath = uploadPath.resolve(uniqueFileName);

        Files.copy(file.getInputStream(), filePath);

        fileEntity fileEntity = new fileEntity();
        fileEntity.setTitle(title);
        fileEntity.setFileName(originalFileName);
        fileEntity.setPath(filePath.toString());
        fileEntity.setSize(file.getSize());
        fileEntity.setUserId(userId);

        return FileRepository.save(fileEntity);
    }

    @Override
    public List<fileEntity> getUserFiles(Integer userId) {
        return FileRepository.findAllByUserId(userId);
    }

    @Override
    public void deleteFile(Long id) throws IOException {
        fileEntity fileEntity = getFileById(id);

        Path filePath = Paths.get(fileEntity.getPath());
        Files.deleteIfExists(filePath);

        FileRepository.deleteById(id);
    }

    @Override
    public fileEntity getFileById(Long id) {
        return FileRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("File topilmadi! ID: " + id));
    }
}
