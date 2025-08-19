package com.ss.videoarch.live;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public class LiveIOLibraryLoader {
    public static Loader LIZ;

    public interface Loader {
        int loadLibrary(String str);
    }

    public static int LIZ(String str) {
        Loader loader = LIZ;
        if (!TextUtils.isEmpty(str)) {
            try {
                if (loader != null) {
                    return loader.loadLibrary(str);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                return 0;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.vid8.l.LiveIOLibraryLoader", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                return -1;
            }
        }
        throw new Exception("Invalid library name.");
    }
}
