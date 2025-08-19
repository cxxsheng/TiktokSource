package com.ss.android.ugc.aweme.aicreation;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("tools_ai_creation_inner_push_switch")
/* loaded from: classes2.dex */
public final class AICreationQueryTaskShowInnerPushSwitch {
    public static final AICreationQueryTaskShowInnerPushSwitch INSTANCE = new AICreationQueryTaskShowInnerPushSwitch();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(58));

    public final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
