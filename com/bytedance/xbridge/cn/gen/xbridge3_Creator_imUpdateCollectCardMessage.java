package com.bytedance.xbridge.cn.gen;

import X.C1GR4;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class xbridge3_Creator_imUpdateCollectCardMessage {
    public static final xbridge3_Creator_imUpdateCollectCardMessage INSTANCE = new xbridge3_Creator_imUpdateCollectCardMessage();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new C1GR4() { // from class: X.1GR0
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C1GR2 params = (C1GR2) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                EventBusWrapper.post(new C574100MWv(params.getMsgId(), params.getAweType().intValue(), params.getToStatus().intValue(), params.getUpdateSchema()));
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C1GR3.class);
                ((C1GR3) xBaseModelCreateXModel).setSuccess(Boolean.TRUE);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
