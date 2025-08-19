package com.bytedance.im.core.exp;

import X.C966880b9v;
import com.bytedance.im.core.abtest.GetConvInfoDowngradeConfig;
import com.bytedance.im.core.internal.utils.IMLogInternal;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImSdkGetConvInfoDowngradeSettings {
    static {
        new ImSdkGetConvInfoDowngradeSettings();
    }

    @JvmStatic
    public static final long LIZ(IMSdkContext context, Conversation conversation) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (conversation != null && conversation.isGroupChat() && !context.isPigeon()) {
            int iLIZ = C966880b9v.LIZ(conversation);
            GetConvInfoDowngradeConfig getConvInfoDowngradeConfig = new GetConvInfoDowngradeConfig(0L, 500L, 500L, 500L);
            IMLogInternal iMLogInternal = context.getIMLogInternal();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImSdkGetConvInfoDowngradeSettings getDelayTime config:");
            sb.append(getConvInfoDowngradeConfig);
            sb.append(", conversationId:");
            sb.append(conversation.getConversationId());
            sb.append(", groupMemberLimit:");
            sb.append(iLIZ);
            sb.append(' ');
            iMLogInternal.i(StringBuilderCache.release(sb));
            if (iLIZ < 200) {
                return getConvInfoDowngradeConfig.LJ();
            }
            if (iLIZ < 500) {
                return getConvInfoDowngradeConfig.LIZJ();
            }
            if (iLIZ < 1000) {
                return getConvInfoDowngradeConfig.LIZLLL();
            }
            return getConvInfoDowngradeConfig.LIZIZ();
        }
        return 0L;
    }
}
