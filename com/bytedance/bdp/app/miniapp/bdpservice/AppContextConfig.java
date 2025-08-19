package com.bytedance.bdp.app.miniapp.bdpservice;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AppContextConfig {
    public int hostStackCachedAppCount;

    public static AppContextConfig fromJSON(JSONObject jSONObject) {
        AppContextConfig appContextConfig = new AppContextConfig();
        if (jSONObject != null) {
            appContextConfig.hostStackCachedAppCount = jSONObject.optInt("hostStackCachedAppCount");
        }
        return appContextConfig;
    }
}
