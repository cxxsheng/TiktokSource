package com.ss.android.ugc.aweme.local_test.services.mobvisual;

import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class MobVisualServiceDefault implements IMobVisualService {
    @Override // com.ss.android.ugc.aweme.local_test.services.mobvisual.IMobVisualService
    public void addStackTraceParam(JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.mobvisual.IMobVisualService
    public JSONObject copyExtJsonAndRemoveStackTrace(JSONObject jSONObject) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.mobvisual.IMobVisualService
    public String getCurrentStackTrace() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.mobvisual.IMobVisualService
    public void handleV1Log(String str, String str2, Long l, Long l2, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.mobvisual.IMobVisualService
    public void handleV3Log(String str, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.mobvisual.IMobVisualService
    public void initMobVisualPanelService() {
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.mobvisual.IMobVisualService
    public boolean isEnabled() {
        return false;
    }
}
