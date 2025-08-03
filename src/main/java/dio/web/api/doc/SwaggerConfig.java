package dio.web.api.doc;

import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public io.swagger.v3.oas.models.OpenAPI customOpenAPI() {
        return new io.swagger.v3.oas.models.OpenAPI()
                .info(new Info()
                        .title("Title - Rest API")
                        .description("API exemplo de uso de SpringBoot Rest API")
                        .version("1.0.0")
                        .termsOfService("Termo de uso: Open Source")
                        .license(new io.swagger.v3.oas.models.info.License().name("Licença - Sua Empresa").url("https://www.seusite.com.br"))
                        .contact(new Contact()
                                .name("Seu Nome")
                                .url("https://www.seusite.com.br")
                                .email("voce@seusite.com.br")
                        )
                );
    }
}
