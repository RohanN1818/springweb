package com.springweb.springweb;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Testing {
   @GetMapping("/look")
        public String greet() {
            return " het whats up look it is working";
        }
        @GetMapping("/rohanstyles")
         public String see(){
           return "the RohanStyles in the localHost lets show up here";
         }
         @GetMapping("/chess")
         public String hey(){
        return "the rohan styles Seeing again in local host ";
         }


}
