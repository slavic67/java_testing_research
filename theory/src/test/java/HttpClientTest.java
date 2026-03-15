import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.*;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HttpClientTest {
    public HttpClient client;

    @BeforeEach
    public void init() {
        /** @BeforeEach. - Junit будет вызывать этот метод перед каждым тестовым методом.
         * @AfterEach. - метод, который будет вызываться каждый раз после очередного тестового метода*/
        client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .followRedirects(HttpClient.Redirect.NORMAL)
                .connectTimeout(Duration.ofSeconds(20))
//                .proxy(ProxySelector.of(new InetSocketAddress("proxy.example.com", 80)))
//                .authenticator(Authenticator.getDefault())
                .build();
    }

    @Test
    public void send200() throws URISyntaxException, IOException, InterruptedException {
        //Создаем объект HttpRequst()
        HttpRequest request = HttpRequest.newBuilder(new URI("https://google.com")).build();

        //Вызываем метод send()
        HttpResponse response = client.send(request, HttpResponse.BodyHandlers.ofString());
        assertEquals(200, response.statusCode());
    }

    @Test public void send404() throws Exception {
        //Создаем объект HttpRequst()
        HttpRequest request = HttpRequest.newBuilder(new URI("https://google.com/unknown")).build();
        //Вызываем метод send() HttpResponse
        var response = client.send(request, HttpResponse.BodyHandlers.ofString());
        assertEquals(404, response.statusCode());
    }
}
