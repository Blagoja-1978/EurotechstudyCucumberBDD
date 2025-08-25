package eu.eurotechstudy.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

public class Eurotech_Runner {

    @RunWith(Cucumber.class)
    @CucumberOptions(
            plugin = {
                    "json:target/cucumber.json",
                    "html:target/html-reports.html",
                    "rerun:target/rerun.txt"
            },
            features = "src/test/resources/features",
            glue = "eu/eurotechstudy/step_definitions",
            dryRun = false,
            tags = "@wip",
            publish = false

    )

    public class Eurotechstudy_Runner {

    }
}

