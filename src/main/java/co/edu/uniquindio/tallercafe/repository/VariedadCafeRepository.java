package co.edu.uniquindio.tallercafe.repository;


import co.edu.uniquindio.tallercafe.model.VariedadCafe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VariedadCafeRepository extends JpaRepository<VariedadCafe, Long> {
}
