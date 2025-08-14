package com.example.nullness_actuator;

import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.lang.Nullable;

/**
 * @author Moritz Halbritter
 */
@Endpoint(id = "my")
public class MyEndpoint {
    // Change the @Nullable from Spring to JSpecify and 'management.endpoint.my.cache.time-to-live' disappears from build/classes/**/META-INF/spring-configuration-metadata.json
    @ReadOperation
    public String read(@Nullable String param) {
        return "Hello World";
    }
}
