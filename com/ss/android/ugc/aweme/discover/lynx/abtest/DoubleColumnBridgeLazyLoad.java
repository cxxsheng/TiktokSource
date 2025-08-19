package com.ss.android.ugc.aweme.discover.lynx.abtest;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("double_column_bridge_lazy_load")
/* loaded from: classes15.dex */
public final class DoubleColumnBridgeLazyLoad {
    public static final boolean LIZ = ABManager.getInstance().getBooleanValue(true, "double_column_bridge_lazy_load", 31744, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(222));
}
