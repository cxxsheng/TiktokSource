package com.ss.android.ugc.aweme.lancet;

import X.C432701fW;
import java.util.Set;
import me.ele.lancet.base.Origin;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class CommonEventDelivererLancet {
    public static C432701fW theConfig;

    public static synchronized void updateConfig(C432701fW c432701fW) {
        theConfig = c432701fW;
        Origin.callVoid();
    }

    public static int isSampleService(String str) {
        C432701fW c432701fW = theConfig;
        if (!CommonEventOpt.isEnable()) {
            return 1;
        }
        if (c432701fW == null) {
            return -1;
        }
        Set<String> set = c432701fW.LIZ;
        if (set != null && set.contains(str)) {
            return 1;
        }
        return 0;
    }

    public static void monitorExceptionLog(String str, JSONObject jSONObject) {
        if (isSampleLogType(str, jSONObject) != 0) {
            Origin.callVoid();
        }
    }

    public static void report(String str, String... strArr) {
        if (isSampleLogType("morpheus_log", null) != 0) {
            Origin.callVoid();
        }
    }

    public static int isSampleLogType(String str, JSONObject jSONObject) {
        C432701fW c432701fW = theConfig;
        if (!CommonEventOpt.isEnable()) {
            return 1;
        }
        if (c432701fW == null) {
            return -1;
        }
        if (c432701fW.LIZ(str, jSONObject)) {
            return 1;
        }
        return 0;
    }

    public static void monitorCommonLog(String str, JSONObject jSONObject, boolean z) {
        if (isSampleLogType(str, jSONObject) != 0) {
            Origin.callVoid();
        }
    }

    public static void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (isSampleService(str) != 0) {
            Origin.callVoid();
        }
    }

    public static void monitorStatusRate(String str, int i, JSONObject jSONObject) {
        if (isSampleService(str) != 0) {
            Origin.callVoid();
        }
    }

    public static void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (isSampleService(str) != 0) {
            Origin.callVoid();
        }
    }

    public static void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        if (isSampleService(str) != 0) {
            Origin.callVoid();
        }
    }

    public static void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2, long j) {
        if (isSampleService(str) != 0) {
            Origin.callVoid();
        }
    }

    public static void monitorStatusAndEvent(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (isSampleService(str) != 0) {
            Origin.callVoid();
        }
    }
}
