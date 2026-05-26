package springbootrestapi.springapi_session11_unittest.test_repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.w3c.dom.stylesheets.LinkStyle;
import springbootrestapi.springapi_session11_unittest.model.entity.Category;
import springbootrestapi.springapi_session11_unittest.repository.CategoryRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
public class CategoryRepositoryTest {
    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    @DisplayName("CategoryRepository - Test get all")
    void testCategoryRepoGetAll(){
        List<Category> list = List.of(
                new Category(null,"Điện tử",true,null),
                new Category(null,"Điện lạnh",true,null),
                new Category(null,"Điện dân dụng",true,null),
                new Category(null,"Thời trang nam",true,null),
                new Category(null,"Thời trang nữ",true,null)
        );
        categoryRepository.saveAllAndFlush(list);
        List<Category> result = categoryRepository.findAll();

        assertEquals(5, result.size());
    }

    @Test
    @DisplayName("CategoryRepository - Test find by id")
    void testCategoryRepo_FindById(){
        Category category = new Category(null, "Test thêm mới", true, null);

        categoryRepository.save(category);

        Category result = categoryRepository.findById(6L).orElse(null);
        assertNotNull(result);
        assertEquals("Test thêm mới", result.getCateName());
    }

    @Test
    @DisplayName("CategoryRepository - Test save")
    void testCategoryRepo_Save(){
        Category category = new Category(null, "Test thêm mới", true, null);

        Category result = categoryRepository.save(category);
        assertNotNull(result);
        assertEquals("Test thêm mới",result.getCateName());
    }
}
