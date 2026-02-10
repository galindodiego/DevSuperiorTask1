package com.galindo.task1.services;


import com.galindo.task1.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {


    public double shipment(double amount) {
        double valorShip = amount;
        if(valorShip < 100){
            return  20;
        }
        if (valorShip > 100 && valorShip < 200){
            return 12;
        }
        return 0;
        }

    }


