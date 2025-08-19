package com.bytedance.timon.foundation.interfaces;

import org.json.JSONObject;

/* loaded from: classes21.dex */
public interface IEventMonitor {
    void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2);

    void monitorStatusAndEvent(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);
}
