package com.bytedance.xbridge.cn.gen;

import X.AbstractC1829160xah;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class xbridge3_Creator_im_openMemberTagAuthPopup {
    public static IDLXBridgeMethod create() {
        return new AbstractC1829160xah() { // from class: X.0xak
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1829170xai params = (InterfaceC1829170xai) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1838840xqJ.LIZIZ.LJFF().LIZLLL(params.getConversationID(), params.getEnterFrom());
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1829150xag.class), null, 2, null);
                C553401yz.LIZ(1, this.a, System.currentTimeMillis() - jCurrentTimeMillis, String.valueOf(params.toJSON()), null, null);
            }
        };
    }
}
