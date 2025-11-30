package com.core.StepDefinitions.NEWGEN.baseServiceAPI.NewGenLoginPage;

import helper.UIOperator;
import helper.WebDriverWrapper;
import io.cucumber.java.en.Given;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class LoginPageStepDef {

    UIOperator uio = new UIOperator();
    WebDriverWrapper warapper = new WebDriverWrapper();
    List<String> errors = new ArrayList<>();

    public static Properties prop;
    public FileInputStream in = null;

    public Properties loadNewGenLoginProperties() throws IOException {

        in = new FileInputStream(System.getProperty("user.dir") + File.separator + "src" +
                File.separator + "test" + File.separator + "resources" +
                File.separator + "objectRepository" + File.separator + "NewGen_LoginPage_ObjectRepository.properties");
        prop = new Properties();
        prop.load(in);
        return prop;
    }


    @Given("User goes to (.*)$")
    public void user_goes_to_newgen_login_page(String url) throws IOException {





    }








}
