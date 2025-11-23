package com.example.user.management.system.dto;

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class ExceptionDetails {

   private Instant timestamp;
   
   private String method;

   private String path;

   private int status;
   
   private String message;
   
   public ExceptionDetails() {
       this.timestamp = Instant.now();
   }
}
