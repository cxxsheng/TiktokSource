package com.bytedance.android.livesdk.livecommerce.dynamiccontext;

import X.InterfaceC624900OWf;
import X.InterfaceC624920OWh;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public final class LiveDynamicContext {
    public static final Lazy<LiveDynamicContext> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(144));
    public InterfaceC624900OWf LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS845S0100000_14(this, 109));

    public final InterfaceC624920OWh LIZ() {
        return (InterfaceC624920OWh) this.LIZIZ.getValue();
    }
}
