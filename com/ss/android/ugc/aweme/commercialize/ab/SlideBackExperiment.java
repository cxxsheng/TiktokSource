package com.ss.android.ugc.aweme.commercialize.ab;

import X.C146D;
import X.C951820ald;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("feed_slide_back_style")
/* loaded from: classes.dex */
public final class SlideBackExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SlideBackExperiment$showStyle$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.commercialize.ab.SlideBackExperiment$showStyle$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_slide_back_style", 31744, 0));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ab.SlideBackExperiment$showStyle$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 0;
            }
            return (Integer) objCreateFailure;
        }
    });

    @JvmStatic
    public static final boolean LIZ(C146D c146d, boolean z) {
        return C951820ald.LIZIZ(((Number) LIZ.getValue()).intValue(), c146d, z);
    }
}
