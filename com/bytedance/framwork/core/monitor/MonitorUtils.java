package com.bytedance.framwork.core.monitor;

import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.internal.ApmDelegate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class MonitorUtils {
    public static void monitorDebugReal(String str) {
    }

    public static void monitorDebugReal(String str, String str2) {
    }

    public static void monitorDirectOnCount(String str, String str2, float f) {
    }

    public static void monitorOnCount(String str, String str2) {
    }

    public static void monitorOnCount(String str, String str2, float f) {
    }

    public static void monitorOnStore(String str, String str2, float f) {
    }

    public static void monitorOnTimer(String str, String str2, float f) {
    }

    public static void setIsBackGround(boolean z) {
    }

    public static void setDebugMode() {
        ApmContext.setDebugMode(true);
    }

    public static boolean getLogTypeSwitch(String str) {
        return ApmDelegate.getInstance().getLogTypeSwitch(str);
    }

    public static boolean getMetricsTypeSwitch(String str) {
        return ApmDelegate.getInstance().getMetricsTypeSwitch(str);
    }

    public static boolean getServiceNameSwitch(String str) {
        return ApmDelegate.getInstance().getServiceNameSwitch(str);
    }

    public static void monitorCommonLog(String str, JSONObject jSONObject) {
        ApmAgent.monitorCommonLog(str, jSONObject);
    }

    public static void monitorStartTime(String str, float f) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str, f);
            monitorPerformance("start", str, jSONObject, null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.framwork.co.mon.mon12", "monitorStartTime", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void monitorCommonLog(String str, JSONObject jSONObject, boolean z) throws JSONException {
        ApmAgent.monitorCommonLog(str, jSONObject, z);
    }

    public static void monitorDirectOnTimer(String str, String str2, float f) {
        ApmAgent.monitorDirectOnTimer(str, str2, f);
    }

    public static void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        ApmAgent.monitorDuration(str, jSONObject, jSONObject2);
    }

    public static void monitorStatusRate(String str, int i, JSONObject jSONObject) {
        ApmAgent.monitorStatusRate(str, i, jSONObject);
    }

    public static void monitorUIAction(String str, String str2, JSONObject jSONObject) {
        ApmAgent.monitorUIAction(str, str2, jSONObject);
    }

    public static void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        ApmAgent.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
    }

    public static void monitorPerformance(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        ApmAgent.monitorPerformance(str, jSONObject, jSONObject2, jSONObject3);
    }

    public static void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        ApmAgent.monitorStatusAndDuration(str, i, jSONObject, jSONObject2);
    }

    public static void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2, long j) throws JSONException {
        ApmAgent.monitorDuration(str, jSONObject, jSONObject2, j);
    }

    public static void monitorPerformance(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        ApmAgent.monitorPerformance(str, str2, jSONObject, jSONObject2, jSONObject3);
    }

    public static void monitorApiError(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject) {
        ApmAgent.monitorApiError(j, j2, str, str2, str3, i, jSONObject);
    }

    public static void monitorSLA(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject) {
        ApmAgent.monitorSLA(j, j2, str, str2, str3, i, jSONObject);
    }
}
