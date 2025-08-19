package com.bytedance.xbridge.cn.gen;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import defpackage.p;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class xbridge3_Creator_getEntCouponInfoData {
    public static IDLXBridgeMethod create() {
        return new p() { // from class: X.0O9R
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C0O9Q params = (C0O9Q) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String productID = params.getProductID();
                params.getCouponScene();
                Object objLJII = C1693260u3V.LIZIZ.LJII(productID);
                if (objLJII == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "no result", null, 4, null);
                    return;
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0O9P.class);
                ((C0O9P) xBaseModelCreateXModel).setCouponData(C01ZO.LIZIZ(FormatExtensionKtKt.toJSONObject(objLJII)));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
