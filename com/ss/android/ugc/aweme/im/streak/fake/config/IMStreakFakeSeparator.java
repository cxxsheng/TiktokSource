package com.ss.android.ugc.aweme.im.streak.fake.config;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_streak_fake_level_separator")
/* loaded from: classes.dex */
public final class IMStreakFakeSeparator {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMStreakFakeSeparator$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.streak.fake.config.IMStreakFakeSeparator$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = SettingsManager.getInstance().getStringValue("im_streak_fake_level_separator", "|");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.str4.fak1.con1.IMStreakFakeSeparator$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str == null) {
                Lazy lazy = IMStreakFakeSeparator.LIZ;
                return "|";
            }
            return str;
        }
    });
}
