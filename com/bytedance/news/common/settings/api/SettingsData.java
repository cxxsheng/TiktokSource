package com.bytedance.news.common.settings.api;

import java.util.UUID;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class SettingsData {
    public JSONObject appSettings;
    public boolean fromServer;
    public String token;
    public JSONObject userSettings;

    public JSONObject getAppSettings() {
        return this.appSettings;
    }

    public String getToken() {
        return this.token;
    }

    public JSONObject getUserSettings() {
        return this.userSettings;
    }

    public boolean isFromServer() {
        return this.fromServer;
    }

    public SettingsData(JSONObject jSONObject, JSONObject jSONObject2) {
        this(jSONObject, jSONObject2, UUID.randomUUID().toString(), true);
    }

    public SettingsData(JSONObject jSONObject, JSONObject jSONObject2, String str, boolean z) {
        this.appSettings = jSONObject;
        this.userSettings = jSONObject2;
        this.token = str;
        this.fromServer = z;
    }
}
