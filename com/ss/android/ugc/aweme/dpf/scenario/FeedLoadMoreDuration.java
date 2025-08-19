package com.ss.android.ugc.aweme.dpf.scenario;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("ddpf_feed_load_more_duration")
/* loaded from: classes.dex */
public final class FeedLoadMoreDuration {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedLoadMoreDuration$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.dpf.scenario.FeedLoadMoreDuration$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "ddpf_feed_load_more_duration", 31744, 1500));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dp.sce5.FeedLoadMoreDuration$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Lazy lazy = FeedLoadMoreDuration.LIZ;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 1500;
            }
            return (Integer) objCreateFailure;
        }
    });
}
