package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImSingleAidoubleSetting {
    static {
        new ImSingleAidoubleSetting();
    }

    @JvmStatic
    public static final boolean LIZ(IMSdkContext context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.isPigeon()) {
            i = 0;
        } else {
            i = 15;
        }
        ABSettingsManager.LIZ.getClass();
        if ((ABSettingsManager.LIZIZ(context, "im_single_aidouble_setting", i, true) & 1) != 1) {
            return false;
        }
        return true;
    }
}
