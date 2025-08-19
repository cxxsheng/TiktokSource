package com.ss.bytedance.ies.videoclip.logapi;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public interface IMonitor {
    void onLogMonitor(String str, JSONObject jSONObject);

    StreamMonitorConfig streamMonitorConfig();
}
