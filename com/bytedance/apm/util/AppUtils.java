package com.bytedance.apm.util;

import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: classes3.dex */
public class AppUtils {
    public static Boolean sDebuglabel;
    public static boolean sIsMainProcess;
    public static String sProcessName;

    public static Application getApplication(Context context) {
        if (context == null) {
            return null;
        }
        if (!(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        return (Application) context;
    }

    public static boolean isMainProcess(Context context) throws IOException {
        String processName = getProcessName(Process.myPid());
        if (processName == null || processName.contains(Constants.COLON_SEPARATOR) || !processName.equals(context.getPackageName())) {
            return false;
        }
        return true;
    }

    public static boolean isDebug(Context context) {
        boolean z;
        Boolean bool = sDebuglabel;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            return false;
        }
        try {
            if ((context.getApplicationInfo().flags & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            sDebuglabel = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.app93", "isde", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static String getProcessName(int i) throws IOException {
        BufferedReader bufferedReader;
        if (!TextUtils.isEmpty(sProcessName)) {
            return sProcessName;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(i);
            sb.append("/cmdline");
            bufferedReader = new BufferedReader(new FileReader(StringBuilderCache.release(sb)));
            try {
                String line = bufferedReader.readLine();
                if (!TextUtils.isEmpty(line)) {
                    line = line.trim();
                }
                sProcessName = line;
                try {
                    bufferedReader.close();
                    return line;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.uti.app93", "getProcessName", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return line;
                }
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.apm.uti.app93", "getProcessName", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            return null;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.apm.uti.app93", "getProcessName", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            return null;
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            throw th2;
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.apm.uti.app93", "getProcessName", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            throw th2;
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
    }
}
