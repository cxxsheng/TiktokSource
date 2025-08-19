package com.ss.android.ugc.aweme.im.streak.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_streak_achieve_support_incremental_update")
/* loaded from: classes.dex */
public final class IMStreakAchieveSupportIncrementalUpdate {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMStreakAchieveSupportIncrementalUpdate$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.streak.experiment.IMStreakAchieveSupportIncrementalUpdate$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            boolean zBooleanValue = true;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_streak_achieve_support_incremental_update", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.str4.ex.IMStreakAchieveSupportIncrementalUpdate$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Boolean bool = (Boolean) objCreateFailure;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                Lazy lazy = IMStreakAchieveSupportIncrementalUpdate.LIZ;
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });
}
