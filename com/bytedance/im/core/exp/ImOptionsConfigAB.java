package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.IMSdkOptions;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImOptionsConfigAB {
    static {
        new ImOptionsConfigAB();
    }

    @JvmStatic
    public static final IMSdkOptions LIZ(IMSdkContext context) {
        IMSdkOptions iMSdkOptions;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.isPigeon()) {
            iMSdkOptions = new IMSdkOptions();
            iMSdkOptions.LJIIJJI();
            iMSdkOptions.LJIIJ();
            iMSdkOptions.LJIIIIZZ();
            iMSdkOptions.LJIIIZ();
        } else {
            iMSdkOptions = new IMSdkOptions();
        }
        ABSettingsManager.LIZ.getClass();
        return (IMSdkOptions) ABSettingsManager.LIZLLL(context, "im_options_config", iMSdkOptions, false);
    }
}
