package mx.unam.fesa.ico.ejemplo1.controladores;

import mx.unam.fesa.ico.ejemplo1.modelo.Comida;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/tienda")
public class ControladorPrincipal {
    @GetMapping("/adultos/")
    public String mostrarAdultos(){
        return "pagina_uno";
    }
    @GetMapping("/mascotas/")
    public String getMascotas(Model model) {
        //supongamos
        Comida com=new Comida("Croqueta Pedigree",20.0f,"https://m.media-amazon.com/images/I/81R2BoVQFVL._AC_SL1500_.jpg");
        model.addAttribute("food",com);
        return "masc";
    }
    @GetMapping("/libros/")
    public String mostrarLibros(){
        return "libros";
    }

}
