package com.example.cleinte.controller;


import com.example.cleinte.dto.ProductDto;
import com.example.cleinte.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductViewController {

    @Autowired
    private ProductService productService;

    @GetMapping("/productos")
    public String listarProductos(Model model) {
        ProductDto[] productos = productService.listarProductos();
        model.addAttribute("productos", productos);
        return "listarProductos";
    }

    @GetMapping("/buscar")
    public String mostrarBusqueda() {
        return "buscarProducto";
    }

    @GetMapping("/buscar/resultado")
    public String buscarProducto(@RequestParam("id") Integer id, Model model) {
        ProductDto producto = productService.buscarProductoPorId(id);

        if (producto != null) {
            model.addAttribute("producto", producto);
            model.addAttribute("encontrado", true);
        } else {
            model.addAttribute("encontrado", false);
            model.addAttribute("mensaje", "Producto no encontrado");
        }

        return "buscarProducto";
    }
}