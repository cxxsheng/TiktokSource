package com.bytedance.xbridge.cn.gen;

import X.AbstractC1389310m9G;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import com.ss.android.ugc.dynamic.ui.PublishState;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class xbridge2_Creator_checkPublishState {
    public static IDLXBridgeMethod create() {
        return new AbstractC1389310m9G() { // from class: X.0m9I
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                int i;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContextProviderFactory not found", null, 4, null);
                    return;
                }
                DynamicRecordContext dynamicRecordContext = (DynamicRecordContext) contextProviderFactory.provideInstance(DynamicRecordContext.class);
                if (dynamicRecordContext == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "DynamicRecordContext not found", null, 4, null);
                    return;
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1389320m9H.class);
                InterfaceC1389320m9H interfaceC1389320m9H = (InterfaceC1389320m9H) xBaseModelCreateXModel;
                PublishState publishState = dynamicRecordContext.o;
                if (Intrinsics.areEqual(publishState, PublishState.Start.a)) {
                    i = 1;
                } else if (Intrinsics.areEqual(publishState, PublishState.Success.a)) {
                    i = 2;
                } else if (Intrinsics.areEqual(publishState, PublishState.Failure.a)) {
                    i = 3;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC1389320m9H.setPublishState(Integer.valueOf(i));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
