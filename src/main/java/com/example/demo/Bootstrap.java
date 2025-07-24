package com.example.demo;

import com.example.demo.dao.CustomerRepository;
import com.example.demo.dao.DivisionRepository;
import com.example.demo.entities.Customer;
import com.example.demo.entities.Division;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Bootstrap implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final DivisionRepository divisionRepository;

    public Bootstrap(CustomerRepository customerRepository, DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (customerRepository.count() == 1) {
            Division tonyDiv = divisionRepository.findById(4L).orElse(null);
            Division peterDiv = divisionRepository.findById(38L).orElse(null);
            Division sherlockDiv = divisionRepository.findById(101L).orElse(null);
            Division frasierDiv = divisionRepository.findById(46L).orElse(null);
            Division poirotDiv = divisionRepository.findById(101L).orElse(null);

            Customer tony = new Customer();
            tony.setFirstName("Tony");
            tony.setLastName("Stark");
            tony.setAddress("10880 Malibu Point");
            tony.setPostal_code("90265");
            tony.setPhone("(123)456-7890");
            tony.setDivision(tonyDiv);

            Customer peter = new Customer();
            peter.setFirstName("Peter");
            peter.setLastName("Griffin");
            peter.setAddress("31 Spooner St");
            peter.setPostal_code("02907");
            peter.setPhone("(123)456-7890");
            peter.setDivision(peterDiv);

            Customer sherlock = new Customer();
            sherlock.setFirstName("Sherlock");
            sherlock.setLastName("Holmes");
            sherlock.setAddress("221B Baker St");
            sherlock.setPostal_code("NW1 6XE");
            sherlock.setPhone("(123)456-7890");
            sherlock.setDivision(sherlockDiv);

            Customer frasier = new Customer();
            frasier.setFirstName("Frasier");
            frasier.setLastName("Crane");
            frasier.setAddress("Apartment 1901, Elliott Bay Towers");
            frasier.setPostal_code("98101");
            frasier.setPhone("(123)456-7890");
            frasier.setDivision(frasierDiv);

            Customer poirot = new Customer();
            poirot.setFirstName("Hercule");
            poirot.setLastName("Poirot");
            poirot.setAddress("Apt. 56B, Whitehaven Mansions");
            poirot.setPostal_code("EC2Y 5HN");
            poirot.setPhone("(123)456-7890");
            poirot.setDivision(poirotDiv);

            customerRepository.save(tony);
            customerRepository.save(peter);
            customerRepository.save(sherlock);
            customerRepository.save(frasier);
            customerRepository.save(poirot);
        }
    }
}
