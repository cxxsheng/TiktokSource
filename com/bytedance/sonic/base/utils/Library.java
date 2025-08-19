package com.bytedance.sonic.base.utils;

import X.C1792090wcu;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes30.dex */
public class Library {
    public static Loader LIZ = new Loader() { // from class: X.0wdN
        @Override // com.bytedance.sonic.base.utils.Loader
        public final void load(String... strArr) {
            for (String str : strArr) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
            }
        }
    };

    public static void setLoader(Loader loader) {
        LIZ = loader;
    }

    public static void load(String... strArr) {
        try {
            LIZ.load(strArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.son4.ba.ut.Library", "lo", "java/lang/Exception", ProfileManager.VERSION);
            C1792090wcu.LIZ("LibraryLoader", e.toString());
        }
    }
}
