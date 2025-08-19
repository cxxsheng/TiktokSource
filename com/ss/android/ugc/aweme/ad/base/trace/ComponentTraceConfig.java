package com.ss.android.ugc.aweme.ad.base.trace;

import X.C929320aBL;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("feed_component_trace_config")
/* loaded from: classes16.dex */
public final class ComponentTraceConfig {

    @Group(isDefault = true, value = "开启")
    public static final C929320aBL LIZ;
    public static final Lazy LIZIZ;

    @JvmStatic
    public static final C929320aBL LIZ() {
        return (C929320aBL) LIZIZ.getValue();
    }

    static {
        new C929320aBL(false, false, true, false, true, CollectionsKt__CollectionsKt.emptyList());
        LIZ = new C929320aBL(true, false, true, false, true, CollectionsKt__CollectionsKt.emptyList());
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(695));
    }
}
