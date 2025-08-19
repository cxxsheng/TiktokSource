package com.bytedance.xbridge.cn.gen;

import X.AbstractC1496090ovU;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class xbridge3_Creator_closeImHalfScreen {
    public static final xbridge3_Creator_closeImHalfScreen INSTANCE = new xbridge3_Creator_closeImHalfScreen();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC1496090ovU() { // from class: X.0ovS
            public long d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1496050ovQ params = (InterfaceC1496050ovQ) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.d = System.currentTimeMillis();
                params.getType().intValue();
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1496080ovT.class), null, 2, null);
                C553401yz.LIZ(0, this.a, System.currentTimeMillis() - this.d, String.valueOf(params), null, null);
            }
        };
    }
}
