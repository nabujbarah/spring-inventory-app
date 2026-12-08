package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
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

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        if (partRepository.count() == 0 && productRepository.count() == 0) {


            OutsourcedPart sheaButter = new OutsourcedPart();
            sheaButter.setName("Shea Butter");
            sheaButter.setCompanyName("Natural Oils Co.");
            sheaButter.setPrice(5.99);
            sheaButter.setInv(50);
            sheaButter.setMinInv(2);
            sheaButter.setMaxInv(55);

            OutsourcedPart aloeGel = new OutsourcedPart();
            aloeGel.setName("Aloe Vera Gel");
            aloeGel.setCompanyName("Green Leaf Supplies");
            aloeGel.setPrice(4.99);
            aloeGel.setInv(40);
            aloeGel.setMinInv(5);
            aloeGel.setMaxInv(45);

            InhousePart aloeBlend = new InhousePart();
            aloeBlend.setName("Aloe Hydration Blend");
            aloeBlend.setPrice(4.99);
            aloeBlend.setInv(40);
            aloeBlend.setMinInv(5);
            aloeBlend.setMaxInv(45);
            aloeBlend.setPartId(101);


            OutsourcedPart bottleSingle = new OutsourcedPart();
            bottleSingle.setName("Shampoo Bottle (Single)");
            bottleSingle.setCompanyName("Packaging Plus");
            bottleSingle.setPrice(1.50);
            bottleSingle.setInv(100);
            bottleSingle.setMinInv(20);
            bottleSingle.setMaxInv(150);


            OutsourcedPart bottlePack = new OutsourcedPart();
            bottlePack.setName("Shampoo Bottle (6-Pack)");
            bottlePack.setCompanyName("Packaging Plus");
            bottlePack.setPrice(8.00);
            bottlePack.setInv(25);
            bottlePack.setMinInv(5);
            bottlePack.setMaxInv(35);

            partRepository.save(sheaButter);
            partRepository.save(aloeGel);
            partRepository.save(aloeBlend);
            partRepository.save(bottleSingle);
            partRepository.save(bottlePack);




            List<Part> allParts = (List<Part>) partRepository.findAll();
            for(Part part : allParts) {
                System.out.println(part.getName() + " " +
                        (part instanceof OutsourcedPart
                                ? ((OutsourcedPart) part).getCompanyName()
                                : "Inhouse Part"));
            }


            Product curlCream = new Product("Curl Defining Cream", 14.99, 20);
            Product leaveIn = new Product("Leave-In Conditioner", 12.99, 25);
            Product refreshSpray = new Product("Curl Refresh Spray", 9.99, 30);
            Product deepMask = new Product("Deep Conditioning Mask", 16.99, 15);
            Product starterKit = new Product("Curly Hair Starter Kit", 39.99, 10);

            productRepository.save(curlCream);
            productRepository.save(leaveIn);
            productRepository.save(refreshSpray);
            productRepository.save(deepMask);
            productRepository.save(starterKit);
        }


            System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());

    }
}
