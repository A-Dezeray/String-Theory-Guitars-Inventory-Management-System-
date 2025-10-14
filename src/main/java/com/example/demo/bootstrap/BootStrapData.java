package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.InhousePartRepository;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;
    private final InhousePartRepository inhousePartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository, InhousePartRepository inhousePartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
        this.inhousePartRepository=inhousePartRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        if (productRepository.count() == 0 && partRepository.count() == 0) {

            // In-house Parts
            InhousePart body = new InhousePart();
            body.setName("Guitar Body");
            body.setInv(17);
            body.setPrice(95.00);
            body.setId(100L);
            body.setMinInv(1);
            body.setMaxInv(100);
            inhousePartRepository.save(body);

            InhousePart neck = new InhousePart();
            neck.setName("Guitar Neck");
            neck.setInv(22);
            neck.setPrice(60.00);
            neck.setId(101L);
            neck.setMinInv(1);
            neck.setMaxInv(100);
            inhousePartRepository.save(neck);

            // Outsourced Parts
            OutsourcedPart strings = new OutsourcedPart();
            strings.setCompanyName("Simple Strum & Co.");
            strings.setName("Guitar Strings");
            strings.setInv(75);
            strings.setPrice(12.00);
            strings.setId(200L);
            strings.setMinInv(1);
            strings.setMaxInv(100);
            outsourcedPartRepository.save(strings);

            OutsourcedPart pickups = new OutsourcedPart();
            pickups.setCompanyName("Amp Sounds");
            pickups.setName("Guitar Pickups");
            pickups.setInv(28);
            pickups.setPrice(45.00);
            pickups.setId(201L);
            pickups.setMinInv(1);
            pickups.setMaxInv(100);
            outsourcedPartRepository.save(pickups);

            OutsourcedPart tuners = new OutsourcedPart();
            tuners.setCompanyName("Fine Tuned INC.");
            tuners.setName("Guitar Tuners");
            tuners.setInv(30);
            tuners.setPrice(18.00);
            tuners.setId(202L);
            tuners.setMinInv(1);
            tuners.setMaxInv(100);
            outsourcedPartRepository.save(tuners);

            OutsourcedPart picks = new OutsourcedPart();
            picks.setCompanyName("Pik Me Ups Ltd.");
            picks.setName("Guitar Picks");
            picks.setInv(34);
            picks.setPrice(4.00);
            picks.setId(203L);
            picks.setMinInv(1);
            picks.setMaxInv(100);
            outsourcedPartRepository.save(picks);

            // Products
            Product acoustic = new Product();
            acoustic.setName("Acoustic Guitar");
            acoustic.setInv(12);
            acoustic.setPrice(250.00);
            acoustic.setId(300L);
            productRepository.save(acoustic);

            Product electric = new Product();
            electric.setName("Electric Guitar");
            electric.setInv(17);
            electric.setPrice(420.00);
            electric.setId(301L);
            productRepository.save(electric);

            Product classical = new Product();
            classical.setName("Classical Guitar");
            classical.setInv(9);
            classical.setPrice(360.00);
            classical.setId(302L);
            productRepository.save(classical);

            Product travel = new Product();
            travel.setName("Travel Guitar");
            travel.setInv(14);
            travel.setPrice(280.00);
            travel.setId(303L);
            productRepository.save(travel);

            Product bass = new Product();
            bass.setName("Bass Guitar");
            bass.setInv(21);
            bass.setPrice(200.00);
            bass.setId(304L);
            productRepository.save(bass);

            // Print verification
            System.out.println("In-house Parts:");
            inhousePartRepository.findAll().forEach(part -> System.out.println(part.getName()));

            System.out.println("Outsourced Parts:");
            outsourcedPartRepository.findAll().forEach(part -> System.out.println(part.getName() + " from " + part.getCompanyName()));

            System.out.println("Products:");
            productRepository.findAll().forEach(product -> System.out.println(product.getName()));
        } else {
            System.out.println("Sample inventory already exists. Skipping bootstrap.");
        }
    }
}
