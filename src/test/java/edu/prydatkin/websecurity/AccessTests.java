package edu.prydatkin.websecurity;


/*
    @author demxnplaya
    @project   webSecurity
    @class  AccessTests
    @version  1.0.0 
    @since 11/22/2025 - 16.33
    
*/

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithAnonymousUser;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ActiveProfiles("test")
public class AccessTests {

    @Autowired
    private WebApplicationContext webApplicationContext;

    private MockMvc mockMvc;

    @BeforeAll
    void beforeAll () {
        this.mockMvc = MockMvcBuilders
                .webAppContextSetup(webApplicationContext)
                .apply(springSecurity())
                .build();
    }

    @Test
    @WithAnonymousUser
    public void whenEmptyCredsThenStatusUnauthorized()  throws Exception {

        mockMvc.perform(get("/api/v1/students"))
                .andExpect(status()
                        .isUnauthorized());

    }

    @Test
    @WithMockUser(username = "admin", password = "pass", roles = "ADMIN")
    void whenAuthenticatedThenStatusOk()  throws Exception {

        mockMvc.perform(get("/api/v1/students/hello/admin"))
                .andExpect(status()
                        .isOk());

    }

    @Test
    @WithMockUser(username = "admin", password = "pass", roles = "ADMIN")
    void whenAuthenticatedThenStatus403()  throws Exception {

        mockMvc.perform(get("/api/v1/students/hello/student"))
                .andExpect(status()
                        .isForbidden());

    }

    @Test
    @WithMockUser(username = "teacher", roles = "TEACHER")
    void whenTeacherRequestsTeacherEndpointThenStatusOk() throws Exception {

        mockMvc.perform(get("/api/v1/students/hello/teacher"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "student", roles = "STUDENT")
    void whenStudentRequestsAdminEndpointThenStatusForbidden() throws Exception {

        mockMvc.perform(get("/api/v1/students/hello/admin"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "teacher", roles = "TEACHER")
    void whenTeacherRequestsAdminEndpointThenStatusForbidden() throws Exception {

        mockMvc.perform(get("/api/v1/students/hello/admin"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "admin", roles = "ADMIN")
    void whenAdminRequestsTeacherEndpointThenStatusForbidden() throws Exception {

        mockMvc.perform(get("/api/v1/students/hello/teacher"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "student", roles = "STUDENT")
    void whenStudentRequestsStudentEndpointThenStatusOk() throws Exception {

        mockMvc.perform(get("/api/v1/students/hello/student"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "student", roles = "STUDENT")
    void whenStudentRequestsTimeThenStatusForbidden() throws Exception {

        mockMvc.perform(get("/api/v1/students/time"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithAnonymousUser
    void whenAnonymousRequestsTimeThenStatusUnauthorized() throws Exception {

        mockMvc.perform(get("/api/v1/students/time"))
                .andExpect(status().isUnauthorized());
    }

}
