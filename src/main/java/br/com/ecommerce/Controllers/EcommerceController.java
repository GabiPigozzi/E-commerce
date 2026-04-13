package br.com.ecommerce.Controllers;

import br.com.ecommerce.Models.Ecommerce;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/")

public class EcommerceController {
   List<Ecommerce> ecommerce = List.of(
            new Ecommerce(70,"Crime e Castigo", "Publicado em 1860, 'Crime e Castigo' é a obra mais célebre de Dostoievski", "https://static.estantevirtual.com.br/book/00/FVE-0711-000/FVE-0711-000_detail1.jpg?ts=1734436650564&ims=fit-in/300x400/filters:fill(fff):quality(100)"),
            new Ecommerce(399,"Box Trono de Vidro","Livro Trono De Vidro Box 8 Livros Série Completa De Sarah J. Maas", "https://http2.mlstatic.com/D_NQ_NP_2X_756987-MLA106732606770_022026-F.webp"),
            new Ecommerce(626,"Kit Acotar", "Kit Acotar - Edição Especial - Sarah J. Maas - 5 Livros Físicos","https://encrypted-tbn3.gstatic.com/shopping?q=tbn:ANd9GcSlLhSfBAkDT3jmz7tvdncHFYW1wPf4dUssfi6M2j2X2FJF4Ia2CmORD1rBJ9o1K2n1pe3SM1znN4CoBR968QrKU8mpolNaVHjdbT9prR-rbPbyF7xz-xVVcg"),
            new Ecommerce(48, "Capitães da Areia","Capitães de Areia II Curso Jorge Amado", "https://m.media-amazon.com/images/I/319rf0J4pLL.jpg"),
            new Ecommerce(84,"Star Wars","Star Wars - A Trilogia","https://m.media-amazon.com/images/I/719E5XZhcQL.jpg" ),
            new Ecommerce(90,"Naruto Mangá","Naruto Gold Vol. 43", "https://m.media-amazon.com/images/I/91hveqravKL._AC_UF1000,1000_QL80_.jpg")
    );

    @GetMapping("/")
   // @ResponseBody
    public String getProduto(Model model){

        model.addAttribute("produto", ecommerce);

        return "homePageEcommerce";
    }

}
