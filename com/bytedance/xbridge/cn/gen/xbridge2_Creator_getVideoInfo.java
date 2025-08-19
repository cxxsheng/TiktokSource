package com.bytedance.xbridge.cn.gen;

import X.AbstractC1504480p91;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_getVideoInfo {
    public static IDLXBridgeMethod create() {
        return new AbstractC1504480p91() { // from class: X.0p93
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1504510p94 params = (InterfaceC1504510p94) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1504490p92.class);
                InterfaceC1504520p95 interfaceC1504520p95 = (InterfaceC1504520p95) XBridgeKTXKt.createXModel(InterfaceC1504520p95.class);
                interfaceC1504520p95.setUrl(params.getVideoID());
                ((InterfaceC1504490p92) xBaseModelCreateXModel).setVideoInfo(interfaceC1504520p95);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
