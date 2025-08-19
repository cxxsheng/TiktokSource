package com.bytedance.apm.logging;

import X.C0HSH;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class Logger {
    public static C0HSH debugLog;
    public static C0HSH sApmLogImp;

    public static C0HSH getImpl() {
        return sApmLogImp;
    }

    static {
        C0HSH c0hsh = new C0HSH() { // from class: X.0HSG
        };
        debugLog = c0hsh;
        sApmLogImp = c0hsh;
    }

    public static void seApmLogImp(C0HSH c0hsh) {
        sApmLogImp = c0hsh;
    }

    public static String wrap(String... strArr) {
        StringBuilder sb = new StringBuilder(400);
        for (String str : strArr) {
            sb.append(str);
        }
        return sb.toString();
    }

    public static void d(String str, String... strArr) {
        C0HSH c0hsh = sApmLogImp;
        if (c0hsh != null) {
            c0hsh.getClass();
        }
    }

    public static void e(String str, String... strArr) {
        C0HSH c0hsh = sApmLogImp;
        if (c0hsh != null) {
            c0hsh.getClass();
        }
    }

    public static void i(String str, String... strArr) {
        C0HSH c0hsh = sApmLogImp;
        if (c0hsh != null) {
            c0hsh.getClass();
        }
    }

    public static void v(String str, String... strArr) {
        C0HSH c0hsh = sApmLogImp;
        if (c0hsh != null) {
            c0hsh.getClass();
        }
    }

    public static void w(String str, String... strArr) {
        C0HSH c0hsh = sApmLogImp;
        if (c0hsh != null) {
            c0hsh.getClass();
        }
    }

    public static void iJson(String str, Object... objArr) {
        if (sApmLogImp != null) {
            JSONObject jSONObject = new JSONObject();
            int length = objArr.length;
            if (length % 2 == 0) {
                for (int i = 0; i < length; i += 2) {
                    try {
                        jSONObject.put(String.valueOf(objArr[i]), String.valueOf(objArr[i + 1]));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.apm.logging.Logger", "iJson", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                C0HSH c0hsh = sApmLogImp;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                c0hsh.getClass();
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    public static void printErrStackTrace(String str, Throwable th, String... strArr) {
        C0HSH c0hsh = sApmLogImp;
        if (c0hsh != null) {
            c0hsh.getClass();
            String strWrap = wrap(strArr);
            if (strWrap == null) {
                strWrap = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strWrap);
            sb.append("  ");
            sb.append(Log.getStackTraceString(th));
            StringBuilderCache.release(sb);
        }
    }
}
