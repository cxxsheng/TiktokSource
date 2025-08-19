package com.bytedance.xbridge.cn.gen;

import X.C13JA;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class xbridge3_Creator_smart_getNativeSmartFeature {
    public static IDLXBridgeMethod create() {
        return new C13JA() { // from class: X.13J8
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                C13J9 params = (C13J9) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    C19948512ue c19948512ue = new C19948512ue();
                    c19948512ue.LJIIJJI(params.getGroup(), "group");
                    c19948512ue.LJIIJJI(params.getFeatureName(), "featureName");
                    c19948512ue.LJIIJJI(params.getFeatureList(), "featureList");
                    c19948512ue.LJIIJJI(params.getParams(), "params");
                    MLCommonService.Companion.getClass();
                    C03W1.LIZ.getNativeSmartFeature(c19948512ue, new InterfaceC1095640eVb() { // from class: X.13JD
                        @Override // X.InterfaceC1095640eVb
                        public final void LIZ(Map<String, ? extends Object> map) {
                            if (map != null) {
                                C13JC c13jc = (C13JC) XBridgeKTXKt.createXModel(C13JC.class);
                                c13jc.setValue(map.get("value"));
                                if (!map.containsKey("value") || map.size() != 1) {
                                    c13jc.setValueMap(map);
                                }
                                CompletionBlock.DefaultImpls.onSuccess$default(callback, c13jc, null, 2, null);
                                return;
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "group feature is unable", null, 4, null);
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.js.idl4.sma47", "h", "java/lang/Exception", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "SmartGetNativeSmartFeatureMethod";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, message, null, 4, null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("smart.getNativeSmartFeature fail, error:");
                    sb.append(e.getMessage());
                    ALog.i("SmartGetNativeSmartFeatureMethod", StringBuilderCache.release(sb));
                }
            }
        };
    }
}
