package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImSdkGetConvMemberListLimitSettings {
    static {
        new ImSdkGetConvMemberListLimitSettings();
    }

    @JvmStatic
    public static final long LIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        return ABSettingsManager.LIZJ(context, "im_sdk_get_conv_member_list_limit", 502L);
    }
}
