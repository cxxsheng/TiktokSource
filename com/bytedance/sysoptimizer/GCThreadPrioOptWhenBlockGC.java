package com.bytedance.sysoptimizer;

import X.C1278600jGh;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: classes21.dex */
public class GCThreadPrioOptWhenBlockGC {
    public static native void nStart(int i, int i2);

    public static int getGCThreadTid() throws NumberFormatException {
        File[] fileArrListFiles;
        File file = new File("/proc/self/task");
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                int i = Integer.parseInt(file2.getName());
                if ("HeapTaskDaemon".equals(getThreadName(i))) {
                    return i;
                }
            }
        }
        return 0;
    }

    public static String getThreadName(int i) throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/proc/self/task/");
        sb.append(i);
        sb.append("/comm");
        File file = new File(StringBuilderCache.release(sb));
        if (file.exists()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    return line;
                } finally {
                    th = th;
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.GCThreadPrioOptWhenBlockGC", "getThreadName", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "Unknown";
            }
        } else {
            return "Unknown";
        }
    }

    public static void startOpt(Context context, int i) throws NumberFormatException {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            int gCThreadTid = getGCThreadTid();
            if (gCThreadTid != 0) {
                nStart(gCThreadTid, i);
            }
        }
    }
}
