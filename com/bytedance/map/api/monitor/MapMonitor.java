package com.bytedance.map.api.monitor;

import X.C920300Zwn;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class MapMonitor {
    public static void drawLine() {
        MapMonitorUtil.LIZ("draw_line", null, new JSONObject());
    }

    public static void amapExceptionMonitor(Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (th != null) {
            C920300Zwn.LIZLLL(jSONObject, "exception_msg", th.getMessage());
        }
        MapMonitorUtil.LIZ("event_amap_exception", jSONObject, null);
    }

    public static void LIZ(long j, String str, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        C920300Zwn.LIZLLL(jSONObject, "tag", str);
        C920300Zwn.LIZ(jSONObject, z);
        JSONObject jSONObject2 = new JSONObject();
        C920300Zwn.LIZJ(jSONObject2, j);
        MapMonitorUtil.LIZ("bd_map_sdk_plugin_state", jSONObject, jSONObject2);
    }

    public static void drawAnnotation(int i, boolean z, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        C920300Zwn.LIZIZ(jSONObject, i);
        C920300Zwn.LIZ(jSONObject, z);
        JSONObject jSONObject2 = new JSONObject();
        C920300Zwn.LIZJ(jSONObject2, j);
        MapMonitorUtil.LIZ("bd_map_sdk_draw_annotation", jSONObject, jSONObject2);
    }

    public static void loadMap(int i, boolean z, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        C920300Zwn.LIZIZ(jSONObject, i);
        C920300Zwn.LIZ(jSONObject, z);
        JSONObject jSONObject2 = new JSONObject();
        C920300Zwn.LIZJ(jSONObject2, j);
        MapMonitorUtil.LIZ("bd_map_sdk_load", jSONObject, jSONObject2);
    }
}
