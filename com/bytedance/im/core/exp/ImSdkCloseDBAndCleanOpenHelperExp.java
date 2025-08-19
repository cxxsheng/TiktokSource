package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImSdkCloseDBAndCleanOpenHelperExp {
    public static final ImSdkCloseDBAndCleanOpenHelperExp LIZ = new ImSdkCloseDBAndCleanOpenHelperExp();

    public static boolean LIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        if (ABSettingsManager.LIZIZ(context, "im_sdk_close_db_clean", 0, false) != 1) {
            return false;
        }
        return true;
    }
}
