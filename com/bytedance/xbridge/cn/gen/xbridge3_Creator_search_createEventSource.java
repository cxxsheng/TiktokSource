package com.bytedance.xbridge.cn.gen;

import X.AbstractC1185160gpz;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.sse.SseNetworkManager;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class xbridge3_Creator_search_createEventSource {
    public static IDLXBridgeMethod create() {
        return new AbstractC1185160gpz() { // from class: X.0gq2
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                DynamicCardContext dynamicCardContext;
                Context context;
                ComponentActivity componentActivity;
                InterfaceC889010YnQ interfaceC889010YnQ;
                InterfaceC1185180gq1 params = (InterfaceC1185180gq1) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                final AnnieXLynxView annieXLynxViewLIZLLL = null;
                if (contextProviderFactory != null) {
                    dynamicCardContext = (DynamicCardContext) contextProviderFactory.provideInstance(DynamicCardContext.class);
                    if (dynamicCardContext != null && (interfaceC889010YnQ = dynamicCardContext.o) != null) {
                        annieXLynxViewLIZLLL = interfaceC889010YnQ.LIZLLL();
                    }
                    context = dynamicCardContext.a;
                    if (!(context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
                        new SseNetworkManager(componentActivity, new C1189940gxh(params.getPath(), params.getHost(), 0L, 12)).LIZJ(MapsKt__MapsKt.toMutableMap(params.getParams()), new InterfaceC1219890hk0() { // from class: X.0gpx
                            @Override // X.InterfaceC1219890hk0
                            public final void onStart(String clientRequestId) {
                                Intrinsics.checkNotNullParameter(clientRequestId, "clientRequestId");
                            }

                            @Override // X.InterfaceC1219890hk0
                            public final void LLJJJ(String clientRequestId) {
                                Intrinsics.checkNotNullParameter(clientRequestId, "clientRequestId");
                                CompletionBlock<InterfaceC1185150gpy> completionBlock = callback;
                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1185150gpy.class));
                                ((InterfaceC1185150gpy) xBaseModelCreateXModel).setId(clientRequestId);
                                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                            }

                            @Override // X.InterfaceC1219890hk0
                            public final void onFinish(String clientRequestId) throws JSONException {
                                Intrinsics.checkNotNullParameter(clientRequestId, "clientRequestId");
                                AnnieXLynxView annieXLynxView = annieXLynxViewLIZLLL;
                                if (annieXLynxView != null) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("event", "done");
                                    jSONObject.put("id", clientRequestId);
                                    annieXLynxView.sendEvent("eventSourceReceived", jSONObject, true);
                                }
                            }

                            @Override // X.InterfaceC1219890hk0
                            public final void onError(String clientRequestId, String reason, Throwable th) throws JSONException {
                                Intrinsics.checkNotNullParameter(clientRequestId, "clientRequestId");
                                Intrinsics.checkNotNullParameter(reason, "reason");
                                AnnieXLynxView annieXLynxView = annieXLynxViewLIZLLL;
                                if (annieXLynxView != null) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("event", "error");
                                    jSONObject.put("id", clientRequestId);
                                    SearchResultShowEvent searchResultShowEvent = new SearchResultShowEvent(new C1183050gma(jSONObject.hashCode()));
                                    SearchResultShowEvent.LJJ(searchResultShowEvent, th, null);
                                    JSONObject jSONObject2 = new JSONObject();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(reason);
                                    sb.append('_');
                                    sb.append(searchResultShowEvent.LJJLIIIJJI);
                                    jSONObject2.put("errorStatus", StringBuilderCache.release(sb));
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(searchResultShowEvent.LJJLIIIJL);
                                    sb2.append('_');
                                    sb2.append(searchResultShowEvent.LJJLIIIJLJLI);
                                    jSONObject2.put("errorCode", StringBuilderCache.release(sb2));
                                    jSONObject.put("data", jSONObject2);
                                    annieXLynxView.sendEvent("eventSourceReceived", jSONObject, true);
                                }
                            }

                            @Override // X.InterfaceC1219890hk0
                            public final void LIZ(long j, Object obj, long j2, String clientRequestId) throws JSONException {
                                Intrinsics.checkNotNullParameter(clientRequestId, "clientRequestId");
                                AnnieXLynxView annieXLynxView = annieXLynxViewLIZLLL;
                                if (annieXLynxView != null) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("event", "message");
                                    jSONObject.put("id", clientRequestId);
                                    SearchJson.LIZ.getClass();
                                    jSONObject.put("data", SearchJson.LIZ(null, obj));
                                    annieXLynxView.sendEvent("eventSourceReceived", jSONObject, true);
                                }
                            }
                        });
                        return;
                    }
                }
                dynamicCardContext = null;
                if (dynamicCardContext != null) {
                    context = dynamicCardContext.a;
                } else {
                    context = null;
                }
                if (!(context instanceof FragmentActivity)) {
                }
            }
        };
    }
}
