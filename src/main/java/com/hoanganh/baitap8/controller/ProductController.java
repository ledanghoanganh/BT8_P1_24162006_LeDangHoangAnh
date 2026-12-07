package com.hoanganh.baitap8.controller;

import com.hoanganh.baitap8.dto.ProductDTO;
import com.hoanganh.baitap8.services.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    // =====================================================
    // LIST + SEARCH + PAGINATION
    // =====================================================
    @GetMapping
    public String listProducts(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            Model model) {
        Page<ProductDTO> productPage = productService.findAll(keyword, page, size);
        model.addAttribute("products", productPage);
        model.addAttribute("keyword", keyword);
        model.addAttribute("size", size);
        return "products/list";
    }

    // =====================================================
    // CREATE FORM
    // =====================================================
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("product", new ProductDTO());
        model.addAttribute("formTitle", "Thêm sản phẩm");
        return "products/form";
    }

    // =====================================================
    // CREATE
    // =====================================================
    @PostMapping(value = "/create", consumes = "multipart/form-data")
    public String create(
            @Valid @ModelAttribute("product") ProductDTO dto,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {
        // Validation
        if (result.hasErrors()) {
            model.addAttribute("formTitle", "Thêm sản phẩm");
            return "products/form";
        }

        try {
            productService.create(dto);
            redirectAttributes.addFlashAttribute("success", "Thêm sản phẩm thành công");
            return "redirect:/products";
        } catch (Exception e) {
            model.addAttribute("formTitle", "Thêm sản phẩm");
            model.addAttribute("error", "Không thể thêm sản phẩm: " + e.getMessage());
            return "products/form";
        }
    }

    // =====================================================
    // EDIT FORM
    // =====================================================
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        ProductDTO product = productService.findById(id);
        model.addAttribute("product", product);
        model.addAttribute("formTitle", "Cập nhật sản phẩm");
        return "products/form";
    }

    // =====================================================
    // UPDATE
    // =====================================================
    @PostMapping(value = "/edit/{id}", consumes = "multipart/form-data")
    public String update(
            @PathVariable Long id,
            @Valid @ModelAttribute("product") ProductDTO dto,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {
        // Validation
        if (result.hasErrors()) {
            dto.setImages(productService.findById(id).getImages());
            model.addAttribute("formTitle", "Cập nhật sản phẩm");
            return "products/form";
        }

        try {
            productService.update(id, dto);
            redirectAttributes.addFlashAttribute("success", "Cập nhật sản phẩm thành công");
            return "redirect:/products";
        } catch (Exception e) {
            dto.setImages(productService.findById(id).getImages());
            model.addAttribute("formTitle", "Cập nhật sản phẩm");
            model.addAttribute("error", "Không thể cập nhật sản phẩm: " + e.getMessage());
            return "products/form";
        }
    }

    // =====================================================
    // DELETE PRODUCT
    // =====================================================
    @GetMapping("/delete/{id}")
    public String delete(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {
        try {
            productService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Xóa sản phẩm thành công");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Không thể xóa sản phẩm");
        }
        return "redirect:/products";
    }

    // =====================================================
    // DELETE PRODUCT IMAGE
    // =====================================================
    @PostMapping("/image/delete/{imageId}")
    public String deleteImage(
            @PathVariable Long imageId,
            RedirectAttributes redirectAttributes) {
        try {
            /*
             * Service xóa:
             * 1. File vật lý
             * 2. ProductImage trong DB
             * 3. Nếu ảnh chính -> chọn ảnh khác
             * Sau đó trả về productId
             */
            Long productId = productService.deleteImage(imageId);
            redirectAttributes.addFlashAttribute("success", "Xóa hình ảnh thành công");

            // Quay lại đúng form Edit Product
            return "redirect:/products/edit/" + productId;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Không thể xóa hình ảnh: " + e.getMessage());
            return "redirect:/products";
        }
    }
}
