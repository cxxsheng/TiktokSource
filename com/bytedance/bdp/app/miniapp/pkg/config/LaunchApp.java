package com.bytedance.bdp.app.miniapp.pkg.config;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LaunchApp {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final String getAppName() {
        return this.LIZ;
    }

    public final String getDownloadUrl() {
        return this.LIZJ;
    }

    public final String getPackageName() {
        return this.LIZIZ;
    }

    public LaunchApp(JSONObject jSONObject) {
        String strOptString;
        String strOptString2;
        String strOptString3 = jSONObject != null ? jSONObject.optString("appName") : null;
        String str = "";
        this.LIZ = strOptString3 == null ? "" : strOptString3;
        this.LIZIZ = (jSONObject == null || (strOptString2 = jSONObject.optString("androidPackageName")) == null) ? "" : strOptString2;
        if (jSONObject != null && (strOptString = jSONObject.optString("androidDownloadAppUrl")) != null) {
            str = strOptString;
        }
        this.LIZJ = str;
    }
}
