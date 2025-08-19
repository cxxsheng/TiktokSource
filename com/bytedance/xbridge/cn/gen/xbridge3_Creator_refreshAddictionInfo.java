package com.bytedance.xbridge.cn.gen;

import X.AbstractC1322050kOm;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public class xbridge3_Creator_refreshAddictionInfo {
    public static IDLXBridgeMethod create() {
        return new AbstractC1322050kOm() { // from class: X.0kOn
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                String sceneType;
                InterfaceC1322070kOo params = (InterfaceC1322070kOo) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (!StringsKt__StringsKt.isBlank(params.getSceneType())) {
                    sceneType = params.getSceneType();
                } else {
                    sceneType = "jsb";
                }
                C1293950jfS.LIZ(sceneType, new ALambdaS912S0100000_28(callback, (CompletionBlock<InterfaceC1322040kOl>) 55), new ALambdaS896S0100000_12(callback, (CompletionBlock<Object>) 203), false);
            }
        };
    }
}
