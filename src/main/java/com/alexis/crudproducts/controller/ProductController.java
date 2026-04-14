package com.alexis.crudproducts.controller;

import com.alexis.crudproducts.model.Product;
import com.alexis.crudproducts.service.ProductService;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/productos")
public class ProductController {
    private final ProductService service;


    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<Product> listar() {
        return service.listar();
    }

    @PostMapping
    public Product crear(@RequestBody Product p){
        return service.guardar(p);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }

    @GetMapping("/menos-consonantes")
    public Product obtenerProductoMenosConsonantes(){
        return service.productoMenosConsonantes();
    }

    @PutMapping("/{id}")
    public Product actualizar(@PathVariable Long id, @RequestBody Product p){
        p.setId(id);
        return service.guardar(p);
    }

    @GetMapping("/suma")
    public int sumaTotal(){
        return service.sumaTotalCantidades();
    }
}
