package com.ss.android.ugc.aweme.main;

import X.C460850HvU;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class HomepageAppEventMonitorApiImpl implements IHomepageAppEventMonitorApi {
    public static volatile HomepageAppEventMonitorApiImpl LIZ;

    public static HomepageAppEventMonitorApiImpl LIZ() {
        if (LIZ == null) {
            synchronized (HomepageAppEventMonitorApiImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomepageAppEventMonitorApiImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.main.IHomepageAppEventMonitorApi
    public void onAppLogEvent(String str, JSONObject jSONObject) throws JSONException {
        C460850HvU.LIZ.onAppLogEvent(str, jSONObject);
    }
}
