package in.akash.repository;

import org.springframework.data.repository.CrudRepository;

import in.akash.entity.ProductEntity;

public interface ProductRepository extends CrudRepository<ProductEntity, Integer>{

}
