package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("enable_new_live_push_avoid_rules")
/* loaded from: classes40.dex */
public final class ABLiveInnerPushAvoidRulesExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(672));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
