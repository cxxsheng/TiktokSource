package com.bytedance.android.monitorV2.logger;

import X.C1GZ4;
import X.C684702f4;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes48.dex */
public class MonitorLog {
    public static boolean isLogEnable;
    public static boolean isLogVerbose = AnnieX.LJII();
    public static final boolean INNER_LOG_ABLE = Log.isLoggable("HBMonitorSDK_V2", 3);
    public static ILogger sLoggerImpl = new C684702f4();

    public static void setLogger(ILogger iLogger) {
    }

    public static boolean isLogEnable() {
        return isLogEnable;
    }

    public static boolean isLogVerbose() {
        if (!isLogVerbose && !INNER_LOG_ABLE) {
            return false;
        }
        return true;
    }

    public static void setLogEnable(boolean z) {
        isLogEnable = z;
    }

    public static void setLogVerbose(boolean z) {
        isLogVerbose = z;
    }

    public static String getSafeWebViewString(WebView webView) {
        if (webView == null) {
            return "null";
        }
        return webView.getClass().toString();
    }

    public static void setLogInBackground(boolean z) {
        if (z) {
            sLoggerImpl = new C1GZ4(new C684702f4());
        } else {
            sLoggerImpl = new C684702f4();
        }
    }

    public static String getLogTag(String str) {
        if (TextUtils.isEmpty(str)) {
            return "HBMonitorSDK_V2";
        }
        if (!str.startsWith("HBMonitorSDK_V2")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HBMonitorSDK_V2_");
            sb.append(str);
            str = StringBuilderCache.release(sb);
        }
        int iMyPid = Process.myPid();
        int iMyTid = Process.myTid();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("(");
        sb2.append(iMyPid);
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb2.append(iMyTid);
        sb2.append(")");
        return StringBuilderCache.release(sb2);
    }

    public static void i(String str, String str2) {
        sLoggerImpl.i(getLogTag(str), str2);
    }

    public static void w(String str, String str2) {
        sLoggerImpl.w(getLogTag(str), str2);
    }

    public static void d(String str, String str2) {
        if (!isLogVerbose()) {
            return;
        }
        sLoggerImpl.d(getLogTag(str), str2);
    }

    public static void e(String str, String str2) {
        sLoggerImpl.e(getLogTag(str), str2);
    }

    public static void v(String str, String str2) {
        if (!isLogVerbose()) {
            return;
        }
        sLoggerImpl.v(getLogTag(str), str2);
    }

    public static void e(String str, String str2, Throwable th) {
        sLoggerImpl.e(getLogTag(str), str2, th);
    }
}
