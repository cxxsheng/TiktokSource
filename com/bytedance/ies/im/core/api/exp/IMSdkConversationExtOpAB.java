package com.bytedance.ies.im.core.api.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.abtest.ConversationExtOpConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("im_sdk_conv_ext_op")
/* loaded from: classes37.dex */
public final class IMSdkConversationExtOpAB {
    public static final IMSdkConversationExtOpAB INSTANCE = new IMSdkConversationExtOpAB();

    @Group(isDefault = true)
    public static final ConversationExtOpConfig DEFAULT = new ConversationExtOpConfig(false, true, 0.1f, 0.01f, 86400000, 5000, "", CollectionsKt__CollectionsKt.arrayListOf("a:stranger_box_uid", "a:s_sink_conversation", "a:s_hide_conversation"), CollectionsKt__CollectionsKt.arrayListOf("a:s_is_folded", "a:is_in_stranger_box", "s:mark_invisible_time"));
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(33));

    public final ConversationExtOpConfig getDEFAULT() {
        return DEFAULT;
    }

    private final ConversationExtOpConfig getValue() {
        return (ConversationExtOpConfig) value$delegate.getValue();
    }

    public final boolean enable() {
        return getValue().LIZIZ();
    }
}
