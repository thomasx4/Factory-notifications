package com.factory.method.service;

import com.factory.method.factory.NotificationFactory;
import com.factory.method.interfaces.Notificacion;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public String enviarNotificacion(String tipo) {
        Notificacion notificacion = NotificationFactory.crearNotificacion(tipo);
        return notificacion.enviar();
    }
}