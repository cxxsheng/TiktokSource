package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152460fzF;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_localLife_poiWarmUp {
    public static IDLXBridgeMethod create() {
        return new AbstractC1152460fzF() { // from class: X.0ose
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1494340osf params = (InterfaceC1494340osf) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String bizCode = params.getBizCode();
                if (Intrinsics.areEqual((Object) params.getLevel(), (Object) 0)) {
                    C1490680oml.LIZ("poi_detail_ng", bizCode, AFLambdaS356S0000000_4.get$arr$(516));
                } else {
                    if (!Intrinsics.areEqual((Object) params.getLevel(), (Object) 1)) {
                        return;
                    }
                    C1490680oml.LIZ("poi_detail_ng", bizCode, AFLambdaS356S0000000_4.get$arr$(517));
                }
            }
        };
    }
}
