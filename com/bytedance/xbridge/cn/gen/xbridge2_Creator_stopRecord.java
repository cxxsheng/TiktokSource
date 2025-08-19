package com.bytedance.xbridge.cn.gen;

import X.AbstractC1495260ou9;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_stopRecord {
    public static IDLXBridgeMethod create() {
        return new AbstractC1495260ou9() { // from class: X.0ou7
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
                InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) contextProviderFactory.provideInstance(InterfaceC692890Qzs.class);
                if (interfaceC692890Qzs == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "RecordControlApi not found", null, 4, null);
                } else {
                    interfaceC692890Qzs.a81(new C0R50("StopRecordBridge"));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1495250ou8.class), null, 2, null);
                }
            }
        };
    }
}
