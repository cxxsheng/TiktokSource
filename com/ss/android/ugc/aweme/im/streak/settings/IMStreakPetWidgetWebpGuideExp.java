package com.ss.android.ugc.aweme.im.streak.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_streak_pet_widget_guide_webp_exp")
/* loaded from: classes.dex */
public final class IMStreakPetWidgetWebpGuideExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMStreakPetWidgetWebpGuideExp$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.im.streak.settings.IMStreakPetWidgetWebpGuideExp$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            int iIntValue = 0;
            try {
                objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_streak_pet_widget_guide_webp_exp", 31744, 0));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.str4.set1.IMStreakPetWidgetWebpGuideExp$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Integer num = (Integer) objCreateFailure;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                Lazy lazy = IMStreakPetWidgetWebpGuideExp.LIZ;
            }
            return Integer.valueOf(iIntValue);
        }
    });

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
