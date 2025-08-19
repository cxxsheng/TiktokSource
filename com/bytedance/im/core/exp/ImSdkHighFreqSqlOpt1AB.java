package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImSdkHighFreqSqlOpt1AB {
    static {
        new ImSdkHighFreqSqlOpt1AB();
    }

    @JvmStatic
    public static final boolean LIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        return ABSettingsManager.LIZ(context, "im_sdk_high_freq_sql_opt_1", false, false);
    }
}
