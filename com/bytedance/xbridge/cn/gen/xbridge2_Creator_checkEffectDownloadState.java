package com.bytedance.xbridge.cn.gen;

import X.AbstractC1388820m8T;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class xbridge2_Creator_checkEffectDownloadState {
    public static IDLXBridgeMethod create() {
        return new AbstractC1388820m8T() { // from class: X.0m8S
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                int i;
                InterfaceC1388830m8U params = (InterfaceC1388830m8U) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContextProviderFactory not found", null, 4, null);
                    return;
                }
                C0GU1 c0gu1 = (C0GU1) contextProviderFactory.provideInstance(C0GU1.class);
                if (c0gu1 == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "IEffectPlatform not found", null, 4, null);
                    return;
                }
                DynamicRecordContext dynamicRecordContext = (DynamicRecordContext) contextProviderFactory.provideInstance(DynamicRecordContext.class);
                if (dynamicRecordContext == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "DynamicRecordContext not found", null, 4, null);
                    return;
                }
                Effect effectLIZ = dynamicRecordContext.g.LIZ(params.getEffectID());
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1388850m8W.class);
                InterfaceC1388850m8W interfaceC1388850m8W = (InterfaceC1388850m8W) xBaseModelCreateXModel;
                if (effectLIZ == null) {
                    i = 0;
                } else if (c0gu1.LJIJI(effectLIZ)) {
                    i = 1;
                } else if (c0gu1.LJJIIJ(effectLIZ)) {
                    i = 2;
                } else {
                    i = 0;
                }
                interfaceC1388850m8W.setState(i);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
