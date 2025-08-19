package com.bytedance.xbridge.cn.gen;

import X.AbstractC1497950oyU;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes26.dex */
public class xbridge3_Creator_leadsStoreGeneralMethod {
    public static IDLXBridgeMethod create() {
        return new AbstractC1497950oyU() { // from class: X.0oyT
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1329410kae interfaceC1329410kae;
                InterfaceC1497960oyV params = (InterfaceC1497960oyV) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                if (contextProviderFactory != null && (interfaceC1329410kae = (InterfaceC1329410kae) contextProviderFactory.provideInstance(InterfaceC1329410kae.class)) != null) {
                    String actionName = params.getActionName();
                    params.getParams();
                    interfaceC1329410kae.LIZ(actionName);
                    callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1497970oyW.class)), "");
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "", null, 4, null);
            }
        };
    }
}
