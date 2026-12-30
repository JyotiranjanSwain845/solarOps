package com.solarops.common.health;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HealthServiceTest {
    @Test
    void shouldReturnSuccessfulHealthStatus(){
        //Arrange
        HealthService healthService = new HealthService();

        //Act
        String res = healthService.getHealthStatus();

        //Assert
        assertEquals(
                "SolarOps is running Successfully!!!",
                res
        );

    }
}
