package com.bytedance.xbridge.cn.gen;

import X.AbstractC1492440opb;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.dynamic.cklynx.befview.BEFViewController;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_unApplyEffect {
    public static IDLXBridgeMethod create() {
        return new AbstractC1492440opb() { // from class: X.0oqe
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
                InterfaceC697230RGk interfaceC697230RGk = (InterfaceC697230RGk) contextProviderFactory.provideInstance(InterfaceC697230RGk.class);
                if (interfaceC697230RGk == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "StickerApiComponent not found", null, 4, null);
                    return;
                }
                DynamicRecordContext dynamicRecordContext = (DynamicRecordContext) contextProviderFactory.provideInstance(DynamicRecordContext.class);
                if (dynamicRecordContext == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "DynamicRecordContext not found", null, 4, null);
                    return;
                }
                int iLIZIZ = interfaceC697230RGk.De().LIZIZ();
                BEFViewController bEFViewController = (BEFViewController) contextProviderFactory.provideInstance(BEFViewController.class);
                if (bEFViewController != null) {
                    bEFViewController.LIZIZ();
                }
                if (iLIZIZ == 0) {
                    dynamicRecordContext.a = null;
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1492460opd.class), null, 2, null);
                } else {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, String.valueOf(iLIZIZ), null, 4, null);
                }
            }
        };
    }
}
