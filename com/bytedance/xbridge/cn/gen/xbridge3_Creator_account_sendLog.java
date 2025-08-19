package com.bytedance.xbridge.cn.gen;

import X.AbstractC805340Vbl;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class xbridge3_Creator_account_sendLog {
    public static IDLXBridgeMethod create() {
        return new AbstractC805340Vbl() { // from class: X.0Vbj
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext iBDXBridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock completionBlock) throws JSONException {
                JSONObject jSONObject;
                InterfaceC805330Vbk interfaceC805330Vbk = (InterfaceC805330Vbk) xBaseParamModel;
                long jCurrentTimeMillis = System.currentTimeMillis();
                String eventName = interfaceC805330Vbk.getEventName();
                Map<String, Object> params = interfaceC805330Vbk.getParams();
                if (params != null) {
                    jSONObject = new JSONObject(params);
                } else {
                    jSONObject = null;
                }
                C804750Vao.LIZ(eventName, jSONObject);
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC805350Vbm.class), null, 2, null);
                String str = this.a;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("event", interfaceC805330Vbk.getEventName());
                C804270Va2.LIZIZ(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), null, jCurrentTimeMillis2, null, null, 116);
            }
        };
    }
}
