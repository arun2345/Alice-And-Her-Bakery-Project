package cakeBaker.cakeBakerProject.frosting;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;


@Component
@ConditionalOnProperty(name = "cakeBaker.type", havingValue = "strawberry")
public class StrawberryFrosting implements Frosting {
    public String getFrostringType(){
        return "get strawberry";
    }
}
