package com.hoanganh.baitap8.controller.api;

import com.hoanganh.baitap8.entity.Category;
import com.hoanganh.baitap8.repository.CategoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpMethod;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class CategoryAPIControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CategoryRepository categoryRepository;

    @BeforeEach
    void setUp() {
        categoryRepository.deleteAll();
    }

    @Test
    void getAllCategory_returnsOkWithList() throws Exception {
        Category cat = new Category();
        cat.setCategoryName("Laptop");
        categoryRepository.save(cat);

        mockMvc.perform(get("/api/category"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true))
                .andExpect(jsonPath("$.body", hasSize(1)))
                .andExpect(jsonPath("$.body[0].categoryName").value("Laptop"));
    }

    @Test
    void addCategory_withFile_createsCategoryAndRejectsDuplicate() throws Exception {
        MockMultipartFile icon = new MockMultipartFile(
                "icon", "icon.png", "image/png", "png-bytes".getBytes());

        mockMvc.perform(MockMvcRequestBuilders.multipart("/api/category/addCategory")
                        .file(icon)
                        .param("categoryName", "Phụ kiện"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true))
                .andExpect(jsonPath("$.body.categoryName").value("Phụ kiện"))
                .andExpect(jsonPath("$.body.icon", startsWith("p")));

        Category saved = categoryRepository.findByCategoryName("Phụ kiện").orElseThrow();
        Path storedFile = Paths.get("target/test-uploads/categories").resolve(saved.getIcon());
        assertTrue(Files.exists(storedFile));

        mockMvc.perform(MockMvcRequestBuilders.multipart("/api/category/addCategory")
                        .param("categoryName", "Phụ kiện"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(false));
    }

    @Test
    void getCategory_returnsFoundAndNotFound() throws Exception {
        Category cat = new Category();
        cat.setCategoryName("Điện thoại");
        Category saved = categoryRepository.save(cat);

        mockMvc.perform(post("/api/category/getCategory")
                        .param("id", saved.getCategoryId().toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true))
                .andExpect(jsonPath("$.body.categoryName").value("Điện thoại"));

        mockMvc.perform(post("/api/category/getCategory")
                        .param("id", "99999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(false));
    }

    @Test
    void updateCategory_preservesIconWhenOmittedAndUpdatesWhenProvided() throws Exception {
        Category cat = new Category();
        cat.setCategoryName("Âm thanh");
        cat.setIcon("existing.png");
        Category saved = categoryRepository.save(cat);

        mockMvc.perform(MockMvcRequestBuilders.multipart(HttpMethod.PUT, "/api/category/updateCategory")
                        .param("categoryId", saved.getCategoryId().toString())
                        .param("categoryName", "Âm thanh & Loa"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true))
                .andExpect(jsonPath("$.body.categoryName").value("Âm thanh & Loa"))
                .andExpect(jsonPath("$.body.icon").value("existing.png"));

        MockMultipartFile newIcon = new MockMultipartFile(
                "icon", "new.png", "image/png", "new-png".getBytes());

        mockMvc.perform(MockMvcRequestBuilders.multipart(HttpMethod.PUT, "/api/category/updateCategory")
                        .file(newIcon)
                        .param("categoryId", saved.getCategoryId().toString())
                        .param("categoryName", "Âm thanh Pro"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true))
                .andExpect(jsonPath("$.body.categoryName").value("Âm thanh Pro"))
                .andExpect(jsonPath("$.body.icon", not("existing.png")));
    }

    @Test
    void deleteCategory_deletesExistingAndReturnsBadRequestForMissing() throws Exception {
        Category cat = new Category();
        cat.setCategoryName("Màn hình");
        Category saved = categoryRepository.save(cat);

        mockMvc.perform(delete("/api/category/deleteCategory")
                        .param("categoryId", saved.getCategoryId().toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(true));

        mockMvc.perform(delete("/api/category/deleteCategory")
                        .param("categoryId", saved.getCategoryId().toString()))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(false));
    }

    @Test
    void swaggerEndpoints_areExposed() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(content().string(allOf(
                        containsString("/api/category"),
                        containsString("/api/category/addCategory"),
                        containsString("/api/category/getCategory"),
                        containsString("/api/category/updateCategory"),
                        containsString("/api/category/deleteCategory")
                )));

        mockMvc.perform(get("/swagger-ui/index.html"))
                .andExpect(status().isOk());
    }
}
