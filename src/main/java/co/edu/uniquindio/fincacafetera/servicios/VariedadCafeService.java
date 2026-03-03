package co.edu.uniquindio.fincacafetera.servicios;

import co.edu.uniquindio.fincacafetera.entidades.VariedadCafe;
import co.edu.uniquindio.fincacafetera.repositorios.VariedadCafeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service //esta es la anotación clave aqui
public class VariedadCafeService {

    private final VariedadCafeRepository variedadCafeRepository;

    public void crear(VariedadCafe variedadCafe){
        variedadCafeRepository.save(variedadCafe);
    }

    public List<VariedadCafe> listar(){
        return variedadCafeRepository.findAll();
    }

}
