package com.bytedance.apm.agent.instrumentation;

import X.C439480H5b;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AppInstrumentation {
    public static long attachBaseContextEndTime;
    public static long attachBaseContextStartTime;
    public static long constructorEndTime;
    public static long constructorStartTime;
    public static boolean isValid;
    public static long launcherActivityCreateEndTime;
    public static long launcherActivityCreateStartTime;
    public static String launcherActivityName;
    public static long launcherActivityOnWindowFocusChangedTime;
    public static long launcherActivityResumeEndTime;
    public static long launcherActivityResumeStartTime;
    public static long onCreateEndTime;
    public static long onCreateStartTime;

    public static void launcherActivityOnWindowFocusChangedEnd() {
    }

    public static void attachBaseContextEnd() {
        if (attachBaseContextEndTime == 0) {
            attachBaseContextEndTime = System.currentTimeMillis();
        }
    }

    public static void attachBaseContextStart() {
        if (attachBaseContextStartTime == 0) {
            attachBaseContextStartTime = System.currentTimeMillis();
        }
    }

    public static void initEnd() {
        if (constructorEndTime == 0) {
            constructorEndTime = System.currentTimeMillis();
        }
    }

    public static void initStart() {
        if (constructorStartTime == 0) {
            constructorStartTime = System.currentTimeMillis();
        }
    }

    public static void onCreateEnd() {
        if (onCreateEndTime == 0) {
            onCreateEndTime = System.currentTimeMillis();
        }
    }

    public static void onCreateStart() {
        if (onCreateStartTime == 0) {
            onCreateStartTime = System.currentTimeMillis();
        }
    }

    public static void launcherActivityOnCreateEnd() {
        if (launcherActivityCreateEndTime == 0 && isValid) {
            launcherActivityCreateEndTime = System.currentTimeMillis();
        }
    }

    public static void launcherActivityOnResumeEnd() {
        if (launcherActivityResumeEndTime == 0 && isValid) {
            launcherActivityResumeEndTime = System.currentTimeMillis();
        }
    }

    public static void launcherActivityOnCreateStart(String str) {
        if (launcherActivityCreateStartTime == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            launcherActivityCreateStartTime = jCurrentTimeMillis;
            if (jCurrentTimeMillis - onCreateEndTime < 800) {
                isValid = true;
                launcherActivityName = str;
            }
        }
    }

    public static void launcherActivityOnResumeStart(String str) {
        if (launcherActivityResumeStartTime == 0 && isValid) {
            launcherActivityResumeStartTime = System.currentTimeMillis();
        }
    }

    public static void launcherActivityOnWindowFocusChangedStart(String str) throws JSONException {
        if (launcherActivityOnWindowFocusChangedTime == 0 && onCreateStartTime > 0 && isValid) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            launcherActivityOnWindowFocusChangedTime = jCurrentTimeMillis;
            long j = jCurrentTimeMillis - constructorStartTime;
            if (j > 0 && j < 15000) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("application_constructor", constructorEndTime - constructorStartTime);
                    jSONObject.put("application_attachBaseContext", attachBaseContextEndTime - attachBaseContextStartTime);
                    jSONObject.put("application_onCreate", onCreateEndTime - onCreateStartTime);
                    jSONObject.put("launcher_activity_onCreate", launcherActivityCreateEndTime - launcherActivityCreateStartTime);
                    jSONObject.put("launcher_activity_onResume", launcherActivityResumeEndTime - launcherActivityResumeStartTime);
                    jSONObject.put("app_to_first_activity_windowfocus", j);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("app_to_first_activity_windowfocus#");
                    sb.append(launcherActivityName);
                    jSONObject.put(StringBuilderCache.release(sb), j);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("launcher_activity_onCreate#");
                    sb2.append(launcherActivityName);
                    jSONObject.put(StringBuilderCache.release(sb2), launcherActivityCreateEndTime - launcherActivityCreateStartTime);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("launcher_activity_onResume#");
                    sb3.append(launcherActivityName);
                    jSONObject.put(StringBuilderCache.release(sb3), launcherActivityResumeEndTime - launcherActivityResumeStartTime);
                    C439480H5b.LIZIZ(constructorStartTime, launcherActivityResumeEndTime, jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.AppInstrumentation", "launcherActivityOnWindowFocusChangedStart", "java/lang/Exception", ProfileManager.VERSION);
                }
                onCreateStartTime = 0L;
                isValid = false;
            }
        }
    }
}
