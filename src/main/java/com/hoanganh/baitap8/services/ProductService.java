package com.hoanganh.baitap8.services;

import com.hoanganh.baitap8.dto.ProductDTO;
import com.hoanganh.baitap8.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ProductService {
    Page<ProductDTO> findAll(String keyword, int page, int size);

    ProductDTO findById(Long id);

    ProductDTO create(ProductDTO dto);

    ProductDTO update(Long id, ProductDTO dto);

    void delete(Long id);

    String saveImage(MultipartFile file) throws IOException;

    void saveImages(Product product, List<MultipartFile> files) throws IOException;

    Long deleteImage(Long imageId);

    void deleteFile(String fileName);
}
