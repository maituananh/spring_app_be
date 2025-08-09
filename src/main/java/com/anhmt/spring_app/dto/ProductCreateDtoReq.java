package com.anhmt.spring_app.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductCreateDtoReq {
  private String name;
  private String description;
  private double price;
}
