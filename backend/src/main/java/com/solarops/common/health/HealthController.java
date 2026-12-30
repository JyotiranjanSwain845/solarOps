package com.solarops.common.health;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/health")
public class HealthController {

    private final HealthService health;
    public HealthController(HealthService healthService){

        this.health = healthService;
    }
    @GetMapping()
    public String checkHealth(){
        return health.getHealthStatus();
    }
}
