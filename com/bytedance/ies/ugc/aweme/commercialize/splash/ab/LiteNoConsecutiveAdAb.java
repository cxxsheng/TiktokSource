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

@ABKey("lite_ensure_no_consecutive_ad")
/* loaded from: classes.dex */
public final class LiteNoConsecutiveAdAb {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LiteNoConsecutiveAdAb$supportNoConsecutiveAd$2) new Function0<Boolean>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.ab.LiteNoConsecutiveAdAb$supportNoConsecutiveAd$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "lite_ensure_no_consecutive_ad", 31744, false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ab.LiteNoConsecutiveAdAb$supportNoConsecutiveAd$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = Boolean.FALSE;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
