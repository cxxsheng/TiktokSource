package com.lynx.tasm.navigator;

import java.util.Map;

/* loaded from: classes25.dex */
public class LynxRoute {
    public Map<String, Object> param;
    public String routeName;
    public String templateUrl;

    public Map<String, Object> getParam() {
        return this.param;
    }

    public String getRouteName() {
        return this.routeName;
    }

    public String getTemplateUrl() {
        return this.templateUrl;
    }

    public LynxRoute(String str, Map<String, Object> map) {
        this.templateUrl = str;
        this.param = map;
        this.routeName = str;
    }

    public LynxRoute(String str, String str2, Map<String, Object> map) {
        this.templateUrl = str;
        this.routeName = str2;
        this.param = map;
    }
}
