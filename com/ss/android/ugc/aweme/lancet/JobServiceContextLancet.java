package com.ss.android.ugc.aweme.lancet;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class JobServiceContextLancet {
    public Void doInBackground(Void... voidArr) {
        try {
            System.out.println("JobServiceContextLancet, doInBackground");
            return (Void) Origin.call();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.job", "doinba", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
