package com.factory.method.implementations;

import com.factory.method.interfaces.Notificacion;
import org.springframework.stereotype.Component;

@Component
public class NotificationEmail implements Notificacion {
    @Override
    public String enviar() {
        return "Enviando notificación por CORREO ELECTRÓNICO";
    }
}