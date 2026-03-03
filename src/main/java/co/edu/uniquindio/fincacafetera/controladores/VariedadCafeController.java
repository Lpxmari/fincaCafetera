package co.edu.uniquindio.fincacafetera.controladores;

import co.edu.uniquindio.fincacafetera.entidades.VariedadCafe;
import co.edu.uniquindio.fincacafetera.servicios.VariedadCafeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cafes")
@RequiredArgsConstructor
public class VariedadCafeController {

    private final VariedadCafeService variedadCafeService;

    @PostMapping
    public void crear(@RequestBody VariedadCafe variedadCafe){
        variedadCafeService.crear(variedadCafe);
    }

    @GetMapping
    public List<VariedadCafe> listar(){
        return variedadCafeService.listar();
    }

}
