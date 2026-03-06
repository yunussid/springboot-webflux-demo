package com.example.webflux;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@SpringBootTest
class SpringbootWebfluxDemoApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    public void TestMono(){
        Mono<String> stringMono = Mono.just("Hello, WebFlux!");
        stringMono.subscribe((element)->{
                System.out.println("Received: " + element);
        });
    }

    @Test
    public void testFlux() {
        Flux<String> stringFlux = Flux.just("Spring", "WebFlux", "Reactive")
                .log();
        stringFlux.subscribe((element) -> {
            System.out.println("Received: " + element);
        });
    }
}
