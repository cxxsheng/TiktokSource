package com.ss.android.ugc.aweme.commercialize.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_ad_native_button_fold_opt_ab")
/* loaded from: classes.dex */
public final class BottomLabelViewFoldOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BottomLabelViewFoldOptAB$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.commercialize.experiment.BottomLabelViewFoldOptAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_ad_native_button_fold_opt_ab", 31744, 2));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ex.BottomLabelViewFoldOptAB$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = 2;
            }
            return (Integer) objCreateFailure;
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
