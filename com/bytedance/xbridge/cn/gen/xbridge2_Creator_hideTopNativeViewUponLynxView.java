package com.bytedance.xbridge.cn.gen;

import X.AbstractC1124090fFU;
import android.view.View;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_hideTopNativeViewUponLynxView {
    public static IDLXBridgeMethod create() {
        return new AbstractC1124090fFU() { // from class: X.0fFV
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory != null && contextProviderFactory.provideInstance(View.class) != null) {
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1124120fFX.class), null, 2, null);
                } else {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "View not found", null, 4, null);
                }
            }
        };
    }
}
