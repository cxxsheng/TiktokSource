package com.bytedance.vmsdk.wasm;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class RegisterWebAssembly {
    public static native long loadWasmFactory();

    public static long registerWebAssembly() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("wasm");
            return loadWasmFactory();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.vms.wasm.RegisterWebAssembly", "registerWebAssembly", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }
}
