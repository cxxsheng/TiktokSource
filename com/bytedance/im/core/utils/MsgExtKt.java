package com.bytedance.im.core.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MsgExtKt {
    public static final Boolean LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        Object localCache = message.getLocalCache(-30004);
        if (localCache != null) {
            return Boolean.valueOf(Intrinsics.areEqual(localCache, Boolean.TRUE));
        }
        return null;
    }

    public static final boolean LIZIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        return Intrinsics.areEqual(message.getLocalExt().get("a:is_share_merge"), ProfileManager.VERSION);
    }

    public static final String getMergeShareCardConId(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (!LIZIZ(message)) {
            return message.getConversationId();
        }
        return message.getLocalExt().get("a:share_merge_origin_con_id");
    }
}
