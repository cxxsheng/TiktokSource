package com.ss.android.ugc.aweme.feed.cache.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("offline_mode_threshold")
/* loaded from: classes.dex */
public final class OfflineModeThresholdSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((OfflineModeThresholdSetting$threshold$2) new Function0<Float>() { // from class: com.ss.android.ugc.aweme.feed.cache.experiment.OfflineModeThresholdSetting$threshold$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Float invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Float.valueOf(SettingsManager.getInstance().getFloatValue("offline_mode_threshold", 1.0f));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.ex.OfflineModeThresholdSetting$threshold$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = OfflineModeThresholdSetting.LIZ;
                objCreateFailure = Float.valueOf(1.0f);
            }
            return (Float) objCreateFailure;
        }
    });
}
