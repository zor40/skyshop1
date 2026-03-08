package org.skypro.counter.exception;

public class DivisionByZeroException extends RuntimeException {
   // Конструктор по умолчанию
   public DivisionByZeroException() {
      super("На ноль делить нельзя");
   }
}