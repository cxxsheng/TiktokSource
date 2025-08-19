package com.bytedance.xbridge.cn.gen;

import X.AbstractC804460VaL;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class xbridge3_Creator_account_logout {
    public static IDLXBridgeMethod create() {
        return new AbstractC804460VaL() { // from class: X.0VQX
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0, types: [X.0Va0] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext iBDXBridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock completionBlock) {
                final InterfaceC804310Va6 interfaceC804310Va6 = (InterfaceC804310Va6) xBaseParamModel;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call in, params: scene=");
                sb.append(interfaceC804310Va6.getScene());
                C0VYC.LIZLLL("UcUserLogoutMethod", StringBuilderCache.release(sb));
                String scene = interfaceC804310Va6.getScene();
                if (scene == null) {
                    scene = "";
                }
                C0VP6 c0vp6 = new C0VP6(scene);
                c0vp6.LIZ = "h5";
                ((C798740VEv) C798740VEv.LIZ()).LIZIZ(c0vp6, new AbsApiCall<C0VGZ>() { // from class: X.0Va0
                    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                    public final void onResponse(BaseApiResponse baseApiResponse) throws JSONException {
                        String str;
                        String str2;
                        String str3;
                        C0VGZ c0vgz = (C0VGZ) baseApiResponse;
                        InterfaceC804300Va5 interfaceC804300Va5 = (InterfaceC804300Va5) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC804300Va5.class);
                        if (c0vgz != null) {
                            str = c0vgz.LIZLLL;
                        } else {
                            str = null;
                        }
                        interfaceC804300Va5.setType(str);
                        if (c0vgz != null && c0vgz.success && c0vgz.error == 0) {
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, interfaceC804300Va5, null, 2, null);
                            String str4 = this.c.a;
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(Scene.SCENE_SERVICE, interfaceC804310Va6.getScene());
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("type", c0vgz.LIZLLL);
                            C804270Va2.LIZIZ(str4, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), jCurrentTimeMillis2, interfaceC804310Va6.getScene(), null, 96);
                            return;
                        }
                        CompletionBlock completionBlock2 = completionBlock;
                        if (c0vgz == null || (str2 = c0vgz.errorMsg) == null) {
                            str2 = "";
                        }
                        completionBlock2.onFailure(0, str2, interfaceC804300Va5);
                        String str5 = this.c.a;
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (c0vgz == null || (str3 = c0vgz.errorMsg) == null) {
                            str3 = "";
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(Scene.SCENE_SERVICE, interfaceC804310Va6.getScene());
                        C804270Va2.LIZ(str5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3), str3, jCurrentTimeMillis3, interfaceC804310Va6.getScene(), null, 96);
                    }
                });
            }
        };
    }
}
