package com.bytedance.im.core.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMSdkCmdV2ArchOpAB {
    public static final IMSdkCmdV2ArchOpAB LIZ = new IMSdkCmdV2ArchOpAB();
    public static final IMSdkCmdV2ArchOpConfig LIZIZ = new IMSdkCmdV2ArchOpConfig(false, ProfileManager.VERSION);

    @JvmStatic
    public static final boolean LIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ.getClass();
        return LIZIZ(context).LIZIZ();
    }

    public static IMSdkCmdV2ArchOpConfig LIZIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        IMSdkCmdV2ArchOpConfig iMSdkCmdV2ArchOpConfig = LIZIZ;
        aBSettingsManager.getClass();
        return (IMSdkCmdV2ArchOpConfig) ABSettingsManager.LIZLLL(context, "im_sdk_cmd_v2_arch_op", iMSdkCmdV2ArchOpConfig, false);
    }
}
