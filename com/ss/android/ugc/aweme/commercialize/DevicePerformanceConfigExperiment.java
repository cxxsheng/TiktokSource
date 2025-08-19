package com.ss.android.ugc.aweme.commercialize;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("device_lower_performance_exp")
/* loaded from: classes.dex */
public final class DevicePerformanceConfigExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DevicePerformanceConfigExperiment$isLowPerformanceDevice$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.DevicePerformanceConfigExperiment$isLowPerformanceDevice$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "device_lower_performance_exp", 31744, false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.DevicePerformanceConfigExperiment$isLowPerformanceDevice$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Lazy lazy = DevicePerformanceConfigExperiment.LIZ;
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
