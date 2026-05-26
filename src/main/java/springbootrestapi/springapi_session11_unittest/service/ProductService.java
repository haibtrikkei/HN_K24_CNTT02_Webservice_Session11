package springbootrestapi.springapi_session11_unittest.service;

import org.springframework.data.domain.Page;
import springbootrestapi.springapi_session11_unittest.model.entity.Product;

public interface ProductService {
    Product insertProduct(Product product);

    Page<Product> getAllProducts(Integer page, Integer pageSize);

    Product updatePartialProduct(Long proId, Product product);
}
