package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

@ABKey("im_group_fold_box_exp")
/* loaded from: classes38.dex */
public final class ABImFoldedBoxExp {
    public static final int COLD_WINDOW = 8;
    public static final int FANS_GROUP = 2;
    public static final int NORMAL_GROUP = 1;
    public static final ABImFoldedBoxExp INSTANCE = new ABImFoldedBoxExp();

    @Group(isDefault = true, value = "线上")
    public static final int DEFAULT = 10;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(143));

    @JvmStatic
    public static final boolean isOpen() {
        if (INSTANCE.getValue() != 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean needColdLaunchDialog() {
        if ((INSTANCE.getValue() & 8) == 8) {
            return true;
        }
        return false;
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    @JvmStatic
    public static final boolean enableGroupType(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (!conversation.isGroupChat()) {
            return false;
        }
        if (ConversationExtKt.LLF(conversation)) {
            if ((INSTANCE.getValue() & 2) != 2) {
                return false;
            }
            return true;
        }
        if ((INSTANCE.getValue() & 1) != 1) {
            return false;
        }
        return true;
    }
}
