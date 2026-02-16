package com.SammyUrfen.quickstart;

import java.util.logging.Logger;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.SammyUrfen.quickstart.services.impl.ColourPrinterImpl;
import com.SammyUrfen.quickstart.services.ColourPrinter;

@SpringBootApplication
public class ColoursApplication implements CommandLineRunner {
	private static final Logger log = Logger.getLogger(ColoursApplication.class.getName());

    private ColourPrinter colourPrinter;

    public ColoursApplication(ColourPrinter colourPrinter) {
        this.colourPrinter = colourPrinter;
    }

	public static void main(String[] args) {
		SpringApplication.run(ColoursApplication.class, args);
	}

    @Override
    public void run(final String... args) {
        log.info(colourPrinter.print());
    }
}
 