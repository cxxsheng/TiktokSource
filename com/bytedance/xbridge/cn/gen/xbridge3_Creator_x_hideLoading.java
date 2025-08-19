package com.bytedance.xbridge.cn.gen;

import X.AbstractC1496160ovb;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.container.AnnieXContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes26.dex */
public class xbridge3_Creator_x_hideLoading {
    public static IDLXBridgeMethod create() {
        return new AbstractC1496160ovb() { // from class: X.0owC
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                return false;
            }

            {
                C1505900pBJ.LIZ(C1496530owC.class, new C1505910pBK(InterfaceC818570Vx6.class, InterfaceC818580Vx7.class));
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Boolean boolHideLoading;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                IContainer iContainerLJ = C1534960pwB.LJ(bridgeContext);
                if (iContainerLJ != null) {
                    iContainerLJ.hideLoading();
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC818580Vx7.class), null, 2, null);
                    return;
                }
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                if (contextProviderFactory != null) {
                    IContainer iContainer = (IContainer) contextProviderFactory.provideInstance(IContainer.class);
                    if ((iContainer instanceof AnnieXContainer) && iContainer != null) {
                        iContainer.hideLoading();
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC818580Vx7.class), null, 2, null);
                        return;
                    }
                }
                IHostStyleUIDepend iHostStyleUIDependLJII = C0KVJ.LJII(bridgeContext);
                if (iHostStyleUIDependLJII != null && (boolHideLoading = iHostStyleUIDependLJII.hideLoading(bridgeContext)) != null) {
                    boolHideLoading.booleanValue();
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC818580Vx7.class)), null, 2, null);
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
            }
        };
    }
}
