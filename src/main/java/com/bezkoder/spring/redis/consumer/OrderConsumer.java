package com.bezkoder.spring.redis.consumer;

import com.bezkoder.spring.redis.model.StockPojo;
import com.bezkoder.spring.redis.service.TutorialService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Date;

@Slf4j
@Component
public class OrderConsumer {
    private final TutorialService service;

    @Autowired
    public OrderConsumer (TutorialService service) {
        this.service = service;
    }

    @KafkaListener(topics = "orderTopic", groupId = "update-stock-group")
    public void consume(StockPojo stockPojo) {
        log.info("Consumed message: {} at: {}", stockPojo.toString(), new Date());

        service.updateStock(stockPojo.getTutorialId(), stockPojo.getQuantity());
    }
}
