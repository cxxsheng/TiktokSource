package com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.longlink;

import X.C0KE4;
import X.C0KE6;
import X.C0KE9;
import X.C1498740ozl;
import X.C508101rg;
import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.infrastructure.LiveJsbAbilityContextXBridge3Impl;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class LiveDisconnectLongLinkMethod extends C0KE6 {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(7));

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1498740ozl.LIZ(bridgeContext);
        Object value = this.d.getValue();
        LiveJsbAbilityContextXBridge3Impl context = C508101rg.LIZ(bridgeContext);
        Unit param = Unit.INSTANCE;
        ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12(callback, (CompletionBlock<Object>) 42);
        value.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        C0KE4.LIZ(context.LIZ.getContainerID()).LIZ(context);
        aLambdaS896S0100000_12.invoke(C0KE9.LIZIZ);
    }
}
