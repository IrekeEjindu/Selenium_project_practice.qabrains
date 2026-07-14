package Runner;

import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.ConfigurationParameter;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.FILTER_TAGS_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("Feature") // Assuming features are in src/test/resources/Feature
@ConfigurationParameter(
        key = GLUE_PROPERTY_NAME,
        value = "Hooks, Step_definition" // Fixed glue to match the actual packages
)
@ConfigurationParameter(
        key = PLUGIN_PROPERTY_NAME,
        value = "pretty," +
                "json:target/cucumber.json," +
                "html:target/cucumber-html-report"
        // Remove ExtentCucumberAdapter if you don't use it:
        // + "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter"
)
@ConfigurationParameter(
        key = FILTER_TAGS_PROPERTY_NAME,
        value = "not @skip"
)
public class TestRunner {}