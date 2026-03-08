package org.skypro.counter.controller;

import org.apache.commons.lang3.time.StopWatch;
import org.skypro.counter.service.CounterService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

// Наш контроллер
@RestController
public class CounterController {

   private final CounterService counterService;

   // Конструктор для инъекции зависимостей
   public CounterController(CounterService counterService) {
      this.counterService = counterService;
   }

   @GetMapping("/counter")
   public String count() throws InterruptedException {
      // Создаем экземпляр StopWatch и начинаем отсчет времени.
      StopWatch watch = StopWatch.createStarted();

      // добавим ожидание до 50мс, а то метод вполняется слишком быстро
      Thread.sleep(new Random().nextInt(50));

      // Инкрементируем счетчик
      counterService.increment();

      // Останавливаем таймер
      watch.stop();

      // Формируем ответ с количеством запросов и временем выполнения
      String response = "Количество запросов: " + counterService.getCount();
      String time = "Время обработки запроса: " + watch.getTime()
              + " миллисекунд";
      return response + "\\n" + time;
   }

}