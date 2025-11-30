package helper;

import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Framework {

    public static Framework framework;
    public WebDriver webDriver;
    private static Properties propArray;
    public UIOperator UI;
    public static boolean isTestPassOrFail = true;
    public String strCurrentWindowHandle;
    public String strCurrentScenarioName;

    private Framework()throws Exception {

        //Load Configuration from config file
        if (!LoadConfig()) {
            throw new Exception("Unable to Load Configuration from Config file");
        }
    }

/**
 * @Method_Name: CreateInstance
 * @Sample Usage: CreateInstance(Scenario Name)
 * @return: boolean, return True if Config is loaded
*/


public static Framework CreateInstance (String strCurrentScenarioName) throws Exception {
    if (Framework.framework == null) {
        Framework.framework = new Framework();
// Load web driver (based on configuration provided

        if (!WebDriverWrapper.LoadWebDriver()) {
            throw new Exception("Unable to Load WebDriver");
        }

        // Create UI Operator
        framework.strCurrentScenarioName = strCurrentScenarioName;
        framework.UI = new UIOperator();

    }
    if (Framework.framework.WebDriver == null) {

        WebDriverWrapper.loadWebDriver();

    }
    return Framework.framework;
}

/**
 * @Method_Name: LoadConfig
 * @Sample Usage: LoadConfig()
 * @return: boolean, return True if Config is loaded or not
 */

public  boolean LoadConfig() {

    propArray = new Properties();
    String strConfigPath = System.getProperty("user.dir") + File.separator+"config"+
            File.separator+"Environment.properties";
    try{
        FileInputStream fis = new FileInputStream(strConfigPath);
        propArray.load(fis);
    }catch (IOException e){
        System.out.println(e.getMessage());
        return false;
    }
   return true;
}

/**
 * GetProperty: To get value of property using property name
 * @param strPropertyName: Property name for which vakue to  invoke
 * @usage: GetProperty("PROPERTY_NAME")
 * @return: property value
 */

public String GetProperty(String strPropertyName) {
    return propArray.getProperty(strPropertyName);
}

/**
 * SetProperty: To get value of property using property name
 * @param strPropertyName: Property name for which vakue to  invoke
 * @usage: SetProperty("PROPERTY_NAME")
 * @return: Object
 * @return: property value
 */


public Object SetProperty(String strPropertyName, String strPropertyValue) {
    return propArray.setProperty(strPropertyName, strPropertyValue);
}

}

