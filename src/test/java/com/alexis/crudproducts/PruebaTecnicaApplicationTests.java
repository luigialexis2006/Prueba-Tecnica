package com.alexis.crudproducts;

import com.alexis.crudproducts.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import tools.jackson.databind.ObjectMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class PruebaTecnicaApplicationTests {

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void contextLoads() {
    }

    @Test
    void deberiaMapearNombreComoAliasDeName() throws Exception {
        String json = """
                {
                  "nombre": "Teclado",
                  "descripcion": "Mecanico",
                  "precio": 99.9,
                  "cantidad": 5
                }
                """;

        Product product = objectMapper.readValue(json, Product.class);

        assertNotNull(product);
        assertEquals("Teclado", product.getName());
    }

}
