package com.pi.CitoyenWebService;

import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Configuration;
@Configuration
public class JerseyConfig extends ResourceConfig {
    public JerseyConfig (){
        register(WebService.class);
        register(CorsFilter.class);
    }
}
