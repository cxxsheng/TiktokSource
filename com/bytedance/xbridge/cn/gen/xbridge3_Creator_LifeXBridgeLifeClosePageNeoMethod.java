package com.bytedance.xbridge.cn.gen;

import X.AbstractC517290KAi;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_LifeXBridgeLifeClosePageNeoMethod {
    public static IDLXBridgeMethod create() {
        return new AbstractC517290KAi() { // from class: X.0KAh
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                XBaseResultModel xBaseResultModel = (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC517310KAk.class);
                IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                if (iPoiServiceLLJJJJLIIL != null) {
                    iPoiServiceLLJJJJLIIL.LJI(true);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, xBaseResultModel, null, 2, null);
            }
        };
    }
}
