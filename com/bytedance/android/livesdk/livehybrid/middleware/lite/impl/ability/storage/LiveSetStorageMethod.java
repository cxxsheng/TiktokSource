package com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.storage;

import X.AbstractC518250KEa;
import X.AbstractC518280KEd;
import X.C1498740ozl;
import X.C1514770pPc;
import X.C508101rg;
import X.C518300KEf;
import X.C538860Ky1;
import X.InterfaceC518270KEc;
import android.app.Activity;
import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.infrastructure.LiveJsbAbilityContextXBridge3Impl;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class LiveSetStorageMethod extends AbstractC518250KEa {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(10));

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        InterfaceC518270KEc params = (InterfaceC518270KEc) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1514770pPc.LIZ(bridgeContext, callback);
        C1498740ozl.LIZ(bridgeContext);
        Object value = this.d.getValue();
        LiveJsbAbilityContextXBridge3Impl context = C508101rg.LIZ(bridgeContext);
        final String key = params.getKey();
        final String value2 = params.getValue();
        new Object(key, value2) { // from class: X.0KEh
        };
        ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12(callback, (CompletionBlock<Object>) 46);
        value.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Activity ownerActivity = context.LIZ.getOwnerActivity();
        Intrinsics.checkNotNull(ownerActivity);
        if (C538860Ky1.LIZ(ownerActivity).putString(key, value2).commit()) {
            aLambdaS896S0100000_12.invoke(C518300KEf.LIZIZ);
        } else {
            aLambdaS896S0100000_12.invoke(new AbstractC518280KEd() { // from class: X.0KEe
            });
        }
    }
}
