package com.alexis.crudproducts.service;

import com.alexis.crudproducts.model.Product;
import com.alexis.crudproducts.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo ){
        this.repo = repo;
    }

    public List<Product> listar(){
        return repo.findAll();
    }

    public Product guardar(Product p){
        return repo.save(p);
    }

    public void eliminar(Long id){
        repo.deleteById(id);
    }

    public Product productoMenosConsonantes() {
        return repo.findAll().stream()
                .filter(p -> p.getName() != null && !p.getName().isBlank())
                .min(Comparator.comparingInt(p -> contarConsonante(p.getName())))
                .orElse(null);
    }

    private int contarConsonante(String texto) {
        if (texto == null) {
            return 0;
        }

        return texto.toLowerCase()
                .replaceAll("[aeiou\\s]", "")
                .length();
    }

    public int sumaRecursiva(List<Product> lista, int index){

        if(index >= lista.size()){
            return 0;
        }

        return lista.get(index).getCantidad()
                + sumaRecursiva(lista, index + 1);
    }

    public int sumaTotalCantidades(){
        return sumaRecursiva(repo.findAll(), 0);
    }
}

