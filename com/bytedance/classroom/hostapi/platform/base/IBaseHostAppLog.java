package com.bytedance.classroom.hostapi.platform.base;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public interface IBaseHostAppLog {
    void onEventV3(String str, Map<String, String> map);

    void onEventV3(String str, JSONObject jSONObject);
}
