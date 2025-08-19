package com.ss.android.ugc.aweme.bullet.experiments;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("bullet_log_use_handler")
/* loaded from: classes.dex */
public final class BulletLoggerUseHandler {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BulletLoggerUseHandler$ENABLE$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.bullet.experiments.BulletLoggerUseHandler$ENABLE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "bullet_log_use_handler", 31744, true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.exp4.BulletLoggerUseHandler$ENABLE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Lazy lazy = BulletLoggerUseHandler.LIZ;
            Boolean bool = Boolean.TRUE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
