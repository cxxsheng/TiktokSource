package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.ConversationCacheOptConfig;
import com.bytedance.im.core.mi.IMSdkContext;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImConversationCacheOptAB {
    static {
        new ImConversationCacheOptAB();
    }

    @JvmStatic
    public static final ConversationCacheOptConfig LIZ(IMSdkContext context) {
        ConversationCacheOptConfig conversationCacheOptConfig;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.isPigeon()) {
            conversationCacheOptConfig = new ConversationCacheOptConfig();
        } else {
            conversationCacheOptConfig = new ConversationCacheOptConfig();
            conversationCacheOptConfig.LIZ = true;
            conversationCacheOptConfig.LIZIZ = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        }
        ABSettingsManager.LIZ.getClass();
        return (ConversationCacheOptConfig) ABSettingsManager.LIZLLL(context, "im_conversation_cache_opt", conversationCacheOptConfig, false);
    }
}
