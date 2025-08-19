package com.ss.android.ugc.aweme.following.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("follow_avatar_anim_optimize")
/* loaded from: classes.dex */
public final class FollowAvatarAnimOptimizeExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FollowAvatarAnimOptimizeExperiment$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.following.experiment.FollowAvatarAnimOptimizeExperiment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("follow_avatar_anim_optimize", false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.ex.FollowAvatarAnimOptimizeExperiment$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = FollowAvatarAnimOptimizeExperiment.LIZ;
                objCreateFailure = Boolean.FALSE;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
