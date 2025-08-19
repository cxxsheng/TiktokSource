package com.bytedance.xbridge.cn.gen;

import X.AbstractC1496170ovc;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes26.dex */
public class xbridge3_Creator_x_stopGyroscope {
    public static IDLXBridgeMethod create() {
        return new AbstractC1496170ovc() { // from class: X.0ovq
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (bridgeContext.getOwnerActivity() == null) {
                    XBridge.LIZ("XStopGyroscopeMethod: obtaining context, but got a null.");
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context is null!!", null, 4, null);
                } else {
                    C1498650ozc.a.LIZ();
                    callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1496190ove.class)), "stop gyroscope execute success.");
                }
            }
        };
    }
}
