package com.factory.method.factory;

import com.factory.method.implementations.*;
import com.factory.method.interfaces.Notificacion;

public class NotificationFactory {

    public static Notificacion crearNotificacion(String tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo de notificación no puede ser nulo");
        }

        switch (tipo.toLowerCase()) {
            case "email":
                return new NotificationEmail();
            case "sms":
                return new NotificationSMS();
            case "whatsapp":
                return new NotificationWhatsApp();
            default:
                throw new IllegalArgumentException("Tipo de notificación no válido: " + tipo);
        }
    }
}