package com.bytedance.xbridge.cn.gen;

import X.AbstractC1123080fDr;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_studio_core_closeRecorder {
    public static IDLXBridgeMethod create() {
        return new AbstractC1123080fDr() { // from class: X.0fDu
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1123120fDv interfaceC1123120fDv;
                InterfaceC1123090fDs params = (InterfaceC1123090fDs) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory != null && (interfaceC1123120fDv = (InterfaceC1123120fDv) contextProviderFactory.provideInstance(InterfaceC1123120fDv.class)) != null) {
                    params.getParams();
                    interfaceC1123120fDv.LIZ();
                }
            }
        };
    }
}
