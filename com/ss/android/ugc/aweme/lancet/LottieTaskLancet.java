package com.ss.android.ugc.aweme.lancet;

import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class LottieTaskLancet {
    public void by_notifySuccessListeners(Object obj) {
        synchronized (This.get()) {
            Origin.callVoid();
        }
    }

    public void notifySuccessListeners(Object obj) {
        synchronized (This.get()) {
            Origin.callVoid();
        }
    }

    public void notifyFailureListeners(Throwable th) {
        try {
            Origin.callVoid();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.la.lot9", "nofai1lis3", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        try {
            Origin.callVoid();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.lot9", "ores7ins1sta1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
