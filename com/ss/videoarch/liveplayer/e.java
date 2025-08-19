package com.ss.videoarch.liveplayer;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.liveplayer.log.MyLog;

/* loaded from: classes3.dex */
public final class e {
    public static final String LIZ = e.class.getSimpleName();
    public static a LIZIZ;

    public interface a {
        boolean LIZ(String str);
    }

    public static boolean LIZ(String str) {
        a aVar = LIZIZ;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String str2 = LIZ;
        if (zIsEmpty) {
            MyLog.d(str2, "Invalid library name.");
            return false;
        }
        if (aVar != null) {
            MyLog.d(str2, "Loading [" + str + "] with external loader " + aVar);
            return aVar.LIZ(str);
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.vid8.liv16.LibraryLoader", "loadPlayerLibrary", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }
}
