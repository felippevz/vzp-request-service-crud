package dev.felippevaz;

import com.sun.net.httpserver.HttpsConfigurator;
import dev.felippevaz.controllers.ProductController;
import dev.felippevaz.repository.ProductRepository;
import dev.felippevaz.server.RequestServer;
import dev.felippevaz.services.ProductService;
import ignore.Utils;

import java.util.concurrent.Executors;


public class Main {
    static void main() {

        RequestServer server = new RequestServer(8080);

        server.setExecutor(Executors.newFixedThreadPool(15));
        server.setBackLog(1024);
        server.setHttpsConfigurator(new HttpsConfigurator(Utils.getDefaultSSLContext()));

        ProductRepository repository = new ProductRepository();
        ProductService service = new ProductService(repository);
        ProductController controller = new ProductController(service);

        server.registerController(controller);

        server.start();
    }
}
