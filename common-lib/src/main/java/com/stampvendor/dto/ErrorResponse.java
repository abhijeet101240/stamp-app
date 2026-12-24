package com.stampvendor.dto;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.Map;

public record ErrorResponse (

     LocalDateTime timestamp,

     int status,

     String error,

     String message,

     Map<String, String> fieldErrors
) {}
