package com.bytedance.xbridge.cn.gen;

import X.AbstractC5612020p;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class xbridge3_Creator_account_login {
    public static IDLXBridgeMethod create() {
        return new AbstractC5612020p() { // from class: X.020s
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext iBDXBridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock completionBlock) throws JSONException {
                InterfaceC5613020q interfaceC5613020q = (InterfaceC5613020q) xBaseParamModel;
                long jCurrentTimeMillis = System.currentTimeMillis();
                InterfaceC5617020u interfaceC5617020u = (InterfaceC5617020u) C5616020t.LIZ.get("account_sdk_login");
                if (interfaceC5617020u == null) {
                    String str = this.a;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(Scene.SCENE_SERVICE, interfaceC5613020q.getScene());
                    C804270Va2.LIZ(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "account login service is null", jCurrentTimeMillis2, null, null, 112);
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "account login service is null", null, 4, null);
                    return;
                }
                interfaceC5613020q.getScene();
                interfaceC5617020u.login();
            }
        };
    }
}
