package cakeBaker.cakeBakerProject;

import org.springframework.stereotype.Service;

import cakeBaker.cakeBakerProject.frosting.Frosting;
import cakeBaker.cakeBakerProject.syrup.Syrup;

@Service
public class CakeBaker {

    private final Frosting frosting;
    private final Syrup syrup;

    

    public CakeBaker(Frosting frosting, Syrup syrup) {
        this.frosting = frosting;
        this.syrup = syrup;
    }

    public void bakeCake(){
       System.out.println("Cake is baking...");
       System.out.println("Using " + frosting.getFrostringType());
       System.out.println("Using " + syrup.getSyrupType());
    }

    
}
