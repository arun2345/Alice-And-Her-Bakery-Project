package cakeBaker.cakeBakerProject.syrup;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "cakeBaker.type", havingValue = "chocolate")
public class ChocolateSyrup implements Syrup{
     public String getSyrupType(){
        return "get Chocolate";
    }
}
