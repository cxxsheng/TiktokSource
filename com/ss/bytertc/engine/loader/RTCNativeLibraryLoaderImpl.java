package com.ss.bytertc.engine.loader;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes8.dex */
public class RTCNativeLibraryLoaderImpl implements RTCNativeLibraryLoader {
    @Override // com.ss.bytertc.engine.loader.RTCNativeLibraryLoader
    public boolean load(String str) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
            return true;
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.loa.RTCNativeLibraryLoaderImpl", "lo", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            return false;
        }
    }
}
