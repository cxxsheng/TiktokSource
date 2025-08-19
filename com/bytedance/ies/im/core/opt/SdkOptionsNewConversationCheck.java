package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("im_sdk_enable_new_conversation_check")
/* loaded from: classes36.dex */
public final class SdkOptionsNewConversationCheck {
    public static final SdkOptionsNewConversationCheck INSTANCE = new SdkOptionsNewConversationCheck();

    @Group(isDefault = true, value = "Online")
    public static final int DEFAULT = 1;

    @Group("Enable new conversation check")
    public static final int EXP1 = 1;
    public static final Lazy useNewConversationCheck$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(17));

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final int getEXP1() {
        return EXP1;
    }

    public final boolean getUseNewConversationCheck() {
        return ((Boolean) useNewConversationCheck$delegate.getValue()).booleanValue();
    }
}
