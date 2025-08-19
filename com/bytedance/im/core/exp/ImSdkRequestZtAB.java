package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.RequestZTConfig;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImSdkRequestZtAB {
    static {
        new ImSdkRequestZtAB();
    }

    @JvmStatic
    public static final RequestZTConfig LIZ(IIMSdkClientInternal context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        RequestZTConfig requestZTConfig = new RequestZTConfig();
        aBSettingsManager.getClass();
        return (RequestZTConfig) ABSettingsManager.LIZLLL(context, "im_sdk_request_zt", requestZTConfig, false);
    }
}
