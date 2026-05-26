package springbootrestapi.springapi_session11_unittest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import springbootrestapi.springapi_session11_unittest.model.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {
}
