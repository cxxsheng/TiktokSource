package com.bytedance.xbridge.cn.gen;

import X.AbstractC1219480hjL;
import Y.AContinuationS31S1300000_26;
import bolts.Task;
import com.bytedance.android.lotus.network.LotusApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.agilelogger.ALog;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class xbridge3_Creator_requestMixRenderVideoForCacheKey {
    public static IDLXBridgeMethod create() {
        return new AbstractC1219480hjL() { // from class: X.0hjJ
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                String string;
                Object obj;
                InterfaceC1219470hjK params = (InterfaceC1219470hjK) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String strLIZ = C1219520hjP.LIZ(params.getCacheKey(), params.getContainerId());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request_method handle ");
                sb.append(strLIZ);
                ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb));
                try {
                    String str = LotusApi.LIZ;
                    Map<String, Object> params2 = params.getParams();
                    if (params2 == null || (obj = params2.get("url")) == null || (string = obj.toString()) == null) {
                        string = "/aweme/v1/multi/aweme/detail/";
                    }
                    HashMap map = new HashMap();
                    Map<String, Object> params3 = params.getParams();
                    if (params3 != null) {
                        for (Map.Entry<String, Object> entry : params3.entrySet()) {
                            if (!Intrinsics.areEqual(entry.getKey(), "url")) {
                                map.put(entry.getKey(), entry.getValue().toString());
                            }
                        }
                    }
                    map.put("aweme_ids", params.getIds().toString());
                    LotusApi.LIZ(string, map, MapsKt__MapsKt.emptyMap()).continueWith(new AContinuationS31S1300000_26(callback, this, params, strLIZ, 0), Task.UI_THREAD_EXECUTOR);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.lot3.br.req14", "h", "java/lang/Exception", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "request aweme list fail";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("request_method request fail ");
                    sb2.append(strLIZ);
                    ALog.e("MixRenderVideoPlugin", StringBuilderCache.release(sb2), e);
                }
            }
        };
    }
}
