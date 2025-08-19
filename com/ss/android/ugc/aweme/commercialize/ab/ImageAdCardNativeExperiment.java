package com.ss.android.ugc.aweme.commercialize.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("ad_image_card_native_type")
/* loaded from: classes.dex */
public final class ImageAdCardNativeExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ImageAdCardNativeExperiment$CONFIG$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.commercialize.ab.ImageAdCardNativeExperiment$CONFIG$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "ad_image_card_native_type", 31744, 0));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ab.ImageAdCardNativeExperiment$CONFIG$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Lazy lazy = ImageAdCardNativeExperiment.LIZ;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 0;
            }
            return (Integer) objCreateFailure;
        }
    });
}
