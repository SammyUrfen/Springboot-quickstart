package com.SammyUrfen.quickstart.services.impl;

import com.SammyUrfen.quickstart.services.RedPrinter;
import org.springframework.stereotype.Component;

@Component
public class EnglishRedPrinter implements RedPrinter {
    @Override
    public String print() {return "red";}
}
