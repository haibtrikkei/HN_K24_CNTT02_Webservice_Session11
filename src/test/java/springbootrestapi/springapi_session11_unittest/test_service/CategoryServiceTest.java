package springbootrestapi.springapi_session11_unittest.test_service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import springbootrestapi.springapi_session11_unittest.model.entity.Category;
import springbootrestapi.springapi_session11_unittest.repository.CategoryRepository;
import springbootrestapi.springapi_session11_unittest.service.impl.CategoryServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(MockitoExtension.class)
public class CategoryServiceTest {
    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private CategoryServiceImpl categoryService;

    @Test
    @DisplayName("CategoryServide - Test get all")
    void testCategoryService_GetAll(){
        List<Category> list = List.of(
                new Category(null,"Điện tử",true,null),
                new Category(null,"Điện lạnh",true,null),
                new Category(null,"Điện dân dụng",true,null),
                new Category(null,"Thời trang nam",true,null),
                new Category(null,"Thời trang nữ",true,null)
        );

        Pageable pageable = PageRequest.of(0,5);
        Page<Category> page = new PageImpl<>(list, pageable, list.size());
        Mockito.when(categoryRepository.findAll(pageable)).thenReturn(page);

        Page<Category> result = categoryService.getCategories(0, 5);
        List<Category> categoryList = result.getContent();

        assertNotNull(categoryList);
        assertEquals(5, categoryList.size());
    }

    @Test
    @DisplayName("CategoryServide - Test insert")
    void testCategoryService_Insert(){
        Category category = new Category(null,"Test thêm mới",true,null);

        Category categoryReturn = new Category(6L,"Test thêm mới",true,null);
        Mockito.when(categoryRepository.save(category)).thenReturn(categoryReturn);

        Category result = categoryService.insertCategory(category);
        assertNotNull(result);
        assertEquals(categoryReturn.getCateId(), result.getCateId());
    }

    @Test
    @DisplayName("CategoryService - Test get by id")
    void testCategoryService_GetById(){
        Category categoryReturn = new Category(6L,"Test thêm mới",true,null);
        Mockito.when(categoryRepository.findById(6L)).thenReturn(Optional.of(categoryReturn));

        Category result = categoryService.getCategoryById(6L);

        assertNotNull(result);
        assertEquals(categoryReturn.getCateId(), result.getCateId());
    }
}
