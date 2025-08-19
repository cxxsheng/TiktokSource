package com.bytedance.xbridge.cn.gen;

import X.AbstractC553601z1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.auth.SecurityContextUtils;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.search.ai.commonbiz.performance.prefetch.SearchAiFeedPrefetchCore;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bridge.idl_bridges.GetPrefetchDataMethod$handle$1;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes5.dex */
public class xbridge3_Creator_search_getPrefetchData {
    public static IDLXBridgeMethod create() {
        return new AbstractC553601z1() { // from class: X.0KUZ
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                String str;
                SearchAiFeedPrefetchCore searchAiFeedPrefetchCore;
                InterfaceC553801z3 params = (InterfaceC553801z3) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    String path = params.getPath();
                    Map<String, Object> requestParams = params.getRequestParams();
                    Object obj = requestParams.get("gid");
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    List<String> list = SecurityContextUtils.LIZ;
                    String strLIZLLL = SecurityContextUtils.LIZLLL(bridgeContext);
                    if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                        InterfaceC1197080h9D interfaceC1197080h9DLIZ = C1197070h9C.LIZ(path, str);
                        if ((interfaceC1197080h9DLIZ instanceof SearchAiFeedPrefetchCore) && (searchAiFeedPrefetchCore = (SearchAiFeedPrefetchCore) interfaceC1197080h9DLIZ) != null) {
                            C535030Krq<T> c535030Krq = searchAiFeedPrefetchCore.LIZIZ;
                            try {
                                InterfaceC535040Krr<String> interfaceC535040Krr = new InterfaceC535040Krr<String>() { // from class: X.0KKj
                                    @Override // X.InterfaceC535040Krr
                                    public final void onError(Exception e) {
                                        Intrinsics.checkNotNullParameter(e, "e");
                                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "SearchStreamModelCallback onError", null, 4, null);
                                    }

                                    @Override // X.InterfaceC535040Krr
                                    public void onEvent(String str2, String str3, String str4) {
                                        CompletionBlock<Object> completionBlock = callback;
                                        getClass();
                                        completionBlock.onSuccess(new C0K76(str4), "prefetch request data.");
                                    }
                                };
                                c535030Krq.getClass();
                                c535030Krq.LIZ.add(interfaceC535040Krr);
                                T t2 = c535030Krq.LIZIZ;
                                if (t2 != 0) {
                                    interfaceC535040Krr.onEvent(null, null, t2);
                                    return;
                                }
                                return;
                            } catch (Exception e) {
                                e = e;
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.br.id.GetPrefetchDataMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
                                CachalotALog.LIZJ("getPrefetchData", "", e);
                                String message = e.getMessage();
                                if (message == null) {
                                    message = "exception occur";
                                }
                                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                                return;
                            }
                        }
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new GetPrefetchDataMethod$handle$1(callback, this, path, requestParams, "x-security-argus", strLIZLLL, null), 3, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "gid is null", null, 4, null);
                } catch (Exception e2) {
                    e = e2;
                }
            }
        };
    }
}
