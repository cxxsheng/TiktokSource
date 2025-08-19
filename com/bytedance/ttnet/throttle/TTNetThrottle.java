package com.bytedance.ttnet.throttle;

import X.C1A5E;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.HttpClient;
import com.bytedance.ttnet.TTNetInit;

/* loaded from: classes35.dex */
public class TTNetThrottle {
    public static C1A5E getCronetHttpClient() {
        if (HttpClient.isCronetClientEnable()) {
            return C1A5E.LIZIZ(TTNetInit.getTTNetDepend().getContext());
        }
        throw new UnsupportedOperationException("Cronet is not enabled");
    }

    public static void stop(String[] strArr, int i) {
        if (strArr == null || (i != 1 && i != 2 && i != 4 && i != 8)) {
            Logger.debug();
            return;
        }
        try {
            getCronetHttpClient().getClass();
            C1A5E.LIZ();
            C1A5E.LIZJ.stopThrottle(strArr, i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.throttle.TTNetThrottle", "sto", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void start(String[] strArr, int i, long j) {
        if (strArr != null && ((i == 1 || i == 2 || i == 4 || i == 8) && j >= 0)) {
            try {
                getCronetHttpClient().getClass();
                C1A5E.LIZ();
                C1A5E.LIZJ.startThrottle(strArr, i, j);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ttn.throttle.TTNetThrottle", "st", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return;
            }
        }
        Logger.debug();
    }
}
