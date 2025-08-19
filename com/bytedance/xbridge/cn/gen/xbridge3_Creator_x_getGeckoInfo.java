package com.bytedance.xbridge.cn.gen;

import X.AbstractC1499930p1g;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_x_getGeckoInfo {
    public static IDLXBridgeMethod create() {
        return new AbstractC1499930p1g() { // from class: X.0p1k
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1499980p1l params = (InterfaceC1499980p1l) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String channel = params.getChannel();
                String accessKey = params.getAccessKey();
                XBaseRuntime.INSTANCE.getClass();
                if (XBaseRuntime.LIZ().LIZ(accessKey, channel, new C1499960p1j(callback)) == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "getGeckoInfo ability is not implemented", null, 4, null);
                }
            }
        };
    }
}
