package com.bytedance.xbridge.cn.gen;

import X.AbstractC804480VaN;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class xbridge3_Creator_account_getVerifyDecision {
    public static IDLXBridgeMethod create() {
        return new AbstractC804480VaN() { // from class: X.0VaC
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext iBDXBridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock completionBlock) {
                int iIntValue;
                JSONObject jSONObject;
                Number afid = ((InterfaceC804390VaE) xBaseParamModel).getAfid();
                if (afid != null) {
                    iIntValue = afid.intValue();
                } else {
                    iIntValue = 0;
                }
                C803570VXk c803570VXkLIZJ = C803570VXk.LIZJ();
                c803570VXkLIZJ.getClass();
                C803580VXl.LIZIZ("TwiceVerifyManager", "getDecision");
                C803590VXm c803590VXmLIZIZ = c803570VXkLIZJ.LIZIZ(iIntValue);
                if (c803590VXmLIZIZ != null && (jSONObject = c803590VXmLIZIZ.LIZJ) != null) {
                    try {
                        Map<String, Object> mapJsonToMap = ConvertUtils.INSTANCE.jsonToMap(jSONObject);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, Object> entry : mapJsonToMap.entrySet()) {
                            if (entry.getValue() != null) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC804380VaD.class);
                        ((InterfaceC804380VaD) xBaseModelCreateModel).setVerifyDecision(linkedHashMap);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (InterfaceC804380VaD) xBaseModelCreateModel, null, 2, null);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.ac.twi1.js.acc37", "h", "java/lang/Exception", ProfileManager.VERSION);
                        C803580VXl.LIZJ(5, "AccountGetVerifyDecisionMethod", "", e);
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "crash while parsing decisions", null, 4, null);
                        return;
                    }
                }
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "decision is null, or not in twice verify flow", null, 4, null);
            }
        };
    }
}
