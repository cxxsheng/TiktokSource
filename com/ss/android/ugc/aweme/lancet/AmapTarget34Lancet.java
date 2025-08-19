package com.ss.android.ugc.aweme.lancet;

import android.os.Build;
import com.GlobalProxyLancet;
import com.amap.api.col.s.cg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import me.ele.lancet.base.Origin;

/* loaded from: classes41.dex */
public class AmapTarget34Lancet {
    public static void e3(String str) {
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                Origin.callVoid();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ama", "e3", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        Origin.callVoid();
    }

    public void e(String str) {
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                Origin.callVoid();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ama", "e", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        Origin.callVoid();
    }

    public static boolean a3(String str) {
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                return ((Boolean) Origin.call()).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ama", "a3", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        return ((Boolean) Origin.call()).booleanValue();
    }

    public static void a7(cg cgVar, String str) {
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                Origin.callVoid();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ama", "a7", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        Origin.callVoid();
    }
}
