package com.solarops.common.health;

import org.springframework.stereotype.Service;

@Service
public class HealthService {
    public String getHealthStatus(){
        return "SolarOps is running Successfully!!!";
    }
}
