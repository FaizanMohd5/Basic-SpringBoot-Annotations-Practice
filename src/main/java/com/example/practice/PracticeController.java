package com.example.practice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class PracticeController {

    private final List<PracticeModel> data;

    public PracticeController(){
        data = new ArrayList<>();

        PracticeModel practiceModel1 = new PracticeModel(1, "Shoes", 4.5, "fogjdhkghfjwrjityhj  h eornf nef cwgb ncklnfbgk");
        PracticeModel practiceModel2 = new PracticeModel(2, "Board", 2.5, "ryjilgf shoesgsdsffbasdsfb bugnghmngft chal,jmndfsfnhgj,gdfgega");
        PracticeModel practiceModel3 = new PracticeModel(3, "Shirt", 5.0, "sfdsfsdfsery bsfdsdfad shosadfdsfes bsdfsadfdsfut chalesdfga");
        PracticeModel practiceModel4 = new PracticeModel(4, "Pans", 1.5, "Versdgasgsfgsfg chalsdfdsfega");
        PracticeModel practiceModel5 = new PracticeModel(5, "books", 3.0, "kldfnsjlgnlsgnfsg");

        data.add(practiceModel1);
        data.add(practiceModel2);
        data.add(practiceModel3);
        data.add(practiceModel4);
        data.add(practiceModel5);

    }

    @GetMapping("/practices")
    public List<PracticeModel> getAll(){
        return data;
    }

    @PostMapping("/practices")
    public PracticeModel createPractice(@RequestBody PracticeModel newPractice){
        // we got a request body, which we deserialized the JSON to PracticeModel type
        // this is done by @RequestBody
        data.add(newPractice);
        return newPractice;
    }

}
