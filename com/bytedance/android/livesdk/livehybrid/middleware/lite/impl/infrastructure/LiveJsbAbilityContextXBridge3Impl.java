package com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.infrastructure;

import X.InterfaceC404740FnB;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class LiveJsbAbilityContextXBridge3Impl implements InterfaceC404740FnB {
    public final IBDXBridgeContext LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC404740FnB
    public final void LIZ(Map map) {
        this.LIZ.sendEvent("longLinkMessageReceived", map);
    }

    public LiveJsbAbilityContextXBridge3Impl(IBDXBridgeContext xBridge3Context) {
        Intrinsics.checkNotNullParameter(xBridge3Context, "xBridge3Context");
        this.LIZ = xBridge3Context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 15));
    }
}
