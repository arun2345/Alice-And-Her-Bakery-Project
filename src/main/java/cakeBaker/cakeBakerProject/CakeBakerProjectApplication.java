package cakeBaker.cakeBakerProject;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CakeBakerProjectApplication implements CommandLineRunner {

	private final CakeBaker cakeBaker;

	public CakeBakerProjectApplication(CakeBaker cakeBaker) {
		this.cakeBaker = cakeBaker;
	}

	public static void main(String[] args) {
		SpringApplication.run(CakeBakerProjectApplication.class, args);
	}

	public void run(String... args){
        cakeBaker.bakeCake();
	}

}
