package com.demo.config;

import com.demo.component.HomePermissionsProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;

import java.util.Arrays;

@Configuration
public class HomePermissionsConfig {

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public HomePermissionsProvider homePermissionsProvider() {
        return new HomePermissionsProvider(Arrays.asList(
            "VIEW_HOME",
            "EDIT_HOME",
            "INVITE_USERS",
            "REMOVE_USERS",
            "MANAGE_DEVICES"
        ));
    }
}