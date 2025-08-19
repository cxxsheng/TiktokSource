package com.bytedance.sweep.tools;

import com.GlobalProxyLancet;

/* loaded from: classes21.dex */
public class DumpThreadsUtil {
    public static native void procDumpThreads(String str);

    public static native void pthreadDump(String str, int i);

    public static native void pthreadDumpInit(int i);

    public static native void pthreadDumpSync(String str);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("sweep_tools");
    }
}
