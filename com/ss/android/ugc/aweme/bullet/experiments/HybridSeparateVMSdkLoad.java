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

@ABKey("hybrid_separate_vmsdk_load")
/* loaded from: classes.dex */
public final class HybridSeparateVMSdkLoad {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HybridSeparateVMSdkLoad$ENABLE$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.bullet.experiments.HybridSeparateVMSdkLoad$ENABLE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hybrid_separate_vmsdk_load", 31744, true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.exp4.HybridSeparateVMSdkLoad$ENABLE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Lazy lazy = HybridSeparateVMSdkLoad.LIZ;
            Boolean bool = Boolean.TRUE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
