package com.bytedance.xbridge.cn.gen;

import X.AbstractC1491350onq;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_fetch_poi_detail_more_options {
    public static IDLXBridgeMethod create() {
        return new AbstractC1491350onq() { // from class: X.0ono
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1491340onp params = (InterfaceC1491340onp) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String key = params.getPoiDetailPageSessionID();
                Intrinsics.checkNotNullParameter(key, "key");
                List<C0WZ3> list = C1491380ont.LIZIZ.get(key);
                if (list == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "no more options data", null, 4, null);
                    return;
                }
                InterfaceC1491360onr interfaceC1491360onr = (InterfaceC1491360onr) XBridgeKTXKt.createXModel(InterfaceC1491360onr.class);
                interfaceC1491360onr.setMoreOptions(GsonUtil.toJson(list));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1491360onr, null, 2, null);
            }
        };
    }
}
