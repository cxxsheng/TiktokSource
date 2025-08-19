package com.ss.android.ugc.aweme.frontier.ws.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("ws_qos")
/* loaded from: classes17.dex */
public final class WsQosExperiment {

    @Group(isDefault = true, value = "默认")
    public static final boolean DEFAULT_DISABLE = false;
    public static final boolean ENABLE = true;
    public static final WsQosExperiment INSTANCE = new WsQosExperiment();
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS321S0000000_23.get$arr$(568));

    public final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }
}
