package com.bezkoder.spring.redis.model;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class StockPojo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private long tutorialId;
    private Integer quantity;
}
