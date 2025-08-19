package com.bytedance.sysoptimizer.tools;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.SysOptimizer;

/* loaded from: classes3.dex */
public class PGODumpFileUtil {
    public static native int dump_pgo_profile(String str, String str2);

    public static synchronized int dumpPGOProfile(Context context, String str, String str2) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            try {
                try {
                    return dump_pgo_profile(str, str2);
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.t.PGODumpFileUtil", "dumpPGOProfile", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                }
            } catch (NoSuchMethodError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.t.PGODumpFileUtil", "dumpPGOProfile", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            }
        }
        return -1;
    }
}
