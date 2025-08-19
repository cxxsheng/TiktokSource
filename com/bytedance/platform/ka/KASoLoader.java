package com.bytedance.platform.ka;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public class KASoLoader {

    public interface SoLoader {
        boolean loadLibrary(Application application, String str);
    }

    public static class DefaultSoLoader implements SoLoader {
        @Override // com.bytedance.platform.ka.KASoLoader.SoLoader
        public boolean loadLibrary(Application application, String str) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pla.ka.KASoLoader$DefaultSoLoader", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                UnDeadLog.e("load " + str + " error. " + th);
                return false;
            }
        }
    }
}
