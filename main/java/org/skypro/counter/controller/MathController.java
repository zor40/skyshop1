package org.skypro.counter.controller;

import org.skypro.counter.exception.DivisionByZeroException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// Пример использования ResponseEntity в Spring RestController
@RestController
public class MathController {

    // Метод, который принимает два параметра и делит их. Самостоятельно обрабатывает свои исключительные ситуации.
    // Зайдите при запущенном приложении по адресу http://localhost:8081/myapplication/divide?a=11&b=0 чтобы увидеть результат
    @GetMapping("/divide")
    public ResponseEntity<String> divide(@RequestParam("a") int a, @RequestParam("b") int b) {
        // Проверка, что делитель не равен нулю
        if (b == 0) {
            // Возвращаем ошибку 400 Bad Request, если делитель ноль
            return ResponseEntity.badRequest().body("На ноль делить нельзя");
        }
        // Если все нормально, возвращаем результат деления
        return ResponseEntity.ok(String.valueOf(a / b));
    }

    // Метод контроллера, выполняющий деление, но может выбросить исключение в случае деления на ноль.
    // Исключение обрабатывается методом контроллера divisionByZeroHandler, помеченным аннотацией ExceptionHandler.
    // Если другой контроллер (например CounterController) выбросит такое исключение, оно не будет обработано методом
    // из этого контроллера.
    // Зайдите при запущенном приложении по адресу http://localhost:8081/myapplication/divide-or-throw?a=11&b=0 чтобы увидеть результат
    @GetMapping("/divide-or-throw")
    public String divideOThrow(@RequestParam("a") int a, @RequestParam("b") int b) {
        return String.valueOf(a / b); // Возможное исключение ArithmeticException
    }

    // Метод контроллера, выполняющий деление и выбрасывающий кастомное исключение при валидации
    // входящих параметров. Исключение обрабатывается в общем обработчике GlobalExceptionHandler.
    // Даже если CounterController выбросит таое исключение - GlobalExceptionHandler его тоже обработает.
    // Зайдите при запущенном приложении по адресу http://localhost:8081/myapplication/divide-after-validate?a=11&b=0 чтобы увидеть результат
    @GetMapping("/divide-after-validate")
    public String count(@RequestParam("a") int a, @RequestParam("b") int b) {
        if (b == 0) {
            // Выбрасываем собственное исключение, если b равно нулю
            throw new DivisionByZeroException();
        }
        return String.valueOf(a / b);
    }

    // Обработчик исключений ArithmeticException
    @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<String> divisionByZeroHandler(ArithmeticException e) {
        // Проверяем, вызвано ли исключение делением на ноль
        if (e.getMessage().contains("by zero")) {
            // Возвращаем статус 400 Bad Request с сообщением
            return ResponseEntity.badRequest().body("На ноль делить нельзя");
        } else {
            // В остальных случаях возвращаем статус 500 Internal Server Error
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }
}