package com.ss.android.ugc.aweme.services;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("nita_relay_timeout")
/* loaded from: classes.dex */
public final class NitaRelayTimeoutAB {

    @Group("100ms")
    public static final int VALUE_100 = 100;

    @Group(isDefault = true, value = "200ms")
    public static final int VALUE_200 = 200;
    public static final NitaRelayTimeoutAB INSTANCE = new NitaRelayTimeoutAB();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((NitaRelayTimeoutAB$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.services.NitaRelayTimeoutAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(NitaRelayTimeoutAB.VALUE_200, "nita_relay_timeout", "com/ss/android/ugc/aweme/services/NitaRelayTimeoutAB", "default"));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.NitaRelayTimeoutAB$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Integer numValueOf = Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT);
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = numValueOf;
            }
            return (Integer) objCreateFailure;
        }
    });

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
