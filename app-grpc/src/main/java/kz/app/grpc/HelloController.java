package kz.app.grpc;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {

    private final HelloGrpcClient client;

    public HelloController(HelloGrpcClient client) {
        this.client = client;
    }

    @GetMapping("/hello")
    public String sayHello(@RequestParam String name) {
        return client.sendHello(name);
    }
}
