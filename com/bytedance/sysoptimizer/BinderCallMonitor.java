package com.bytedance.sysoptimizer;

import X.C1278600jGh;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: classes21.dex */
public class BinderCallMonitor {
    public static char[] sComm;

    public static native void nStart(int i, boolean z);

    public static String getThreadName(int i) throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/proc/self/task/");
        sb.append(i);
        sb.append("/comm");
        File file = new File(StringBuilderCache.release(sb));
        if (file.exists()) {
            try {
                FileReader fileReader = new FileReader(file);
                try {
                    int i2 = fileReader.read(sComm);
                    if (i2 > 0 && i2 <= 16) {
                        String str = new String(sComm, 0, i2 - 1);
                        fileReader.close();
                        return str;
                    }
                    fileReader.close();
                    return "Unknown";
                } finally {
                    th = th;
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.BinderCallMonitor", "getThreadName", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "Unknown";
            }
        } else {
            return "Unknown";
        }
    }

    public static void start(Context context, String str, boolean z) throws NumberFormatException {
        File[] fileArrListFiles;
        if (str != null && SysOptimizer.loadOptimizerLibrary(context)) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            ByteHook.init();
            sComm = new char[16];
            File file = new File("/proc/self/task");
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                int i = 0;
                for (File file2 : fileArrListFiles) {
                    int i2 = Integer.parseInt(file2.getName());
                    if (str.equals(getThreadName(i2))) {
                        i = i2;
                    }
                }
                if (i > 0) {
                    nStart(i, z);
                }
            }
        }
    }
}
