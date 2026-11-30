package br.com.uninter.baozi;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class BaoziStoreApplicationTests {
    @Autowired
    MockMvc mockMvc;

    @Test
    void deveExecutarCrudCompleto() throws Exception {
        mockMvc.perform(post("/clientes")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"nome\":\"Jeferson Braine Leal - 2147463\",\"clienteDesde\":\"2026-11-30\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));

        mockMvc.perform(post("/produtos")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"nome\":\"Baozi de Porco\",\"preco\":8.50,\"estoque\":true}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));

        mockMvc.perform(post("/pedidos")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"clienteId\":1,\"produtoId\":1,\"quantidade\":12}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.quantidade").value(12));

        mockMvc.perform(get("/clientes")).andExpect(status().isOk()).andExpect(jsonPath("$", hasSize(1)));
        mockMvc.perform(get("/produtos/1")).andExpect(status().isOk()).andExpect(jsonPath("$.nome").value("Baozi de Porco"));
        mockMvc.perform(get("/pedidos")).andExpect(status().isOk()).andExpect(jsonPath("$", hasSize(1)));
        mockMvc.perform(delete("/pedidos/1")).andExpect(status().isNoContent());
    }
}
