package com.ss.android.ugc.aweme.ad.feed.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("light_feedback_fps")
/* loaded from: classes.dex */
public final class LightFeedbackFpsExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LightFeedbackFpsExp$isEnabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ad.feed.exp.LightFeedbackFpsExp$isEnabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "light_feedback_fps", 31744, true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.exp1.LightFeedbackFpsExp$isEnabled$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = LightFeedbackFpsExp.LIZ;
                objCreateFailure = Boolean.TRUE;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
