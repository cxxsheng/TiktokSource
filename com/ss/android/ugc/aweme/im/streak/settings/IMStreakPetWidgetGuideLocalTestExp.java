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

@ABKey("im_streak_pet_widget_guide_local_switch_exp")
/* loaded from: classes.dex */
public final class IMStreakPetWidgetGuideLocalTestExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMStreakPetWidgetGuideLocalTestExp$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.im.streak.settings.IMStreakPetWidgetGuideLocalTestExp$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            int iIntValue = 0;
            try {
                objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_streak_pet_widget_guide_local_switch_exp", 31744, 0));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.str4.set1.IMStreakPetWidgetGuideLocalTestExp$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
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
                Lazy lazy = IMStreakPetWidgetGuideLocalTestExp.LIZ;
            }
            return Integer.valueOf(iIntValue);
        }
    });
}
