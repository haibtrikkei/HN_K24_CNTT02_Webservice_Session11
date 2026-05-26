package springbootrestapi.springapi_session11_unittest.custom_validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import springbootrestapi.springapi_session11_unittest.model.entity.Category;
import springbootrestapi.springapi_session11_unittest.repository.CategoryRepository;

@RequiredArgsConstructor
public class CategoryNotFoundValidator implements ConstraintValidator<CategoryNotFound, Category> {
    private final CategoryRepository categoryRepository;

    @Override
    public boolean isValid(Category value, ConstraintValidatorContext context) {
        if(value==null){
            return true;
        }
        if(categoryRepository.findById(value.getCateId()).orElse(null)!=null){
            return true;
        }
        return false;
    }
}
