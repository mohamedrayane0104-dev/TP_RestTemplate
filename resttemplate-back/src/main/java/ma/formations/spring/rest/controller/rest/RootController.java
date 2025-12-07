package ma.formations.spring.rest.controller.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Simple landing endpoint to avoid Whitelabel errors on root URL.
 */
@RestController
public class RootController {

    @GetMapping("/")
    public ResponseEntity<String> home() {
        return ResponseEntity.ok("REST backend is running. Use /rest/emp endpoints or the front-end on port 9191.");
    }
}
