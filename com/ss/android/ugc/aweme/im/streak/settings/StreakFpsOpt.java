package com.ss.android.ugc.aweme.im.streak.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_streak_fps_opt")
/* loaded from: classes.dex */
public final class StreakFpsOpt {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;

    static {
        boolean z;
        boolean z2;
        Lazy lazy = LazyKt__LazyJVMKt.lazy((StreakFpsOpt$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.im.streak.settings.StreakFpsOpt$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                Object objCreateFailure;
                int iIntValue = 0;
                try {
                    objCreateFailure = Integer.valueOf(SettingsManager.getInstance().getIntValue("im_streak_fps_opt", 0));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.str4.set1.StreakFpsOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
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
                    Lazy lazy2 = StreakFpsOpt.LIZ;
                }
                return Integer.valueOf(iIntValue);
            }
        });
        LIZ = lazy;
        boolean z3 = true;
        if ((((Number) lazy.getValue()).intValue() & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if ((((Number) lazy.getValue()).intValue() & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZJ = z2;
        if ((((Number) lazy.getValue()).intValue() & 4) == 0) {
            z3 = false;
        }
        LIZLLL = z3;
    }
}
