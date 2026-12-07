package com.hoanganh.baitap8.mapper;

import com.hoanganh.baitap8.dto.ProductImageDTO;
import com.hoanganh.baitap8.entity.ProductImage;
import org.springframework.stereotype.Component;

@Component
public class ProductImageMapper {
    public ProductImageDTO toDTO(ProductImage entity) {
        if (entity == null) {
            return null;
        }
        return ProductImageDTO.builder()
                .id(entity.getId())
                .imageUrl(entity.getImageUrl())
                .primary(entity.getPrimary())
                .displayOrder(entity.getDisplayOrder())
                .build();
    }
}
