package com.bytedance.android.shopping.orderlist.common.eventcenter.lynxbridge;

import X.C0E17;
import X.C0E19;
import X.C0E1A;
import X.C0E1F;
import X.C396401Zf;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.adapter.api.browser.IExternalJsBridgeMethodInjectorAdapter;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.shopping.orderlist.common.eventcenter.lynxbridge.BridgetLynxComponent;
import com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS183S1100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class BridgetLynxComponent implements C0E19 {
    public static final /* synthetic */ int LJII = 0;
    public final Context LIZ;
    public final C0E1A LIZJ;
    public IECLiveHybridComponent LIZLLL;
    public boolean LJ;
    public final ViewGroup LIZIZ = null;
    public final Map<String, C0E1F> LJFF = new LinkedHashMap();
    public final Map<String, String> LJI = new LinkedHashMap();

    public final OrderCommonBusinessMonitor LIZIZ() {
        C0E1A c0e1a = this.LIZJ;
        if (c0e1a != null) {
            return c0e1a.Rt();
        }
        return null;
    }

    @Override // X.C0E19
    public final void preload() throws JSONException {
        Lifecycle lifecycle;
        ComponentActivity componentActivity;
        if (this.LIZLLL == null || !this.LJ) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            OrderCommonBusinessMonitor orderCommonBusinessMonitorLIZIZ = LIZIZ();
            IECLiveHybridComponent iECLiveHybridComponent = null;
            if (orderCommonBusinessMonitorLIZIZ != null) {
                orderCommonBusinessMonitorLIZIZ.LIZIZ = System.currentTimeMillis();
                orderCommonBusinessMonitorLIZIZ.LIZJ("load_lynx_bridge_start", null);
            }
            Context context = this.LIZ;
            String lynxBridgeUrl = ECSettingKeys.getEC_ORDER_CONFIG().getLynxBridgeUrl();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("module_param", new JSONObject());
            jSONObject.put("mob_data", new JSONObject());
            Map<String, Object> mapLIZIZ = C396401Zf.LIZIZ(jSONObject);
            ViewGroup frameLayout = this.LIZIZ;
            if (frameLayout == null) {
                frameLayout = new FrameLayout(this.LIZ);
            }
            IECLiveHybridCallback iECLiveHybridCallback = new IECLiveHybridCallback() { // from class: X.0E15
                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final void onFirstScreen(View view) {
                    IECLiveHybridCallback.DefaultImpls.onFirstScreen(this, view);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final void onRuntimeReady(View view) {
                    IECLiveHybridCallback.DefaultImpls.onRuntimeReady(this, view);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final void onLoadSuccess(View lynxView) {
                    Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                    IECLiveHybridCallback.DefaultImpls.onLoadSuccess(this, lynxView);
                    BridgetLynxComponent bridgetLynxComponent = this.a;
                    bridgetLynxComponent.LJ = true;
                    OrderCommonBusinessMonitor orderCommonBusinessMonitorLIZIZ2 = bridgetLynxComponent.LIZIZ();
                    if (orderCommonBusinessMonitorLIZIZ2 != null) {
                        orderCommonBusinessMonitorLIZIZ2.LJI();
                    }
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final void onInnerFallback(int i, String str) {
                    IECLiveHybridCallback.DefaultImpls.onInnerFallback(this, i, str);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final void onPageFinished(View view, String str) {
                    IECLiveHybridCallback.DefaultImpls.onPageFinished(this, view, str);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final void onPageStart(View view, String str) {
                    IECLiveHybridCallback.DefaultImpls.onPageStart(this, view, str);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final boolean onFallback(int i, String str) {
                    return IECLiveHybridCallback.DefaultImpls.onFallback(this, i, str);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final void onTemplateLoaded(View view, boolean z) {
                    IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final void onLoadFailed(View lynxView, String str) {
                    Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                    IECLiveHybridCallback.DefaultImpls.onLoadFailed(this, lynxView, str);
                    OrderCommonBusinessMonitor orderCommonBusinessMonitorLIZIZ2 = this.a.LIZIZ();
                    if (orderCommonBusinessMonitorLIZIZ2 != null) {
                        orderCommonBusinessMonitorLIZIZ2.LJFF(str);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("BridgetLynxComponent-createLiveComponent: onLoadFailed msg:");
                    sb.append(str);
                    OrderCommonErrorMonitorKt.LIZ(null, "LYNX_BRIDGE_ERROR", StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap());
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final void onTemplateLoaded(View view, boolean z, String str) {
                    IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z, str);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final boolean enableInvoke(String str, JSONObject jSONObject2, String str2) {
                    return IECLiveHybridCallback.DefaultImpls.enableInvoke(this, str, jSONObject2, str2);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final void onReceivedError(View view, String str, String str2) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    IECLiveHybridCallback.DefaultImpls.onReceivedError(this, view, str, str2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("BridgetLynxComponent-createLiveComponent: receiveError msg:");
                    sb.append(str2);
                    sb.append("  url:");
                    sb.append(str);
                    OrderCommonErrorMonitorKt.LIZ(null, "LYNX_BRIDGE_ERROR", StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap());
                }
            };
            ECLiveHybridUtil.HybridType hybridType = ECLiveHybridUtil.HybridType.LYNX;
            if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
                lifecycle = componentActivity.getLifecycle();
            } else {
                lifecycle = null;
            }
            IECLiveHybridComponent iECLiveHybridComponentCreateLiveHybridComponent = ECLiveHybridUtil.createLiveHybridComponent(context, lynxBridgeUrl, mapLIZIZ, frameLayout, iECLiveHybridCallback, hybridType, lifecycle, true, false, null, null);
            if (iECLiveHybridComponentCreateLiveHybridComponent != null) {
                iECLiveHybridComponentCreateLiveHybridComponent.registerMethod("sendNativeBridgeCommandResult", new BaseStatefulMethod.Provider() { // from class: X.0E18
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        IExternalJsBridgeMethodInjectorAdapter externalJsBridgeMethodInjectorAdapter;
                        final BridgetLynxComponent bridgetLynxComponent = this.a;
                        bridgetLynxComponent.getClass();
                        IExternalHybridServiceAdapter iExternaHybridService = ((IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class)).getIExternaHybridService();
                        if (iExternaHybridService != null && (externalJsBridgeMethodInjectorAdapter = iExternaHybridService.getExternalJsBridgeMethodInjectorAdapter()) != null) {
                            return externalJsBridgeMethodInjectorAdapter.liveBridgeMethodAdapter(new ECBaseBridgeMethod() { // from class: com.bytedance.android.shopping.orderlist.common.eventcenter.lynxbridge.BridgetLynxComponent$getSendNativeBridgeCommandResultMethod$1
                                public final String a = "sendNativeBridgeCommandResult";

                                @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
                                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                    super.onStateChanged(lifecycleOwner, event);
                                }

                                @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
                                public final String getName() {
                                    return this.a;
                                }

                                @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
                                public final void handle(final JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                                    String strOptString = params.optString("session_id");
                                    JSONObject jSONObjectOptJSONObject = params.optJSONObject("result");
                                    if (jSONObjectOptJSONObject == null) {
                                        jSONObjectOptJSONObject = new JSONObject();
                                    }
                                    final String str = (String) ((LinkedHashMap) bridgetLynxComponent.LJI).get(strOptString);
                                    if (str == null) {
                                        str = "";
                                    }
                                    int iOptInt = jSONObjectOptJSONObject.optInt("code");
                                    Lazy lazy = OrderCommonLog.LIZ;
                                    OrderCommonLog.LIZJ("BridgetLynxComponent", new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.common.eventcenter.lynxbridge.BridgetLynxComponent$getSendNativeBridgeCommandResultMethod$1$handle$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ String invoke() {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("sendNativeBridgeCommandResult bridgeName:");
                                            sb.append(str);
                                            sb.append("  ");
                                            sb.append(params);
                                            return StringBuilderCache.release(sb);
                                        }
                                    });
                                    OrderCommonBusinessMonitor orderCommonBusinessMonitorLIZIZ2 = bridgetLynxComponent.LIZIZ();
                                    if (orderCommonBusinessMonitorLIZIZ2 != null) {
                                        orderCommonBusinessMonitorLIZIZ2.LJIIL(iOptInt, str);
                                    }
                                    if (iOptInt != 1) {
                                        StringBuilder sb = new StringBuilder();
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("BridgetLynxComponent-sendNativeBridgeCommandResult: bridgeName:");
                                        sb2.append(str);
                                        sb2.append("  ");
                                        sb.append(StringBuilderCache.release(sb2));
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(params);
                                        sb3.append(' ');
                                        sb.append(StringBuilderCache.release(sb3));
                                        String string = sb.toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        OrderCommonErrorMonitorKt.LIZ(null, "LYNX_BRIDGE_ERROR", string, MapsKt__MapsKt.emptyMap());
                                    }
                                    C0E1F c0e1f = (C0E1F) ((LinkedHashMap) bridgetLynxComponent.LJFF).get(strOptString);
                                    if (c0e1f != null) {
                                        c0e1f.onResult(jSONObjectOptJSONObject);
                                    }
                                    bridgetLynxComponent.LJFF.remove(strOptString);
                                    bridgetLynxComponent.LJI.remove(strOptString);
                                }
                            });
                        }
                        return null;
                    }
                });
                iECLiveHybridComponent = iECLiveHybridComponentCreateLiveHybridComponent;
            }
            this.LIZLLL = iECLiveHybridComponent;
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("BridgetLynxComponent", new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.common.eventcenter.lynxbridge.BridgetLynxComponent.preload.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preload createLiveComponent duration:");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    return StringBuilderCache.release(sb);
                }
            });
        }
    }

    public BridgetLynxComponent(Context context, C0E1A c0e1a) {
        this.LIZ = context;
        this.LIZJ = c0e1a;
    }

    @Override // X.C0E19
    public final void LIZ(String bridgeName, JSONObject bridgeParams, C0E17 c0e17) throws JSONException {
        Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
        Intrinsics.checkNotNullParameter(bridgeParams, "bridgeParams");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("BridgetLynxComponent", new ALambdaS183S1100000_7(bridgeName, bridgeParams, 17));
        if (this.LIZLLL == null) {
            OrderCommonLog.LIZJ("BridgetLynxComponent", AFLambdaS303S0000000_7.get$arr$(482));
            preload();
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (c0e17 != null) {
            this.LJFF.put(string, c0e17);
        }
        this.LJI.put(string, bridgeName);
        OrderCommonBusinessMonitor orderCommonBusinessMonitorLIZIZ = LIZIZ();
        if (orderCommonBusinessMonitorLIZIZ != null) {
            orderCommonBusinessMonitorLIZIZ.LJIILIIL(bridgeName);
        }
        IECLiveHybridComponent iECLiveHybridComponent = this.LIZLLL;
        if (iECLiveHybridComponent != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("session_id", string);
            jSONObject.put("bridge_name", bridgeName);
            jSONObject.put("bridge_params", bridgeParams);
            iECLiveHybridComponent.sendJsEvent("repeatNativeBridgeCommand", jSONObject);
        }
    }
}
