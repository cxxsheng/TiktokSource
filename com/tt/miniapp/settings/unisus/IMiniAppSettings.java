package com.tt.miniapp.settings.unisus;

import com.bytedance.bdp.appbase.chain.Chain;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface IMiniAppSettings {
    void clearMockSettings();

    /* renamed from: getSettings */
    JSONObject mo1068getSettings();

    JSONObject getSettings(String str);

    JSONArray getSettingsArray(String str);

    long getSettingsTime();

    Chain<Boolean> loadSettingInPeriod(long j);

    void setMockSettings(String str, JSONObject jSONObject);

    void updateSettings(boolean z, String str, boolean z2, long j);
}
