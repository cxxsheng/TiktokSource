package com.ss.android.ugc.aweme.services;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("nita_view_tag_interceptor")
/* loaded from: classes.dex */
public final class NitaViewTagInterceptorAB {

    @Group(isDefault = true, value = "关")
    public static final boolean DISABLE = false;

    @Group("开")
    public static final boolean ENABLE = true;
    public static final NitaViewTagInterceptorAB INSTANCE = new NitaViewTagInterceptorAB();
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy((AnonymousClass2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.services.NitaViewTagInterceptorAB.isEnable.2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("nita_view_tag_interceptor", "com/ss/android/ugc/aweme/services/NitaViewTagInterceptorAB", "default", NitaViewTagInterceptorAB.DISABLE));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.NitaViewTagInterceptorAB$isEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            return (Boolean) objCreateFailure;
        }
    });

    public final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }
}
