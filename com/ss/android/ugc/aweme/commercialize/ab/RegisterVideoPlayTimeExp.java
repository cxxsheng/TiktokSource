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

@ABKey("register_video_play_time_reduce_ab")
/* loaded from: classes.dex */
public final class RegisterVideoPlayTimeExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((RegisterVideoPlayTimeExp$config$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.ab.RegisterVideoPlayTimeExp$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            boolean zBooleanValue = false;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "register_video_play_time_reduce_ab", 31744, false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ab.RegisterVideoPlayTimeExp$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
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
                Lazy lazy = RegisterVideoPlayTimeExp.LIZ;
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });
}
