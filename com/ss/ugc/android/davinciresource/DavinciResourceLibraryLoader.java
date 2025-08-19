package com.ss.ugc.android.davinciresource;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.librarian.Librarian;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes32.dex */
public final class DavinciResourceLibraryLoader {
    public static final DavinciResourceLibraryLoader INSTANCE = new DavinciResourceLibraryLoader();
    public static volatile boolean hasLoadedLibrary;

    public final void loadLibrary() {
        if (hasLoadedLibrary) {
            return;
        }
        synchronized (this) {
            if (!hasLoadedLibrary) {
                try {
                    Librarian.LIZLLL("DavinciResourceJni");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.u.a.davinciresource.DavinciResourceLibraryLoader", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("DavinciResourceJni");
                }
                hasLoadedLibrary = true;
            }
        }
    }
}
