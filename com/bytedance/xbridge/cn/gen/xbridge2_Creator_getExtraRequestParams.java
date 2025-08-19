package com.bytedance.xbridge.cn.gen;

import X.AbstractC1494400osl;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_getExtraRequestParams {
    public static IDLXBridgeMethod create() {
        return new AbstractC1494400osl() { // from class: X.0osn
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1494440osp params = (InterfaceC1494440osp) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C1491220ond.LIZ()) {
                    AbstractC1494400osl abstractC1494400osl = new AbstractC1494400osl() { // from class: X.0osm
                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
                        public final void handle(InterfaceC1494440osp params2, CompletionBlock<InterfaceC1494430oso> callback2, XBridgePlatformType type2) {
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            Intrinsics.checkNotNullParameter(type2, "type");
                            InterfaceC1494430oso interfaceC1494430oso = (InterfaceC1494430oso) XBridgeKTXKt.createXModel(InterfaceC1494430oso.class);
                            interfaceC1494430oso.setCode(-1);
                            interfaceC1494430oso.setParams_str("");
                            CompletionBlock.DefaultImpls.onSuccess$default(callback2, interfaceC1494430oso, null, 2, null);
                        }
                    };
                    abstractC1494400osl.setProviderFactory(getContextProviderFactory());
                    abstractC1494400osl.handle(params, callback, type);
                } else {
                    C08HP.LIZ("XGetExtraRequestParamsMethod");
                    InterfaceC1494430oso interfaceC1494430oso = (InterfaceC1494430oso) XBridgeKTXKt.createXModel(InterfaceC1494430oso.class);
                    interfaceC1494430oso.setCode(-1);
                    interfaceC1494430oso.setParams_str("");
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1494430oso, null, 2, null);
                }
            }
        };
    }
}
