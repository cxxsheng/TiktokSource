package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImColdLaunchIntAB {
    public static final ImColdLaunchIntAB LIZ = new ImColdLaunchIntAB();

    @JvmStatic
    public static final boolean LIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ.getClass();
        ABSettingsManager.LIZ.getClass();
        if ((ABSettingsManager.LIZIZ(context, "im_cold_launch_int", 0, false) & 8) != 8) {
            return false;
        }
        return true;
    }
}
