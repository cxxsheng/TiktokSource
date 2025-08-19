package com.bytedance.minigame.merge.appbase.service.protocol.engine;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public interface MonitorListener {
    void event(String str, Map<String, ? extends Object> map);

    void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    void monitorLog(String str, JSONObject jSONObject);
}
