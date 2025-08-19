package com.bytedance.crash.entity;

import X.C1264300itd;
import X.C1265440ivT;
import X.C442860HIb;
import X.C467960IGp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.runtime.assembly.ActivityDataManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class EventBody extends CrashBody {
    public boolean isEvent() {
        return false;
    }

    public JSONObject getDataJson() {
        Object objOpt = getJson().opt("data");
        if (objOpt instanceof JSONArray) {
            return ((JSONArray) objOpt).optJSONObject(0);
        }
        return getJson();
    }

    public EventBody(String str) {
    }

    public CrashBody setActivityTrace(ActivityDataManager activityDataManager) throws JSONException {
        activityDataManager.getClass();
        JSONObject jSONObject = new JSONObject();
        C1265440ivT.LJII(jSONObject);
        if (jSONObject.has("activity_trace")) {
            jSONObject = jSONObject.optJSONObject("activity_trace");
        }
        put("activity_trace", jSONObject);
        addCustomLong("activity_track", C1265440ivT.LIZIZ());
        return this;
    }

    public static EventBody wrapBlock(String str) throws JSONException {
        EventBody eventBody = new EventBody("caton_monitor");
        eventBody.put("event_type", "lag");
        eventBody.put("log_type", "caton_monitor");
        eventBody.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        eventBody.put("crash_time", Long.valueOf(System.currentTimeMillis()));
        eventBody.put("process_name", C442860HIb.LIZJ());
        eventBody.put("crash_thread_name", "main");
        eventBody.put("stack", str);
        return eventBody;
    }

    public static EventBody wrapNativeEnsure(String str, String str2, String str3, String str4, String str5) throws JSONException {
        EventBody eventBodyWrapEnsure = wrapEnsure(new StackTraceElement("Native", "Native", "Native.java", -1), str2, str3, str4, true, "EnsureNotReachHere", str5);
        eventBodyWrapEnsure.put("event_type", "native_exception");
        eventBodyWrapEnsure.put("java_data", str);
        return eventBodyWrapEnsure;
    }

    public static EventBody wrapEnsure(StackTraceElement stackTraceElement, String str, String str2, String str3, boolean z, String str4) throws JSONException {
        EventBody eventBody = new EventBody("core_exception_monitor");
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        int lineNumber = stackTraceElement.getLineNumber();
        eventBody.put("event_type", BgAudioManagerClient.API_CALLBACK_EXCEPTION);
        eventBody.put("log_type", "core_exception_monitor");
        eventBody.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        eventBody.put("crash_time", Long.valueOf(System.currentTimeMillis()));
        eventBody.put("class_ref", className);
        eventBody.put("method", methodName);
        eventBody.put("line_num", Integer.valueOf(lineNumber));
        eventBody.put("stack", str);
        eventBody.put("exception_type", 1);
        eventBody.put("ensure_type", str4);
        eventBody.put("is_core", Integer.valueOf(z ? 1 : 0));
        eventBody.put("message", str2);
        eventBody.put("process_name", C442860HIb.LIZJ());
        eventBody.put("crash_thread_name", str3);
        JSONObject jSONObjectOptJSONObject = eventBody.getJson().optJSONObject("filters");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
            try {
                eventBody.getJson().put("filters", jSONObjectOptJSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.ent1.EventBody", "wrapEnsure", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        C467960IGp.LIZIZ(jSONObjectOptJSONObject);
        return eventBody;
    }

    public static EventBody wrapEnsure(StackTraceElement stackTraceElement, String str, String str2, String str3, boolean z, String str4, String str5) {
        EventBody eventBody = new EventBody(str5);
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        int lineNumber = stackTraceElement.getLineNumber();
        eventBody.put("event_type", BgAudioManagerClient.API_CALLBACK_EXCEPTION);
        eventBody.put("log_type", str5);
        eventBody.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        eventBody.put("crash_time", Long.valueOf(System.currentTimeMillis()));
        eventBody.put("class_ref", className);
        eventBody.put("method", methodName);
        eventBody.put("line_num", Integer.valueOf(lineNumber));
        eventBody.put("stack", str);
        eventBody.put("crash_md5", C1264300itd.LIZ(str));
        eventBody.put("exception_type", 1);
        eventBody.put("ensure_type", str4);
        eventBody.put("is_core", Integer.valueOf(z ? 1 : 0));
        eventBody.put("message", str2);
        eventBody.put("process_name", C442860HIb.LIZJ());
        eventBody.put("crash_thread_name", str3);
        JSONObject jSONObjectOptJSONObject = eventBody.getJson().optJSONObject("filters");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
            try {
                eventBody.getJson().put("filters", jSONObjectOptJSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.ent1.EventBody", "wrapEnsure", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        C467960IGp.LIZIZ(jSONObjectOptJSONObject);
        return eventBody;
    }
}
