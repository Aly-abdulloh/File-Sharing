package com.instagram.simplefilesharingproject.controller;

import com.instagram.simplefilesharingproject.entity.fileEntity;
import com.instagram.simplefilesharingproject.service.fileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@RestController
@RequestMapping("/files")
@RequiredArgsConstructor
@Tag(name = "File API", description = "Fayl yuklash, ko'rish, o'chirish")
public class fileController {

    private final fileService fileService;

    @Operation(summary = "Fayl yuklash")
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<fileEntity> uploadFile(
            @RequestParam("title") String title,
            @RequestPart("file") MultipartFile file,
            @RequestParam("userId") Integer userId) throws IOException {

        fileEntity saved = fileService.uploadFile(title, file, userId);
        return ResponseEntity.ok(saved);
    }

    @Operation(summary = "Userga tegishli fayllarni olish")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<fileEntity>> getUserFiles(
            @PathVariable Integer userId) {

        List<fileEntity> files = fileService.getUserFiles(userId);
        return ResponseEntity.ok(files);
    }

    @Operation(summary = "Faylni o'chirish")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFile(
            @PathVariable Long id) throws IOException {

        fileService.deleteFile(id);
        return ResponseEntity.ok("Fayl muvaffaqiyatli o'chirildi!");
    }

    @Operation(summary = "Faylni yuklab olish")
    @GetMapping("/download/{id}")
    public ResponseEntity<byte[]> downloadFile(
            @PathVariable Long id) throws IOException {

        fileEntity fileEntity = fileService.getFileById(id);
        Path filePath = Paths.get(fileEntity.getPath());
        byte[] fileBytes = Files.readAllBytes(filePath);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + fileEntity.getFileName() + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(fileBytes);
    }
}