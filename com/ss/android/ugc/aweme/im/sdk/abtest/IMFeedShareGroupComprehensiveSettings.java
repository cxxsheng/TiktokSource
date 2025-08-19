package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("feed_share_group_config")
/* loaded from: classes31.dex */
public final class IMFeedShareGroupComprehensiveSettings {

    @Group(isDefault = true)
    public static final IMFeedShareGroupComprehensiveModel LIZ = new IMFeedShareGroupComprehensiveModel();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(452));

    public static boolean LIZ(IMConversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Lazy lazy = LIZIZ;
        int minCount = ((IMFeedShareGroupComprehensiveModel) lazy.getValue()).getMinCount();
        int maxCount = ((IMFeedShareGroupComprehensiveModel) lazy.getValue()).getMaxCount();
        int conversationMemberCount = conversation.getConversationMemberCount();
        if (minCount <= conversationMemberCount && conversationMemberCount <= maxCount && ((IMFeedShareGroupComprehensiveModel) lazy.getValue()).getAllowedGroupTypes().contains(Integer.valueOf(conversation.getGroupType()))) {
            return true;
        }
        return false;
    }
}
