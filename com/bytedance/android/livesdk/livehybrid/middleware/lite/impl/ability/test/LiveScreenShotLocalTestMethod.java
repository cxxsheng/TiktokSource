package com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.test;

import X.AbstractC1500500p2b;
import X.AbstractC1500550p2g;
import X.C1498740ozl;
import X.C1500620p2n;
import X.C508101rg;
import X.InterfaceC1498160oyp;
import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.infrastructure.LiveJsbAbilityContextXBridge3Impl;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LiveScreenShotLocalTestMethod extends AbstractC1500500p2b {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(75));

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1498740ozl.LIZ(bridgeContext);
        new ALambdaS843S0100000_12(bridgeContext, 14);
        Object value = this.d.getValue();
        LiveJsbAbilityContextXBridge3Impl context = C508101rg.LIZ(bridgeContext);
        ALambdaS915S0100000_31 aLambdaS915S0100000_31 = new ALambdaS915S0100000_31(callback, (CompletionBlock<InterfaceC1498160oyp>) 50);
        value.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        C1500620p2n.LIZ.LIZ.getClass();
        aLambdaS915S0100000_31.invoke(new AbstractC1500550p2g() { // from class: X.0p2h
        });
    }
}
