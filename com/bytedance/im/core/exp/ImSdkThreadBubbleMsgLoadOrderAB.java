package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.ThreadChatConfig;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.ThreadBubbleMessageDirection;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImSdkThreadBubbleMsgLoadOrderAB {
    public static Boolean LIZ;

    static {
        new ImSdkThreadBubbleMsgLoadOrderAB();
    }

    @JvmStatic
    public static final ThreadBubbleMessageDirection LIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean boolValueOf = LIZ;
        if (boolValueOf == null) {
            ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
            ThreadChatConfig threadChatConfig = new ThreadChatConfig(false, 2, true);
            aBSettingsManager.getClass();
            boolValueOf = Boolean.valueOf(((ThreadChatConfig) ABSettingsManager.LIZLLL(context, "im_sdk_thread_chat_configs", threadChatConfig, false)).LIZIZ());
            LIZ = boolValueOf;
        }
        if (boolValueOf.booleanValue()) {
            return ThreadBubbleMessageDirection.OLD;
        }
        return null;
    }
}
