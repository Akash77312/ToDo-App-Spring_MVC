package in.akash.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.akash.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Integer>{

	UserEntity findByEmailAndPassword(String email, String password);

}
