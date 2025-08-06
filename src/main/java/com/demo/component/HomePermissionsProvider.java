package com.demo.component;

import java.util.List;

public class HomePermissionsProvider {
    private final List<String> defaultPermissions;

    public HomePermissionsProvider(List<String> defaultPermissions) {
        this.defaultPermissions = defaultPermissions;
    }

    public List<String> getDefaultHomePermissions() {
        return defaultPermissions;
    }
}