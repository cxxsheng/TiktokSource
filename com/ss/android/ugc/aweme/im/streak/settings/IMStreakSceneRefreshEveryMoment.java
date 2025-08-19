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

@SettingsKey("im_streak_support_refresh_every_time_scene")
/* loaded from: classes38.dex */
public final class IMStreakSceneRefreshEveryMoment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMStreakSceneRefreshEveryMoment$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.im.streak.settings.IMStreakSceneRefreshEveryMoment$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            int iIntValue = 3;
            try {
                objCreateFailure = Integer.valueOf(SettingsManager.getInstance().getIntValue("im_streak_support_refresh_every_time_scene", 3));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.str4.set1.IMStreakSceneRefreshEveryMoment$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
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
                Lazy lazy = IMStreakSceneRefreshEveryMoment.LIZ;
            }
            return Integer.valueOf(iIntValue);
        }
    });

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r5) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.settings.IMStreakSceneRefreshEveryMoment.LIZ(java.lang.String):boolean");
    }
}
