package ai.hades;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
class HadesController {

    private final HadesService service;

    HadesController(HadesService service) {
        this.service = service;
    }

    @GetMapping(value = "/api/v{version}/stream")
    ResponseEntity<Flux<String>> stream(@RequestParam String text) {
        return ResponseEntity.ok(service.stream(text));
    }
}