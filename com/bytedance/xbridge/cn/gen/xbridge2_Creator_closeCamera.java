package com.bytedance.xbridge.cn.gen;

import X.AbstractC1390180mAf;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class xbridge2_Creator_closeCamera {
    public static IDLXBridgeMethod create() {
        return new AbstractC1390180mAf() { // from class: X.0mAe
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContextProviderFactory not found", null, 4, null);
                    return;
                }
                InterfaceC687550QrG interfaceC687550QrG = (InterfaceC687550QrG) contextProviderFactory.provideInstance(InterfaceC687550QrG.class);
                if (interfaceC687550QrG == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "CameraApiComponent not found", null, 4, null);
                } else {
                    interfaceC687550QrG.Kf1(null, true, false);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1390200mAh.class), null, 2, null);
                }
            }
        };
    }
}
