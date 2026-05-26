package springbootrestapi.springapi_session11_unittest.service;

import org.springframework.data.domain.Page;
import springbootrestapi.springapi_session11_unittest.model.entity.Category;

import java.util.List;

public interface CategoryService {
    Page<Category> getCategories(Integer page, Integer pageSize); //có xử lý phân trang
    Category getCategoryById(Long cateId);
    Category insertCategory(Category category);
    Category updateCategory(Long cateId, Category category);
    Category deleteCategory(Long cateId); // xóa mềm
}
