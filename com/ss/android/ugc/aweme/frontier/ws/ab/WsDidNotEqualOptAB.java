package com.ss.android.ugc.aweme.frontier.ws.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("ws_did_not_equal_opt")
/* loaded from: classes37.dex */
public final class WsDidNotEqualOptAB {

    @Group(isDefault = true)
    public static final boolean DEFAULT = false;
    public static final WsDidNotEqualOptAB INSTANCE = new WsDidNotEqualOptAB();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(327));

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean enable() {
        return getValue();
    }

    private final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }
}
