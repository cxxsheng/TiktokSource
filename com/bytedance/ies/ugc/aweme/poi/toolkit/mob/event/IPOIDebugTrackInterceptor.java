package com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public interface IPOIDebugTrackInterceptor {
    void invokeDebugOnEvent(String str, Map<String, String> map, boolean z);

    void invokeDebugOnEvent(String str, JSONObject jSONObject, boolean z);
}
