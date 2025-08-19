package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.ImSdkDeleteConversationOptConfig;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ImSdkDeleteConversationOptAB {
    public static volatile ImSdkDeleteConversationOptConfig LIZ;

    static {
        new ImSdkDeleteConversationOptAB();
    }

    @JvmStatic
    public static final boolean LIZIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZ(context).LJ();
    }

    @JvmStatic
    public static final ImSdkDeleteConversationOptConfig LIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ImSdkDeleteConversationOptConfig imSdkDeleteConversationOptConfig = LIZ;
        if (imSdkDeleteConversationOptConfig == null) {
            ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
            ImSdkDeleteConversationOptConfig imSdkDeleteConversationOptConfig2 = new ImSdkDeleteConversationOptConfig(false, 0, 0, 0L);
            aBSettingsManager.getClass();
            ImSdkDeleteConversationOptConfig imSdkDeleteConversationOptConfig3 = (ImSdkDeleteConversationOptConfig) ABSettingsManager.LIZLLL(context, "im_sdk_delete_conv_opt", imSdkDeleteConversationOptConfig2, false);
            LIZ = imSdkDeleteConversationOptConfig3;
            return imSdkDeleteConversationOptConfig3;
        }
        return imSdkDeleteConversationOptConfig;
    }
}
