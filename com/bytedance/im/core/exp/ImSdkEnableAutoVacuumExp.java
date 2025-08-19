package com.bytedance.im.core.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ImSdkEnableAutoVacuumExp {
    public static final ImSdkEnableAutoVacuumExp LIZ = new ImSdkEnableAutoVacuumExp();

    public static boolean LIZ(IMSdkContext context) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            ABSettingsManager.LIZ.getClass();
            objCreateFailure = Boolean.valueOf(ABSettingsManager.LIZ(context, "im_sdk_auto_vacuum_opt", false, false));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.exp1.ImSdkEnableAutoVacuumExp", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }
}
