package com.bytedance.platform.ka;

import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes3.dex */
public class ProcessUtils {
    public static String getCurProcessName() {
        return getCurProcessNameFromProc();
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
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("get processName = ");
                        sb3.append(sb2.toString());
                        UnDeadLog.d("Process", StringBuilderCache.release(sb3));
                        String string = sb2.toString();
                        try {
                            bufferedReader.close();
                            return string;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.pla.ka.pro28", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
                            return string;
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.pla.ka.pro28", "gcur1prnafpro16", "java/lang/Throwable", ProfileManager.VERSION);
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                        return "";
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.pla.ka.pro28", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
                        return "";
                    }
                }
                return "";
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }
}
