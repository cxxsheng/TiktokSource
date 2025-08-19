package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("push_process_opt_v1")
/* loaded from: classes.dex */
public final class PushProcessKillOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PushProcessKillOptAB$delayTime$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.experiment.PushProcessKillOptAB$delayTime$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            long longValue;
            try {
                longValue = ABManager.getInstance().getLongValue(true, "push_process_opt_v1", 31744, -1L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.PushProcessKillOptAB$delayTime$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                longValue = -1;
            }
            return Long.valueOf(longValue);
        }
    });
}
