package com.ss.edgeai;

import com.ss.edgeai.remote.Response;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public interface EdgeAiRegistry {
    int getAid();

    String getAppName();

    String getAppVersion();

    String getBaseUrl();

    Response.Config getConfig();

    String getDeviceId();

    String getUserId();

    void onEvent(String str, JSONObject jSONObject);
}
