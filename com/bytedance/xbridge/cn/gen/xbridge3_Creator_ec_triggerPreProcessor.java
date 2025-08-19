package com.bytedance.xbridge.cn.gen;

import X.AbstractC614070Nw2;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class xbridge3_Creator_ec_triggerPreProcessor {
    public static IDLXBridgeMethod create() {
        return new AbstractC614070Nw2() { // from class: X.0Nw1
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Integer num;
                int iIntValue;
                String str;
                String str2;
                InterfaceC614080Nw3 params = (InterfaceC614080Nw3) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Number optimization = params.getOptimization();
                if (optimization instanceof Integer) {
                    num = (Integer) optimization;
                } else {
                    num = null;
                }
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                Map<String, Object> data = params.getData();
                Object obj = data.get("template_url");
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                Object obj2 = data.get("na_prefetch_cert");
                if (obj2 instanceof String) {
                    str2 = (String) obj2;
                } else {
                    str2 = null;
                }
                C613920Nvn c613920Nvn = new C613920Nvn(iIntValue);
                c613920Nvn.LIZIZ = str;
                c613920Nvn.LIZJ = str2;
                Integer numLIZIZ = c613920Nvn.LIZIZ();
                if (numLIZIZ != null && numLIZIZ.intValue() == -100) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "url is empty", null, 4, null);
                    return;
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC614090Nw4.class);
                InterfaceC614090Nw4 interfaceC614090Nw4 = (InterfaceC614090Nw4) xBaseModelCreateXModel;
                if (numLIZIZ != null && numLIZIZ.intValue() > 0) {
                    interfaceC614090Nw4.setSubCode(Integer.valueOf(numLIZIZ.intValue()));
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
