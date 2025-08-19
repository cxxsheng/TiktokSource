package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("boot_feed_request_block_ab")
/* loaded from: classes21.dex */
public final class BootFeedRequestBlockExp {
    public static volatile int LIZIZ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(608));
    public static final Object LIZJ = new Object();

    public static void LIZIZ() {
        if (((Number) LIZ.getValue()).longValue() > 0 && LIZIZ != 2) {
            synchronized (LIZJ) {
                if (LIZIZ == 0) {
                    LIZIZ = 1;
                }
            }
        }
    }

    public static void LIZ() {
        Lazy lazy = LIZ;
        if (((Number) lazy.getValue()).longValue() > 0 && LIZIZ != 2) {
            synchronized (LIZJ) {
                int i = LIZIZ;
                LIZIZ = 2;
                if (i == 1) {
                    try {
                        Thread.sleep(((Number) lazy.getValue()).longValue());
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.boo14", "blboo1fere", "java/lang/InterruptedException", ProfileManager.VERSION);
                    }
                }
            }
        }
    }
}
