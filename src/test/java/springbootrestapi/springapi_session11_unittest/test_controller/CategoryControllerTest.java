package springbootrestapi.springapi_session11_unittest.test_controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import springbootrestapi.springapi_session11_unittest.controller.CategoryController;
import springbootrestapi.springapi_session11_unittest.model.entity.Category;
import springbootrestapi.springapi_session11_unittest.service.CategoryService;

import java.util.List;

@WebMvcTest(CategoryController.class)
public class CategoryControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CategoryService categoryService;

    @Test
    @DisplayName("CategoryController - Test Get mapping")
    void testCategoryController_GetMapping() throws Exception {
        List<Category> list = List.of(
                new Category(null,"Điện tử",true,null),
                new Category(null,"Điện lạnh",true,null),
                new Category(null,"Điện dân dụng",true,null),
                new Category(null,"Thời trang nam",true,null),
                new Category(null,"Thời trang nữ",true,null)
        );

        Pageable pageable = PageRequest.of(0,5);
        Page<Category> page = new PageImpl<>(list,pageable, list.size());
        Mockito.when(categoryService.getCategories(0,5)).thenReturn(page);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/categories")
                .param("page", "1"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }
}
