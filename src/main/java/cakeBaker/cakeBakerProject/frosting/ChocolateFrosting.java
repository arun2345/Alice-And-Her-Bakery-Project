package cakeBaker.cakeBakerProject.frosting;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "cakeBaker.type", havingValue = "chocolate")
public class ChocolateFrosting implements Frosting {
    public String getFrostringType(){
        return "get Chocolate";
    }
}
