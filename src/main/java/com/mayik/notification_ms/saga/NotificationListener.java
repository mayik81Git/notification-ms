package com.mayik.notification_ms.saga;

import com.mayik.notification_ms.model.Order;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {

    @RabbitListener(queues = "notification-queue")
    public void handleOrderCompleted(@Payload Order order) {
        System.out.println("Notificación: Recibido evento de Pedido Completado para el pedido " + order.getId());

        // Lógica para enviar la notificación al cliente (email, SMS, etc.)
        // ...

        System.out.println("Notificación: Enviada notificación al cliente " + order.getUserId() + " sobre el pedido " + order.getId());
    }
}
