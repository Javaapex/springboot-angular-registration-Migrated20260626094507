import com.fasterxml.jackson.databind.ObjectMapper;
import com.wissensalt.test.sar.dto.RequestLogin;
import com.wissensalt.test.sar.dto.RequestRegistration;
import com.wissensalt.test.sar.dto.ResponseData;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class GeneratedSeleniumFunctionalTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testRegistration() throws Exception {
        RequestRegistration requestRegistration = new RequestRegistration();
        requestRegistration.setMobileNumber("081234567890");
        requestRegistration.setFirstName("John");
        requestRegistration.setLastName("Doe");
        requestRegistration.setDob("12-12-1990");
        requestRegistration.setGender(1);
        requestRegistration.setEmail("john.doe@example.com");

        String json = objectMapper.writeValueAsString(requestRegistration);

        mockMvc.perform(MockMvcRequestBuilders.post("/")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.responseCode").value("200"));
    }

    @Test
    public void testRegistrationInvalidInput() throws Exception {
        RequestRegistration requestRegistration = new RequestRegistration();
        requestRegistration.setMobileNumber("0812345678"); // invalid mobile number
        requestRegistration.setFirstName("John");
        requestRegistration.setLastName("Doe");
        requestRegistration.setDob("12-12-1990");
        requestRegistration.setGender(1);
        requestRegistration.setEmail("john.doe@example.com");

        String json = objectMapper.writeValueAsString(requestRegistration);

        mockMvc.perform(MockMvcRequestBuilders.post("/")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void testLogin() throws Exception {
        RequestLogin requestLogin = new RequestLogin();
        requestLogin.setUserName("john.doe@example.com");
        requestLogin.setPassword("password");

        String json = objectMapper.writeValueAsString(requestLogin);

        mockMvc.perform(MockMvcRequestBuilders.post("/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.responseCode").value("200"));
    }

    @Test
    public void testLoginInvalidInput() throws Exception {
        RequestLogin requestLogin = new RequestLogin();
        requestLogin.setUserName("invalid-email");
        requestLogin.setPassword("password");

        String json = objectMapper.writeValueAsString(requestLogin);

        mockMvc.perform(MockMvcRequestBuilders.post("/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void testLogout() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post("/auth/logout"))
                .andExpect(status().isOk());
    }
}