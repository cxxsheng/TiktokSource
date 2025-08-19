package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("splash_aweme_realtime_data_save_delay")
/* loaded from: classes.dex */
public final class SplashAwemeRealtimeDataSaveDelay {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SplashAwemeRealtimeDataSaveDelay$delay$2) new Function0<Long>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAwemeRealtimeDataSaveDelay$delay$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Long.valueOf(ABManager.getInstance().getLongValue(true, "splash_aweme_realtime_data_save_delay", 31744, 5000L));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ab.SplashAwemeRealtimeDataSaveDelay$delay$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Lazy lazy = SplashAwemeRealtimeDataSaveDelay.LIZ;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 5000L;
            }
            return (Long) objCreateFailure;
        }
    });
}
