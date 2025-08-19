package com.ss.ugc.android.smartscan;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.librarian.Librarian;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes32.dex */
public final class SmartScanLibraryLoader {
    public static final SmartScanLibraryLoader INSTANCE = new SmartScanLibraryLoader();
    public static volatile boolean hasLoadedLibrary;

    public final void loadLibrary() {
        if (hasLoadedLibrary) {
            return;
        }
        synchronized (this) {
            if (!hasLoadedLibrary) {
                try {
                    Librarian.LIZLLL("DavinciResourceJni");
                    Librarian.LIZLLL("SmartScanJni");
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.a.sma34.SmartScanLibraryLoader", "lolib", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("DavinciResourceJni");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("SmartScanJni");
                }
                hasLoadedLibrary = true;
            }
        }
    }
}
