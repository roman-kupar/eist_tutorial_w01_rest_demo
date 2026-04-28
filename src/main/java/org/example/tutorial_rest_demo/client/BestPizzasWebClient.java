package org.example.tutorial_rest_demo.client;

import org.example.tutorial_rest_demo.dto.CreateDeliveryResponseDto;
import org.example.tutorial_rest_demo.dto.IngredientDto;
import org.example.tutorial_rest_demo.dto.PizzaDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

public class BestPizzasWebClient {

    private static final Logger log = LoggerFactory.getLogger(BestPizzasWebClient.class);
    private final WebClient webClient;

    public BestPizzasWebClient(String baseUrl) {
        this.webClient = WebClient.builder().baseUrl(baseUrl).build();
    }

    public static void main(String[] args) {
        BestPizzasWebClient client = new BestPizzasWebClient("http://localhost:8080/api/pizzas");

        client.getPizzaByName("Margherita");
        client.getPizzaIngredients("Prosciutto");
        client.createDelivery();
        client.getPizzaByName("Hawaiian");
    }

    public void getPizzaByName(String name) {
        log.info("Requesting pizza: {}", name);
        try {
            PizzaDto pizza = webClient.get()
                    .uri("/{name}", name)
                    .retrieve()
                    .bodyToMono(PizzaDto.class)
                    .block();

            log.info("Received Pizza: {}", pizza);
        } catch (WebClientResponseException.NotFound e) {
            log.error("Pizza '{}' not found (404)", name);
        } catch (Exception e) {
            log.error("Error fetching pizza: {}", e.getMessage());
        }
    }

    public void getPizzaIngredients(String name) {
        log.info("Requesting ingredients for pizza: {}", name);
        try {
            IngredientDto[] ingredients = webClient.get()
                    .uri("/{name}/ingredients", name)
                    .retrieve()
                    .bodyToMono(IngredientDto[].class)
                    .block();

            log.info("Received Ingredients for {}: {}", name, ingredients);
        } catch (WebClientResponseException.NotFound e) {
            log.error("Ingredients for pizza '{}' not found (404)", name);
        } catch (Exception e) {
            log.error("Error fetching ingredients: {}", e.getMessage());
        }
    }

    public void createDelivery() {
        try {
            CreateDeliveryResponseDto response = webClient.post()
                    .uri("/deliveries")
                    .retrieve()
                    .bodyToMono(CreateDeliveryResponseDto.class)
                    .block();

            log.info("Delivery Created: ID={}, Estimated Time={} mins", response.getDeliveryId(), response.getEstimatedTime());
        } catch (Exception e) {
            log.error("Error creating delivery: {}", e.getMessage());
        }
    }
}
