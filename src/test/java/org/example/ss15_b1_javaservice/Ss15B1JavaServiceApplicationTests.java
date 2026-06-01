package org.example.ss15_b1_javaservice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class Ss15B1JavaServiceApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoads() {
    }

    @Test
    void publicPagesAreAccessibleWithoutLogin() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string("Welcome to SmartRetail Hub Homepage"));

        mockMvc.perform(get("/public/products"))
                .andExpect(status().isOk())
                .andExpect(content().string("List of public products"));
    }

    @Test
    void adminPagesRequireAdminRole() throws Exception {
        mockMvc.perform(get("/admin/orders"))
                .andExpect(status().is3xxRedirection());

        mockMvc.perform(get("/admin/orders").with(user("user").roles("USER")))
                .andExpect(status().isForbidden());

        mockMvc.perform(get("/admin/orders").with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk())
                .andExpect(content().string("List of all orders (ADMIN only)"));
    }

    @Test
    void otherPagesRequireAuthentication() throws Exception {
        mockMvc.perform(get("/user/profile"))
                .andExpect(status().is3xxRedirection());

        mockMvc.perform(get("/user/profile").with(user("user").roles("USER")))
                .andExpect(status().isOk())
                .andExpect(content().string("User Profile Page"));
    }
}
