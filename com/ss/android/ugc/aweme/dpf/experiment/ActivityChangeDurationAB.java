package com.ss.android.ugc.aweme.dpf.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("ddpf_activity_change_duration")
/* loaded from: classes.dex */
public final class ActivityChangeDurationAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ActivityChangeDurationAB$value$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.dpf.experiment.ActivityChangeDurationAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Long.valueOf(ABManager.getInstance().getLongValue(true, "ddpf_activity_change_duration", 31744, PageSessionHandleDelay.DEFAULT));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dp.ex.ActivityChangeDurationAB$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Lazy lazy = ActivityChangeDurationAB.LIZ;
            Long lValueOf = Long.valueOf(PageSessionHandleDelay.DEFAULT);
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = lValueOf;
            }
            return (Long) objCreateFailure;
        }
    });
}
