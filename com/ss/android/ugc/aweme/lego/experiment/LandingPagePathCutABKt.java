package com.ss.android.ugc.aweme.lego.experiment;

import X.C02EM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* loaded from: classes.dex */
public final class LandingPagePathCutABKt {
    public static final JsonElement getPreciseExpValue(String str) {
        JsonObject asJsonObject;
        JsonElement jsonElement = null;
        try {
            JsonObject jsonObjectLIZJ = C02EM.LJ.LIZJ();
            if (jsonObjectLIZJ != null && (asJsonObject = jsonObjectLIZJ.getAsJsonObject(str)) != null) {
                jsonElement = asJsonObject.get("val");
                return jsonElement;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.ex.lan49", "gpre10expva", "java/lang/Exception", ProfileManager.VERSION);
        }
        return jsonElement;
    }
}
