package com.ss.android.ugc.aweme.miniapp_api.depend;

import android.content.Context;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public interface IMonitorDepend {
    void mobClick(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject);

    void monitorCommonLog(String str, JSONObject jSONObject);

    void monitorStatusRate(String str, int i, JSONObject jSONObject);

    void onActivityCreate(String str);

    void onEventV1(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject);

    void onEventV3(String str, Map map);

    void onEventV3(String str, JSONObject jSONObject);

    void onPause(Context context, String str, int i);

    void onResume(Context context, String str, int i);

    void track(String str, List<String> list, long j, String str2, JSONObject jSONObject);
}
