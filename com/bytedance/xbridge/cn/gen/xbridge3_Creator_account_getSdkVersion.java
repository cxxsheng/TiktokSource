package com.bytedance.xbridge.cn.gen;

import X.AbstractC804580VaX;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.huawei.hms.kit.awareness.internal.hmscore.AwarenessInBean;
import com.tt.miniapp.change.DdlTimeType;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class xbridge3_Creator_account_getSdkVersion {
    public static IDLXBridgeMethod create() {
        return new AbstractC804580VaX() { // from class: X.0VaV
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext iBDXBridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock completionBlock) throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                InterfaceC804600VaZ interfaceC804600VaZ = (InterfaceC804600VaZ) C5616020t.LIZ.get("account_sdk_info");
                if (interfaceC804600VaZ == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "account info service is null", null, 4, null);
                    C804270Va2.LIZ(this.a, null, "account info service is null", System.currentTimeMillis() - jCurrentTimeMillis, null, null, 114);
                    return;
                }
                InterfaceC804570VaW interfaceC804570VaW = (InterfaceC804570VaW) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC804570VaW.class);
                interfaceC804600VaZ.getVersionCode();
                interfaceC804570VaW.setVersionCode(601138);
                interfaceC804600VaZ.getVersionName();
                interfaceC804570VaW.setVersionName("0.6.1-alpha.118");
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, interfaceC804570VaW, null, 2, null);
                String str = this.a;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(DdlTimeType.versionCode, interfaceC804570VaW.getVersionCode());
                jSONObject.put(AwarenessInBean.VERSION_NAME, interfaceC804570VaW.getVersionName());
                C804270Va2.LIZIZ(str, null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), jCurrentTimeMillis2, null, null, 114);
            }
        };
    }
}
