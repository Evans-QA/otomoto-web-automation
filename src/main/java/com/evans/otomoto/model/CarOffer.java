package com.evans.otomoto.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CarOffer {
    private String title;
    private String link;
    private String imageUrl;
    private String contact;
}
