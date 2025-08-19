package com.bytedance.framwork.core.sdklib.util;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ProcessNameLancet;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes.dex */
public class ProcessUtils {
    public static String sCurProcessName;

    public static String getCurProcessName(Context context) {
        return com_bytedance_framwork_core_sdklib_util_ProcessUtils_com_ss_android_ugc_aweme_lancet_ProcessNameLancet_getCurProcessName_sdklib(context);
    }

    public static String getCurProcessNameFromProc() throws IOException {
        BufferedReader bufferedReader;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(Process.myPid());
            sb.append("/cmdline");
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb)), "iso-8859-1"));
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    int i = bufferedReader.read();
                    if (i > 0) {
                        sb2.append((char) i);
                    } else {
                        String string = sb2.toString();
                        try {
                            bufferedReader.close();
                            return string;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.uti.pro28", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
                            return string;
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.uti.pro28", "gcur1prnafpro16", "java/lang/Throwable", ProfileManager.VERSION);
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                        return null;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.framwork.co.sdklib.uti.pro28", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    public static String com_bytedance_framwork_core_sdklib_util_ProcessUtils__getCurProcessName$___twin___(Context context) throws IOException {
        String str = sCurProcessName;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String curProcessNameFromProc = getCurProcessNameFromProc();
        sCurProcessName = curProcessNameFromProc;
        return curProcessNameFromProc;
    }

    public static String com_bytedance_framwork_core_sdklib_util_ProcessUtils_com_ss_android_ugc_aweme_lancet_ProcessNameLancet_getCurProcessName_sdklib(Context context) {
        String curProcessNameWithCache = ProcessNameLancet.getCurProcessNameWithCache();
        if (TextUtils.isEmpty(curProcessNameWithCache)) {
            return com_bytedance_framwork_core_sdklib_util_ProcessUtils__getCurProcessName$___twin___(context);
        }
        return curProcessNameWithCache;
    }
}
