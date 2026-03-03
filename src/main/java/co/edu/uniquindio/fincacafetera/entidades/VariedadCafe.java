package co.edu.uniquindio.fincacafetera.entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VariedadCafe {

    @Id
    private int id;
    private String nombre;
    private String origen;
    private int altitudOptima;
}
