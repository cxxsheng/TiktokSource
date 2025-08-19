package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.ConversationExtOpConfig;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImSdkConversationExtOpAB {
    public static final ImSdkConversationExtOpAB LIZ = new ImSdkConversationExtOpAB();
    public static ConversationExtOpConfig LIZIZ;

    @JvmStatic
    public static final boolean LIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ConversationExtOpConfig conversationExtOpConfig = LIZIZ;
        if (conversationExtOpConfig != null) {
            return conversationExtOpConfig.LIZIZ();
        }
        LIZ.getClass();
        return LIZJ(context).LIZIZ();
    }

    @JvmStatic
    public static final String LIZIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ.getClass();
        return LIZJ(context).LJI();
    }

    @JvmStatic
    public static final boolean LIZLLL(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ConversationExtOpConfig conversationExtOpConfig = LIZIZ;
        if (conversationExtOpConfig != null) {
            return conversationExtOpConfig.LJII();
        }
        LIZ.getClass();
        return LIZJ(context).LJII();
    }

    public static ConversationExtOpConfig LIZJ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        ConversationExtOpConfig conversationExtOpConfig = new ConversationExtOpConfig(false, true, 0.1f, 0.01f, 86400000L, 5000L, "", CollectionsKt__CollectionsKt.arrayListOf("a:stranger_box_uid", "a:s_sink_conversation", "a:s_hide_conversation"), CollectionsKt__CollectionsKt.arrayListOf("a:s_is_folded", "a:is_in_stranger_box", "s:mark_invisible_time"));
        aBSettingsManager.getClass();
        ConversationExtOpConfig conversationExtOpConfig2 = (ConversationExtOpConfig) ABSettingsManager.LIZLLL(context, "im_sdk_conv_ext_op", conversationExtOpConfig, false);
        LIZIZ = conversationExtOpConfig2;
        return conversationExtOpConfig2;
    }
}
