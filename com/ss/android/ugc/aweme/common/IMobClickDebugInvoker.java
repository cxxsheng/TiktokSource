package com.ss.android.ugc.aweme.common;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public interface IMobClickDebugInvoker {
    void invokeDebugOnEvent(String str, Map<String, String> map);

    void invokeDebugOnEvent(String str, JSONObject jSONObject);
}
