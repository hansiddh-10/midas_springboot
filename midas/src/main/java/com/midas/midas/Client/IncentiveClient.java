package com.midas.midas.Client;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
public class IncentiveClient {

    @Value("${incentive.service.url}")
    private String url;

    public float getBonus(float money) {
        RestTemplate template = new RestTemplate();
        ResponseEntity<Float> response =
                template.getForEntity(url + "/depositamount/" + money, Float.class);

        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
            return response.getBody();
        }
        return 0.0f; // fallback
    }

}
