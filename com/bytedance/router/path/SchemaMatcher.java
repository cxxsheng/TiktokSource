package com.bytedance.router.path;

import com.bytedance.router.RouteManager;
import com.bytedance.router.RoutesConfig;
import java.util.Arrays;

/* loaded from: classes41.dex */
public class SchemaMatcher implements IMatcher {
    public final String matchSchema;

    public SchemaMatcher(String str) {
        this.matchSchema = str;
    }

    @Override // com.bytedance.router.path.IMatcher
    public boolean match(String str) {
        if (str == null) {
            return true;
        }
        RoutesConfig routesConfig = RouteManager.getInstance().getRoutesConfig();
        if (str.equals(routesConfig.getScheme()) || Arrays.asList(routesConfig.getOtherSchemes()).contains(str)) {
            return true;
        }
        return false;
    }
}
