package com.ss.android.ugc.aweme.impl;

import X.C01EV;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.impl.PushProcessLaunchImp;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("push_process_background_delay_time")
/* loaded from: classes.dex */
public final class OutMechanismAB {
    public static final OutMechanismAB LIZ = new OutMechanismAB();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((OutMechanismAB$delayTime$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.impl.OutMechanismAB$delayTime$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            long longValue;
            if (C01EV.LIZ()) {
                longValue = 0;
            } else {
                longValue = ABManager.getInstance().getLongValue(true, "push_process_background_delay_time", 31744, 0L);
            }
            return Long.valueOf(longValue);
        }
    });
    public static boolean LIZJ;

    public static void LIZ() {
        Lazy lazy = LIZIZ;
        if (((Number) lazy.getValue()).longValue() <= 0) {
            return;
        }
        synchronized (LIZ) {
            if (LIZJ) {
                return;
            }
            LIZJ = true;
            ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.02f0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PushProcessLaunchImp pushProcessLaunchImp = PushProcessLaunchImp.LIZ;
                    PushProcessLaunchImp.LIZIZ();
                }
            }, ((Number) lazy.getValue()).longValue(), TimeUnit.MILLISECONDS);
        }
    }
}
