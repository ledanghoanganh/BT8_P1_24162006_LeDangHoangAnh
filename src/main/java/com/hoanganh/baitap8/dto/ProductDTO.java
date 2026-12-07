package com.hoanganh.baitap8.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDTO {
    private Long id;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Size(max = 200, message = "Tên sản phẩm tối đa 200 ký tự")
    private String name;

    @NotNull(message = "Giá không được để trống")
    @DecimalMin(value = "0", message = "Giá phải >= 0")
    private BigDecimal price;

    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 0, message = "Số lượng phải >= 0")
    private Integer quantity;

    @Size(max = 1000)
    private String description;

    // ==================================
    // DANH SÁCH ẢNH ĐÃ LƯU
    // ==================================
    private List<ProductImageDTO> images;

    // ==================================
    // CÁC FILE ĐƯỢC UPLOAD
    // ==================================
    private List<MultipartFile> imageFiles;
}
