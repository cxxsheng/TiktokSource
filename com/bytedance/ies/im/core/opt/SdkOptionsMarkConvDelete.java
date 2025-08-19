package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

@ABKey("im_sdk_mark_conv_delete")
/* loaded from: classes19.dex */
public final class SdkOptionsMarkConvDelete {
    public static final SdkOptionsMarkConvDelete INSTANCE = new SdkOptionsMarkConvDelete();

    @Group("Online")
    public static final boolean DEFAULT = true;

    @Group(isDefault = true, value = "Mark conversation delete")
    public static final boolean EXP1 = true;
    public static final Lazy markConversationDelete$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(92));

    @JvmStatic
    public static /* synthetic */ void getMarkConversationDelete$annotations() {
    }

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean getEXP1() {
        return EXP1;
    }

    public static final boolean getMarkConversationDelete() {
        return ((Boolean) markConversationDelete$delegate.getValue()).booleanValue();
    }
}
