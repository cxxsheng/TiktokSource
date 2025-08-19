package com.ss.android.ecom.pigeon.depend.log;

import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface ILogDepend extends IPigeonLogger {
    void onMonitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    void onMonitorTeaEvent(String str, JSONObject jSONObject);
}
