package com.bytedance.xbridge.cn.gen;

import X.AbstractC1188910gw2;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class xbridge3_Creator_search_operate_struct {
    public static IDLXBridgeMethod create() {
        return new AbstractC1188910gw2() { // from class: X.0gw3
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1188930gw4 params = (InterfaceC1188930gw4) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String tabType = params.getTabType();
                String path = params.getPath();
                Map<String, Object> params2 = params.getParams();
                String operation = params.getOperation();
                String structIdentifier = params.getStructIdentifier();
                if (tabType == null || tabType.length() == 0 || path == null || path.length() == 0 || operation == null || operation.length() == 0 || structIdentifier == null || structIdentifier.length() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, null, null, 6, null);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (params2 != null) {
                    for (Map.Entry<String, Object> entry : params2.entrySet()) {
                        Object value = entry.getValue();
                        if (value instanceof String) {
                            String key = entry.getKey();
                            Object value2 = entry.getValue();
                            Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.String");
                            linkedHashMap.put(key, value2);
                        } else if (value instanceof Integer) {
                            linkedHashMap.put(entry.getKey(), entry.getValue().toString());
                        } else if (value instanceof Boolean) {
                            linkedHashMap.put(entry.getKey(), entry.getValue().toString());
                        }
                    }
                }
                EventBusWrapper.post(new C1188880gvz(tabType, path, operation, structIdentifier, linkedHashMap, callback));
            }
        };
    }
}
