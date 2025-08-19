package com.bytedance.xbridge.cn.gen;

import X.AbstractC804470VaM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class xbridge3_Creator_account_verify {
    public static IDLXBridgeMethod create() {
        return new AbstractC804470VaM() { // from class: X.0VaF
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext iBDXBridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock completionBlock) {
                try {
                    if (!C803570VXk.LIZJ().LJII(new JSONObject(((InterfaceC804410VaG) xBaseParamModel).getVerifyDecision()), new C06SW() { // from class: X.0VaH
                        @Override // X.C06SW
                        public final void onFail() {
                            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "twice verify fail", null, 4, null);
                        }

                        @Override // X.C06SW
                        public final void LIZ(String str, String str2, Map<String, String> map, Map<String, Object> map2) {
                            CompletionBlock completionBlock2 = completionBlock;
                            XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC804430VaI.class);
                            InterfaceC804430VaI interfaceC804430VaI = (InterfaceC804430VaI) xBaseModelCreateModel;
                            interfaceC804430VaI.setVerifyWay(str);
                            interfaceC804430VaI.setVerifyTicket(str2);
                            interfaceC804430VaI.setBizParams(map);
                            interfaceC804430VaI.setVerifyExtraParams(map2);
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
                        }
                    })) {
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "start twice verify fail", null, 4, null);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.ac.twi1.js.acc20", "h", "java/lang/Exception", ProfileManager.VERSION);
                    C803580VXl.LIZJ(5, "AccountVerifyMethod", "", e);
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "decision is null or transform fail", null, 4, null);
                }
            }
        };
    }
}
