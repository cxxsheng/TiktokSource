package com.bytedance.xbridge.cn.gen;

import X.AbstractC805110VbO;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class xbridge3_Creator_account_onUserInfoChanged {
    public static IDLXBridgeMethod create() {
        return new AbstractC805110VbO() { // from class: X.0VbP
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext iBDXBridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock completionBlock) {
                final InterfaceC805130VbQ interfaceC805130VbQ = (InterfaceC805130VbQ) xBaseParamModel;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                C0VP0.LIZ().LJIILL(interfaceC805130VbQ.getScene(), new C0VGQ() { // from class: X.0VbN
                    @Override // X.AbstractC795540V2n
                    public final void LJFF(BaseApiResponse baseApiResponse) throws JSONException {
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC805140VbR.class), null, 2, null);
                        String str = this.c.a;
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(Scene.SCENE_SERVICE, interfaceC805130VbQ.getScene());
                        C804270Va2.LIZIZ(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null, jCurrentTimeMillis2, null, null, 116);
                    }

                    @Override // X.AbstractC795540V2n
                    public final void LIZLLL(BaseApiResponse baseApiResponse, int i) throws JSONException {
                        String str;
                        String str2;
                        CompletionBlock completionBlock2 = completionBlock;
                        if (baseApiResponse == null || (str = baseApiResponse.errorMsg) == null) {
                            str = "";
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, str, null, 4, null);
                        String str3 = this.c.a;
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (baseApiResponse == null || (str2 = baseApiResponse.errorMsg) == null) {
                            str2 = "";
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(Scene.SCENE_SERVICE, interfaceC805130VbQ.getScene());
                        C804270Va2.LIZ(str3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), str2, jCurrentTimeMillis2, null, null, 112);
                    }
                });
            }
        };
    }
}
