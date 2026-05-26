package cakeBaker.cakeBakerProject.syrup;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "cakeBaker.type", havingValue = "strawberry")
public class StrawberrySyrup implements Syrup{
    public String getSyrupType(){
        return "get strawberry";
    }
}
