package com.bytedance.im.core.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.DiskCleanAndRetryConfig;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ImSdkDiskCleanExp {
    public static final ImSdkDiskCleanExp LIZ = new ImSdkDiskCleanExp();

    public static boolean LIZ(IMSdkContext context) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        Object obj = null;
        try {
            ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
            DiskCleanAndRetryConfig diskCleanAndRetryConfig = new DiskCleanAndRetryConfig(0, false);
            aBSettingsManager.getClass();
            objCreateFailure = (DiskCleanAndRetryConfig) ABSettingsManager.LIZLLL(context, "im_sdk_disk_full_opt", diskCleanAndRetryConfig, false);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.exp1.ImSdkDiskCleanExp", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        DiskCleanAndRetryConfig diskCleanAndRetryConfig2 = (DiskCleanAndRetryConfig) obj;
        if (diskCleanAndRetryConfig2 == null) {
            return false;
        }
        return diskCleanAndRetryConfig2.LIZ();
    }
}
