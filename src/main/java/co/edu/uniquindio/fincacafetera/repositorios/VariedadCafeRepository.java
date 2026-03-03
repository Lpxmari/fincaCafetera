package co.edu.uniquindio.fincacafetera.repositorios;

import co.edu.uniquindio.fincacafetera.entidades.VariedadCafe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//El repositorio siempre hereda de JpaRepository el cual recibe dos tipos: Nombre Entidad y El tipo de dato de la llave primaria
@Repository
public interface VariedadCafeRepository extends JpaRepository<VariedadCafe, Integer> {
}
