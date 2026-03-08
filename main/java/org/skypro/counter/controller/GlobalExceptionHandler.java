package org.skypro.counter.controller;

import org.skypro.counter.exception.DivisionByZeroException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

   // Глобальный обработчик исключений DivisionByZeroException
   @ExceptionHandler(DivisionByZeroException.class)
   public ResponseEntity<String> handleDivisionByZeroException(DivisionByZeroException e) {
      // Возвращаем статус 400 Bad Request с сообщением об ошибке
      return ResponseEntity.badRequest().body(e.getMessage());
   }
}