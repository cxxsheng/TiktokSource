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

@SettingsKey("im_streak_fake_clean_client_expire")
/* loaded from: classes.dex */
public final class StreakFakeCleanMonitor {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((StreakFakeCleanMonitor$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.streak.fake.config.StreakFakeCleanMonitor$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            boolean zBooleanValue = true;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_streak_fake_clean_client_expire", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.str4.fak1.con1.StreakFakeCleanMonitor$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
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
                Lazy lazy = StreakFakeCleanMonitor.LIZ;
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });
}
