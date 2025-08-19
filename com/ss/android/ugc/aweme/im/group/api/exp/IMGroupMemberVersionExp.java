package com.ss.android.ugc.aweme.im.group.api.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.model.Conversation;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_group_member_version_exp")
/* loaded from: classes29.dex */
public final class IMGroupMemberVersionExp {

    @Group(isDefault = true, value = "对照组")
    public static final int DEFAULT = 0;
    public static final IMGroupMemberVersionExp INSTANCE = new IMGroupMemberVersionExp();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(463));

    private final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    public final boolean isEnable() {
        if (getValue() > DEFAULT) {
            return true;
        }
        return false;
    }

    public final boolean isEnable(Conversation conversation) {
        if (conversation != null && conversation.isGroupChat() && conversation.isMember() && isEnable()) {
            return true;
        }
        return false;
    }
}
