package practice.vipul.cloudconfigfilesystemserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class CloudConfigFilesystemServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(CloudConfigFilesystemServerApplication.class, args);
    }

}