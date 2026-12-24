package uk.ac.westminster.products_api;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

/**
 - Week 1 starter controller.
 - Already provided:
 -   GET /hello   -> a simple greeting
 -   GET /status  -> a simple status message
 - TODO (Lab Activity 3):
 -   Add a new endpoint GET /goodbye that returns the String
 -   "Goodbye from Spring Boot!"
 */

@RestController
public class HelloController {

    @Operation(
            summary = "Return a greeting message",
            description = "Returns a simple greeting string from the API."
    )
    @GetMapping("/hello")
    public String hello(){
        return "Hello from Spring Boots!";
    }

    @Operation(
            summary = "Get API status",
            description = "Returns a message indicating the API is running along with the current date."
    )
    @GetMapping("/status")
    public String status(){
        return "API running -" + LocalDate.now().toString();
    }

    @Operation(
            summary = "Return a goodbye message",
            description = "Returns a farewell string from Spring Boot."
    )
    @GetMapping("/goodbye")
    public String goodbye() {return "Goodbye from Spring Boot!";}

}