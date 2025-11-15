package repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import entity.Example;

@Repository
public interface ExampleRepo extends JpaRepository<Example , Long>{

}
