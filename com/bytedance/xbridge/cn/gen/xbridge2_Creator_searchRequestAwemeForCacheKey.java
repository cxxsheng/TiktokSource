package com.bytedance.xbridge.cn.gen;

import X.AbstractC1219370hjA;
import Y.AContinuationS310S0200000_26;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.lynxpage.FullPageNetwork;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class xbridge2_Creator_searchRequestAwemeForCacheKey {
    public static IDLXBridgeMethod create() {
        return new AbstractC1219370hjA() { // from class: X.0hj8
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                String string;
                InterfaceC1219360hj9 params = (InterfaceC1219360hj9) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    FullPageNetwork.Api api = FullPageNetwork.LIZ;
                    Object obj = params.getParams().get("url");
                    if (obj == null || (string = obj.toString()) == null) {
                        string = "/aweme/v1/multi/aweme/detail/";
                    }
                    HashMap map = new HashMap();
                    for (Map.Entry<String, Object> entry : params.getParams().entrySet()) {
                        if (!Intrinsics.areEqual(entry.getKey(), "url")) {
                            map.put(entry.getKey(), entry.getValue().toString());
                        }
                    }
                    map.put("aweme_ids", params.getIds().toString());
                    FullPageNetwork.LIZ(string, map, MapsKt__MapsKt.emptyMap()).continueWith(new AContinuationS310S0200000_26(callback, params, 0), Task.UI_THREAD_EXECUTOR);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.lyn56.sea300", "h", "java/lang/Exception", ProfileManager.VERSION);
                    C1166420gLl.LIZ(e, this.a);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "request parse error!";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
    }
}
