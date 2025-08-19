package com.ss.android.ugc.aweme.lancet;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import me.ele.lancet.base.Origin;

/* loaded from: classes.dex */
public class ThreadPoolCastLancet {
    public void allowCoreThreadTimeOut(boolean z) throws Exception {
        try {
            if (Build.VERSION.SDK_INT <= 23) {
                try {
                    Origin.callVoid();
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.thr3", "allcorthtiou", "java/lang/Exception", ProfileManager.VERSION);
                    if (e instanceof ClassCastException) {
                        return;
                    } else {
                        throw e;
                    }
                }
            }
            Origin.callVoid();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.la.thr3", "allcorthtiou", "java/lang/Exception", ProfileManager.VERSION);
            if (e2 instanceof IllegalArgumentException) {
                Ensure.ensureNotReachHere(e2);
                return;
            }
            throw e2;
        }
    }
}
