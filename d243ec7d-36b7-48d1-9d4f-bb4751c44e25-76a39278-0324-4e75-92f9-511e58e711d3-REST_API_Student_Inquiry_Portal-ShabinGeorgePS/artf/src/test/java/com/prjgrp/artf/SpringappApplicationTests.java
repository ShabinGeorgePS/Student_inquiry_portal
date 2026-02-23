package com.prjgrp.artf;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.springframework.boot.test.web.client.TestRestTemplate;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.prjgrp.artf.configuration.SwaggerConfig;
import com.prjgrp.artf.controller.*;
import com.prjgrp.artf.service.*;
import com.prjgrp.artf.model.*;
import com.prjgrp.artf.repository.*;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import static org.assertj.core.api.Assertions.assertThat;

import java.lang.reflect.Method;

import static org.junit.Assert.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

//@WebMvcTest({YogaClassController.class, UserController.class, InstructionalVideoController.class})
// @SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(OrderAnnotation.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class SpringappApplicationTests {

    private static final String LOG_FOLDER_PATH = "logs";
    private static final String LOG_FILE_PATH = "logs/application.log"; 

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FaqService faqService;

    @MockBean
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FaqRepository faqRepository;

    @Autowired
    private TestRestTemplate restTemplate;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Order(1)
    @Test
    void contextLoads() {
    }

    // Test for User entity with Lombok annotations
    @Test
    @Order(2)
    void Annotation_testUserHasLombokAnnotations() throws Exception {
        // Path to the User entity file
        Path entityFilePath = Paths.get("src/main/java/com/prjgrp/artf/model/User.java");

        // Read the content of the entity file as a string
        String entityFileContent = Files.readString(entityFilePath);

        // Check if @Data annotation exists for the User entity
        assertTrue(entityFileContent.contains("@Data"), "User entity should contain @Data annotation");
    }

    // Test for Faq entity with Lombok annotations
    @Test
    @Order(3)
    void Annotation_testFaqHasLombokAnnotations() throws Exception {
        // Path to the Faq entity file
        Path entityFilePath = Paths.get("src/main/java/com/prjgrp/artf/model/Faq.java");

        // Read the content of the entity file as a string
        String entityFileContent = Files.readString(entityFilePath);

        // Check if @Data annotation exists for the Faq entity
        assertTrue(entityFileContent.contains("@Data"), "Faq entity should contain @Data annotation");
    }

    // Test for User entity with @JsonIgnore annotations
    @Test
    @Order(4)
    void Annotation_testUserHasJsonIgnoreAnnotations() throws Exception {
        // Path to the User entity file
        Path entityFilePath = Paths.get("src/main/java/com/prjgrp/artf/model/User.java");

        // Read the content of the entity file as a string
        String entityFileContent = Files.readString(entityFilePath);

        // Check if @JsonIgnore annotation exists in the User entity
        assertTrue(entityFileContent.contains("@JsonIgnore"), "User entity should contain @JsonIgnore annotation");
    }

    // Test to check if UserRepository file exists in the specified path
    @Test
    @Order(5)
    public void Repository_testUserRepositoryFile() {
        // Define the path to the UserRepository file
        String filePath = "src/main/java/com/prjgrp/artf/repository/UserRepository.java";

        // Create a File object using the specified path
        File file = new File(filePath);

        // Check if the file exists and is indeed a file
        assertTrue(file.exists() && file.isFile(), "UserRepository file should exist and be a file");
    }

    // Test to check if FaqRepository file exists in the specified path
    @Test
    @Order(6)
    public void Repository_testFaqRepositoryFile() {
        // Define the path to the FaqRepository file
        String filePath = "src/main/java/com/prjgrp/artf/repository/FaqRepository.java";

        // Create a File object using the specified path
        File file = new File(filePath);

        // Check if the file exists and is indeed a file
        assertTrue(file.exists() && file.isFile(), "FaqRepository file should exist and be a file");
    }

    
    // FAQ Tests
    @Test
    @Order(7)
    public void CRUD_testCreateFAQ() throws Exception {
        Faq faq = new Faq(1L, "Question?", "Answer?");
        Mockito.when(faqService.createFaq(any(Faq.class))).thenReturn(faq);

        mockMvc.perform(post("/faqs")
                .contentType(MediaType.APPLICATION_JSON)
                .content(new ObjectMapper().writeValueAsString(faq)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.question").value("Question?"))
                .andExpect(jsonPath("$.answer").value("Answer?"));
    }

    @Test
    @Order(8)
    public void CRUD_testGetFAQById() throws Exception {
        Faq faq = new Faq(1L, "Question?", "Answer?");
        Mockito.when(faqService.getFaqById(anyLong())).thenReturn(faq);

        mockMvc.perform(get("/faqs/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.question").value("Question?"))
                .andExpect(jsonPath("$.answer").value("Answer?"));
    }

    @Test
    @Order(9)
    public void CRUD_testGetAllFAQs() throws Exception {
        Faq faq = new Faq(1L, "Question?", "Answer?");
        Mockito.when(faqService.getAllFaqs()).thenReturn(Collections.singletonList(faq));

        mockMvc.perform(get("/faqs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].question").value("Question?"))
                .andExpect(jsonPath("$[0].answer").value("Answer?"));
    }

    @Test
    @Order(10)
    public void CRUD_testUpdateFAQ() throws Exception {
        Faq faq = new Faq(1L, "Updated Question?", "Updated Answer?");
        Mockito.when(faqService.updateFaq(anyLong(), any(Faq.class))).thenReturn(faq);

        mockMvc.perform(put("/faqs/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(new ObjectMapper().writeValueAsString(faq)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.question").value("Updated Question?"))
                .andExpect(jsonPath("$.answer").value("Updated Answer?"));
    }

    @Test
    @Order(11)
    public void CRUD_testDeleteFAQ() throws Exception {
        Mockito.doNothing().when(faqService).deleteFaq(anyLong());

        mockMvc.perform(delete("/faqs/1"))
                .andExpect(status().isNoContent());
    }

    // User Tests
    @Test
    @Order(12)
    public void CRUD_testCreateUser() throws Exception {
        User user = new User(1L, "username", "user@example.com");
        Mockito.when(userService.createUser(any(User.class))).thenReturn(user);

        mockMvc.perform(post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(new ObjectMapper().writeValueAsString(user)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.username").value("username"))
                .andExpect(jsonPath("$.email").value("user@example.com"));
    }

    @Test
    @Order(13)
    public void CRUD_testGetUserById() throws Exception {
        User user = new User(1L, "username", "user@example.com");
        Mockito.when(userService.getUserById(anyLong())).thenReturn(user);

        mockMvc.perform(get("/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.username").value("username"))
                .andExpect(jsonPath("$.email").value("user@example.com"));
    }

    @Test
    @Order(14)
    public void CRUD_testGetAllUsers() throws Exception {
        User user = new User(1L, "username", "user@example.com");
        Mockito.when(userService.getAllUsers()).thenReturn(Collections.singletonList(user));

        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].username").value("username"))
                .andExpect(jsonPath("$[0].email").value("user@example.com"));
    }

    @Test
    @Order(15)
    public void CRUD_testUpdateUser() throws Exception {
        User user = new User(1L, "updatedUser", "updated@example.com");
        Mockito.when(userService.updateUser(anyLong(), any(User.class))).thenReturn(user);

        mockMvc.perform(put("/users/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(new ObjectMapper().writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.username").value("updatedUser"))
                .andExpect(jsonPath("$.email").value("updated@example.com"));
    }

    @Test
    @Order(16)
    public void CRUD_testDeleteUser() throws Exception {
        Mockito.doNothing().when(userService).deleteUser(anyLong());

        mockMvc.perform(delete("/users/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    @Order(17)
    void CRUD_testPathVariableAnnotations() throws Exception {
        // Path to the UserController entity file
        Path entityFilePath = Paths.get("src/main/java/com/prjgrp/artf/controller/UserController.java");

        // Read the content of the entity file as a string
        String entityFileContent = Files.readString(entityFilePath);

        // Check if @PathVariable annotation exists in the UserController
        assertTrue(entityFileContent.contains("@PathVariable"), "UserController should contain @PathVariable annotation");
    }

    @Test
    @Order(18)
    void CRUD_testRequestBodyAnnotations() throws Exception {
        // Path to the FaqController entity file
        Path entityFilePath = Paths.get("src/main/java/com/prjgrp/artf/controller/FaqController.java");

        // Read the content of the entity file as a string
        String entityFileContent = Files.readString(entityFilePath);

        // Check if @RequestBody annotation exists in the FaqController
        assertTrue(entityFileContent.contains("@RequestBody"), "FaqController should contain @RequestBody annotation");
    }
    
    // Test Case: JPQL_testFindFaqsByUserId
    @Test
    @Order(19)
    public void JPQL_testFindFaqsByUserId() {
        // Ensure unique username by deleting any existing user with the same username
        userRepository.deleteAll();
        
        // Create and save a user
        User user1 = new User();
        user1.setUsername("john_doe_" + System.currentTimeMillis()); // Unique username
        user1.setEmail("john.doe@example.com");
        user1 = userRepository.save(user1);

        // Create and save FAQs for the user
        Faq faq1 = new Faq();
        faq1.setQuestion("What is Yoga?");
        faq1.setAnswer("Yoga is a physical, mental, and spiritual practice.");
        faq1.setUser(user1);
        faqRepository.save(faq1);

        Faq faq2 = new Faq();
        faq2.setQuestion("How often should I practice Yoga?");
        faq2.setAnswer("It is recommended to practice Yoga regularly, at least 2-3 times a week.");
        faq2.setUser(user1);
        faqRepository.save(faq2);

        // Test finding FAQs by userId
        List<Faq> result = faqRepository.findFaqsByUserId(user1.getId());

        // Assert the result
        assertThat(result).isNotEmpty();
        assertThat(result.size()).isEqualTo(2);
    }

    // Test Case: JPQL_testFindUserByUsername
    @Test
    @Order(20)
    public void JPQL_testFindUserByUsername() {
        // Ensure unique username by deleting any existing user with the same username
        userRepository.deleteAll();
        
        // Create and save a user
        User user1 = new User();
        user1.setUsername("john_doe_" + System.currentTimeMillis()); // Unique username
        user1.setEmail("john.doe@example.com");
        user1 = userRepository.save(user1);

        // Test finding a user by username
        User result = userRepository.findUserByUsername(user1.getUsername());

        // Assert the result
        assertThat(result).isNotNull();
        assertThat(result.getUsername()).isEqualTo(user1.getUsername());
    }

    // Test Case: JPQL_testFindFaqsByQuestionText
    @Test
    @Order(21)
    public void JPQL_testFindFaqsByQuestionText() {
        // Ensure unique username by deleting any existing user with the same username
        userRepository.deleteAll();
        
        // Create and save a user
        User user1 = new User();
        user1.setUsername("john_doe_" + System.currentTimeMillis()); // Unique username
        user1.setEmail("john.doe@example.com");
        user1 = userRepository.save(user1);

        // Create and save FAQs for the user
        Faq faq1 = new Faq();
        faq1.setQuestion("What is Yoga?");
        faq1.setAnswer("Yoga is a physical, mental, and spiritual practice.");
        faq1.setUser(user1);
        faqRepository.save(faq1);

        Faq faq2 = new Faq();
        faq2.setQuestion("What is the meaning of Namaste?");
        faq2.setAnswer("Namaste means 'I bow to the divine in you.'");
        faq2.setUser(user1);
        faqRepository.save(faq2);

        // Test finding FAQs by question text
        List<Faq> result = faqRepository.findFaqsByQuestionContaining("Yoga");

        // Assert the result
        assertThat(result).isNotEmpty();
        assertThat(result.size()).isEqualTo(1);
        assertThat(result.get(0).getQuestion()).contains("Yoga");
    }

    // Test Case: JPQL_testCountFaqsByUserId
    @Test
    @Order(22)
    public void JPQL_testCountFaqsByUserId() {
        // Ensure unique username by deleting any existing user with the same username
        userRepository.deleteAll();
        
        // Create and save a user
        User user1 = new User();
        user1.setUsername("john_doe_" + System.currentTimeMillis()); // Unique username
        user1.setEmail("john.doe@example.com");
        user1 = userRepository.save(user1);

        // Create and save FAQs for the user
        Faq faq1 = new Faq();
        faq1.setQuestion("What is Yoga?");
        faq1.setAnswer("Yoga is a physical, mental, and spiritual practice.");
        faq1.setUser(user1);
        faqRepository.save(faq1);

        Faq faq2 = new Faq();
        faq2.setQuestion("How often should I practice Yoga?");
        faq2.setAnswer("It is recommended to practice Yoga regularly, at least 2-3 times a week.");
        faq2.setUser(user1);
        faqRepository.save(faq2);

        // Test counting FAQs by userId
        Long count = faqRepository.countFaqsByUserId(user1.getId());

        // Assert the result
        assertThat(count).isEqualTo(2);
    }

    @Test
    @Order(23)
    void PaginateSorting_testPaginateAndSortUserController() throws Exception {
    // Path to the UserController file
    Path entityFilePath = Paths.get("src/main/java/com/prjgrp/artf/controller/UserController.java");

    // Read the content of the entity file as a string
    String entityFileContent = Files.readString(entityFilePath);

    // Check if pagination and sorting endpoint exists
    assertTrue(entityFileContent.contains("public ResponseEntity<Page<User>> getAllUsersPaginateAndSort"),
            "UserController should contain /paginate endpoint for pagination and sorting");
    }

    @Test
    @Order(24)
    void PaginateSorting_testPaginateAndSortUserService() throws Exception {
        // Path to the UserService file
        Path entityFilePath = Paths.get("src/main/java/com/prjgrp/artf/service/UserService.java");

        // Read the content of the entity file as a string
        String entityFileContent = Files.readString(entityFilePath);

        // Check if pagination and sorting method exists in the service
        assertTrue(entityFileContent.contains("public Page<User> getAllUsersPaginateAndSort"),
                "UserService should contain getAllUsersPaginateAndSort method for pagination and sorting");
    }

    @Test
    @Order(25)
    void PaginateSorting_testPaginationUser() {
        // Simulate a GET request to fetch users with pagination
        ResponseEntity<String> response = restTemplate.getForEntity("/users?page=0&size=10", String.class);

        // Assert that the response status is OK
        assertEquals(HttpStatus.OK, response.getStatusCode(), "Response status should be OK");

        // Assert that the response body is not empty (assuming it's a JSON array of users)
        assertNotNull(response.getBody(), "Response body should not be null");
    }

    @Test
    @Order(26)
    void PaginateSorting_testPaginationFaqClass() {
        // Simulate a GET request to fetch users with pagination
        ResponseEntity<String> response = restTemplate.getForEntity("/faqs?page=0&size=10", String.class);

        // Assert that the response status is OK
        assertEquals(HttpStatus.OK, response.getStatusCode(), "Response status should be OK");

        // Assert that the response body is not empty (assuming it's a JSON array of users)
        assertNotNull(response.getBody(), "Response body should not be null");
    }

    @Test
    @Order(27)
    void MAPPING_testFaqEntityContainsJoinColumnAnnotation() throws Exception {
        // Path to the Faq entity file
        Path entityFilePath = Paths.get("src/main/java/com/prjgrp/artf/model/Faq.java");

        // Read the content of the entity file as a string
        String entityFileContent = Files.readString(entityFilePath);

        // Check if the @JoinColumn annotation exists in the Faq entity file
        assertTrue(entityFileContent.contains("@JoinColumn"), "Faq entity should contain @JoinColumn annotation for mapping relationships");
    }

    @Test
    @Order(28)
    void MAPPING_testUserEntityContainsOneToManyAnnotation() throws Exception {
        // Path to the User entity file
        Path entityFilePath = Paths.get("src/main/java/com/prjgrp/artf/model/User.java");

        // Read the content of the entity file as a string
        String entityFileContent = Files.readString(entityFilePath);

        // Check if the @OneToMany annotation exists in the User entity file
        assertTrue(entityFileContent.contains("@OneToMany"), "User entity should contain @OneToMany annotation for relationships");
    }

    @Test
    @Order(29)
    void MAPPING_testFaqEntityContainsManyToOneAnnotation() throws Exception {
        // Path to the Faq entity file
        Path entityFilePath = Paths.get("src/main/java/com/prjgrp/artf/model/Faq.java");

        // Read the content of the entity file as a string
        String entityFileContent = Files.readString(entityFilePath);

        // Check if the @ManyToOne annotation exists in the Faq entity file
        assertTrue(entityFileContent.contains("@ManyToOne"), "Faq entity should contain @ManyToOne annotation for relationships");
    } 

    @Test
    @Order(30)
    public void SwaggerUI_testConfigurationFolder() { 
        String directoryPath = "src/main/java/com/prjgrp/artf/configuration"; // Replace with the path to your directory 
        File directory = new File(directoryPath); 
        assertTrue(directory.exists() && directory.isDirectory(), "The specified configuration folder should exist and be a directory.");
    }

    @Test
    @Order(31)
    public void SwaggerUI_testCustomOpenAPIBeanCreation() {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SwaggerConfig.class);
        OpenAPI openAPI = context.getBean(OpenAPI.class);

        assertNotNull(openAPI, "OpenAPI bean should not be null.");
        Info info = openAPI.getInfo();
        assertNotNull(info, "OpenAPI Info should not be null.");
        assertEquals("My API", info.getTitle(), "API title should match the expected value.");
        assertEquals("1.0", info.getVersion(), "API version should match the expected value.");
        assertEquals("API documentation using Swagger", info.getDescription(), "API description should match the expected value.");
        context.close();
    }

    @Test
    @Order(32)
    public void SwaggerUI_testCustomOpenAPIMethodIsAnnotatedWithBean() throws NoSuchMethodException {
        Method method = SwaggerConfig.class.getDeclaredMethod("customOpenAPI");
        Bean beanAnnotation = method.getAnnotation(Bean.class);
        assertTrue(beanAnnotation != null, "customOpenAPI method should be annotated with @Bean.");
    }

    @Test
    @Order(33)
    public void SwaggerUI_testConfigurationAnnotation() {
        Configuration configurationAnnotation = SwaggerConfig.class.getAnnotation(Configuration.class);
        assertTrue(configurationAnnotation != null, "SwaggerConfig should be annotated with @Configuration.");
    }
    @Test
    @Order(34)
    void SwaggerUI_testSwaggerUIEndpointIsAccessible() {
        // Make a GET request to the Swagger UI URL
        ResponseEntity<String> response = restTemplate.getForEntity("/swagger-ui/index.html", String.class);

        // Assert that the endpoint returns a 200 OK status
        assertEquals(HttpStatus.OK, response.getStatusCode(), "Swagger UI endpoint is not accessible");
    }  

    @Test
    @Order(35)
    public void Log_testLogFolderAndFileCreation() {
        // Check if the "logs" folder exists
        File logFolder = new File(LOG_FOLDER_PATH);
        assertTrue(logFolder.exists(), "Log folder should be created");

        // Check if the "application.log" file exists inside the "logs" folder
        File logFile = new File(LOG_FILE_PATH);
        assertTrue(logFile.exists(), "Log file should be created inside 'logs' folder");
    }

    @Test
    @Order(36)
    void AOP_testAOPConfigFile() {
        // Path to the LoggingAspect class file
        String filePath = "src/main/java/com/prjgrp/artf/aspect/LoggingAspect.java";

        // Create a File object
        File file = new File(filePath);

        // Assert that the file exists and is a valid file
        assertTrue(file.exists() && file.isFile(), "LoggingAspect.java file should exist at the specified path.");
    }

    @Test
    @Order(37)
    void AOP_testAOPConfigFileAspect() throws Exception {
        // Path to the LoggingAspect class file
        Path aspectFilePath = Paths.get("src/main/java/com/prjgrp/artf/aspect/LoggingAspect.java");

        // Read the content of the aspect file
        String aspectFileContent = Files.readString(aspectFilePath);

        // Check if the file contains @Aspect annotation to ensure it's an Aspect class
        assertTrue(aspectFileContent.contains("@Aspect"), "The LoggingAspect.java should be annotated with @Aspect.");

        // Check if the file contains the logger definition to ensure logging functionality is implemented
        assertTrue(aspectFileContent.contains("private static final Logger logger"), "The LoggingAspect.java should define a logger for logging.");
    }

    @Test
    @Order(38)
    void AOP_testAspectMethods() throws Exception {
        // Path to the LoggingAspect class file
        Path aspectFilePath = Paths.get("src/main/java/com/prjgrp/artf/aspect/LoggingAspect.java");

        // Read the content of the aspect file
        String aspectFileContent = Files.readString(aspectFilePath);

        // Check for @Before and @AfterReturning annotations to ensure aspect methods are properly defined
        assertTrue(aspectFileContent.contains("@Before"), "@Before annotation should be present in the LoggingAspect.java");
        assertTrue(aspectFileContent.contains("@AfterReturning"), "@AfterReturning annotation should be present in the LoggingAspect.java");
    }

    @Test
    @Order(39)
    void AOP_testLoggingStatements() throws Exception {
        // Path to the LoggingAspect class file
        Path aspectFilePath = Paths.get("src/main/java/com/prjgrp/artf/aspect/LoggingAspect.java");

        // Read the content of the aspect file
        String aspectFileContent = Files.readString(aspectFilePath);

        // Check if logging statements are present in the aspect methods
        assertTrue(aspectFileContent.contains("logger.info"), "The LoggingAspect.java should contain logger.info statements for logging.");
    }
}
