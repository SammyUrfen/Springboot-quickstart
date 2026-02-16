package com.SammyUrfen.quickstart.services.impl;

import com.SammyUrfen.quickstart.services.BluePrinter;
import org.springframework.stereotype.Component;

@Component
public class EnglishBluePrinter implements BluePrinter {
    @Override
    public String print(){return "blue";}
}
