package com.tt.frontendapiinterface;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ApiCallResultHelper {
    public static String generateIllegalParamExtraInfo(String str) {
        return String.format("param:%s illegal", str);
    }

    public static String generateUnknownErrorExtraInfo(String str) {
        return String.format("unknown error on method %s stack:%s", str, getStackInfoFromThrowable(new Throwable(), 1));
    }

    public static String generateThrowableExtraInfo(Throwable th) {
        if (th == null) {
            return "null throwable";
        }
        if (DebugUtil.debug()) {
            BdpLogger.e("ApiCallResultHelper", "generateThrowableExtraInfo", th);
        }
        return String.format("native exception %s stack:%s", th, getStackInfoFromThrowable(th, 0));
    }

    public static JSONObject generateJsonObjectResponseData(HashMap<String, Object> map) throws JSONException {
        if (map != null) {
            JSONObject jSONObject = new JSONObject();
            for (String str : map.keySet()) {
                try {
                    jSONObject.put(str, map.get(str));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.fro1.api18", "gejobres1d", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("ApiCallResultHelper", "generateJsonObjectResponseData", e);
                }
            }
            return jSONObject;
        }
        return null;
    }

    public static String getStackInfoFromThrowable(Throwable th, int i) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        StringBuilder sb = new StringBuilder();
        int length = i + 5;
        if (length > stackTrace.length) {
            length = stackTrace.length;
        }
        if (i < length) {
            sb.append(stackTrace[i]);
            while (true) {
                i++;
                if (i >= length) {
                    break;
                }
                sb.append(" ");
                sb.append(stackTrace[i]);
            }
        }
        return sb.toString();
    }
}
