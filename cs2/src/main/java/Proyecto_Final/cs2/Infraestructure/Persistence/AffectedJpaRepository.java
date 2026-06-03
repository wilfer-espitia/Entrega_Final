package main.java.Proyecto_Final.cs2.Infraestructure.Persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AffectedJpaRepository extends JpaRepository<AffectedEntity, Long> {
}