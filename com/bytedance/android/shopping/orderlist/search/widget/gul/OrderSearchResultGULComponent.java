package com.bytedance.android.shopping.orderlist.search.widget.gul;

import X.C0E05;
import X.C0E1C;
import X.C332270Cta;
import X.C361680Dzv;
import X.C396401Zf;
import X.C5804027z;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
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
import com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultActivity;
import com.bytedance.android.shopping.orderlist.search.starter.OrderSearchResultParams;
import com.bytedance.android.shopping.orderlist.search.viewmodel.OrderSearchResultViewModel;
import com.bytedance.android.shopping.orderlist.search.widget.gul.OrderSearchResultGULComponent;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS44S0000100_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class OrderSearchResultGULComponent implements C0E1C {
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public IECLiveHybridComponent LIZJ;
    public Function0<Unit> LIZLLL;

    public final OrderCommonBusinessMonitor LIZJ() {
        OrderSearchResultActivity orderSearchResultActivity;
        C0E05 c0e05;
        C332270Cta c332270Cta = C332270Cta.LIZ;
        Context context = this.LIZ;
        c332270Cta.getClass();
        Activity activityLIZ = C332270Cta.LIZ(context);
        if (!(activityLIZ instanceof OrderSearchResultActivity) || (orderSearchResultActivity = (OrderSearchResultActivity) activityLIZ) == null || (c0e05 = orderSearchResultActivity.s) == null) {
            return null;
        }
        return c0e05.LIZJ;
    }

    @Override // X.C0E1C
    public final void release() {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultGULComponent", AFLambdaS303S0000000_7.get$arr$(643));
        IECLiveHybridComponent iECLiveHybridComponent = this.LIZJ;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.release();
        }
    }

    public final String LIZIZ() {
        String orderSearchGULUrl;
        OrderSearchResultActivity orderSearchResultActivity;
        OrderSearchResultViewModel orderSearchResultViewModelJ4;
        C361680Dzv c361680Dzv;
        OrderSearchResultParams orderSearchResultParams;
        Map<String, String> schemaParamsMap = null;
        if (StringsKt__StringsKt.contains$default((CharSequence) ECSettingKeys.getEC_ORDER_CONFIG().getOrderSearchGULUrl(), (CharSequence) "url=", false, 2, (Object) null)) {
            orderSearchGULUrl = ECSettingKeys.getEC_ORDER_CONFIG().getOrderSearchGULUrl();
        } else {
            orderSearchGULUrl = "sslocal://webcast_webview?type=fullscreen&url=https%3A%2F%2Fffh.jinritemai.com%2Fforest%2Frender%2Ffe%2Ftemplate%2Fchannel%2Fecommerce_orders_yata%2Fhtml%2Fsearch_gyl.html%3F__pia_manifest__%3D%257B%2522page_name%2522%253A%2522search_gyl%2522%252C%2522public_path%2522%253A%2522https%253A%252F%252Flf-webcast-sourcecdn-tos.bytegecko.com%252Fobj%252Fbyte-gurd-source%252F10181%252Fgecko%252Fresource%252Fecommerce_orders_yata%252F%2522%257D&disable_host_jsb_method=1&disable_thread_spread=1&warmup_pia_worker=1&loader_name=forest&hide_nav_bar=1&status_bar_color=black&trans_status_bar=1&web_bg_color=%23FFFFFF&disable_input_scroll=1&use_pia=1&use_wk_falcon=1";
        }
        Uri.Builder builderBuildUpon = Uri.parse(Uri.parse(orderSearchGULUrl).getQueryParameter("url")).buildUpon();
        C332270Cta c332270Cta = C332270Cta.LIZ;
        Context context = this.LIZ;
        c332270Cta.getClass();
        Activity activityLIZ = C332270Cta.LIZ(context);
        if ((activityLIZ instanceof OrderSearchResultActivity) && (orderSearchResultActivity = (OrderSearchResultActivity) activityLIZ) != null && (orderSearchResultViewModelJ4 = orderSearchResultActivity.j4()) != null && (c361680Dzv = orderSearchResultViewModelJ4.b) != null && (orderSearchResultParams = c361680Dzv.LJ) != null) {
            schemaParamsMap = orderSearchResultParams.getSchemaParamsMap();
        }
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf("technology");
        if (schemaParamsMap != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : schemaParamsMap.entrySet()) {
                if (!listListOf.contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Uri uri = Uri.parse(orderSearchGULUrl);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        String string2 = C5804027z.LIZJ(uri, "url", string).buildUpon().build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultGULComponent", new ALambdaS105S1000000_7(string2, 73));
        return string2;
    }

    @Override // X.C0E1C
    public final void LIZ(Function0<Unit> function0) throws JSONException {
        Lifecycle lifecycle;
        ComponentActivity componentActivity;
        OrderCommonBusinessMonitor orderCommonBusinessMonitorLIZJ = LIZJ();
        IECLiveHybridComponent iECLiveHybridComponent = null;
        if (orderCommonBusinessMonitorLIZJ != null) {
            orderCommonBusinessMonitorLIZJ.LIZLLL = System.currentTimeMillis();
            orderCommonBusinessMonitorLIZJ.LIZJ("load_gul_start", null);
        }
        this.LIZLLL = function0;
        if (this.LIZJ == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ViewGroup viewGroup = this.LIZIZ;
            ECLiveHybridUtil eCLiveHybridUtil = ECLiveHybridUtil.INSTANCE;
            Context context = this.LIZ;
            ECLiveHybridUtil.HybridType hybridType = ECLiveHybridUtil.HybridType.WEB;
            String strLIZIZ = LIZIZ();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("module_param", new JSONObject());
            jSONObject.put("mob_data", new JSONObject());
            Map<String, Object> mapLIZIZ = C396401Zf.LIZIZ(jSONObject);
            IECLiveHybridCallback iECLiveHybridCallback = new IECLiveHybridCallback() { // from class: X.0E0Y
                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final void onFirstScreen(View view) {
                    IECLiveHybridCallback.DefaultImpls.onFirstScreen(this, view);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final void onLoadSuccess(View view) {
                    IECLiveHybridCallback.DefaultImpls.onLoadSuccess(this, view);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final void onRuntimeReady(View view) {
                    IECLiveHybridCallback.DefaultImpls.onRuntimeReady(this, view);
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
                    OrderSearchResultActivity orderSearchResultActivity;
                    OrderSearchResultViewModel orderSearchResultViewModelJ4;
                    Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                    IECLiveHybridCallback.DefaultImpls.onLoadFailed(this, lynxView, str);
                    C332270Cta c332270Cta = C332270Cta.LIZ;
                    Context context2 = this.a.LIZ;
                    c332270Cta.getClass();
                    Activity activityLIZ = C332270Cta.LIZ(context2);
                    C359640Dwd c359640Dwd = null;
                    if ((activityLIZ instanceof OrderSearchResultActivity) && (orderSearchResultActivity = (OrderSearchResultActivity) activityLIZ) != null && (orderSearchResultViewModelJ4 = orderSearchResultActivity.j4()) != null) {
                        c359640Dwd = orderSearchResultViewModelJ4.d;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("OrderSearchResultGULComponent-createLiveComponent: onLoadFailed msg:");
                    sb.append(str);
                    OrderCommonErrorMonitorKt.LIZ(c359640Dwd, "H5_GUL_ERROR", StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap());
                    OrderCommonBusinessMonitor orderCommonBusinessMonitorLIZJ2 = this.a.LIZJ();
                    if (orderCommonBusinessMonitorLIZJ2 != null) {
                        orderCommonBusinessMonitorLIZJ2.LIZLLL(str);
                    }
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
                    OrderSearchResultActivity orderSearchResultActivity;
                    OrderSearchResultViewModel orderSearchResultViewModelJ4;
                    Intrinsics.checkNotNullParameter(view, "view");
                    IECLiveHybridCallback.DefaultImpls.onReceivedError(this, view, str, str2);
                    C332270Cta c332270Cta = C332270Cta.LIZ;
                    Context context2 = this.a.LIZ;
                    c332270Cta.getClass();
                    Activity activityLIZ = C332270Cta.LIZ(context2);
                    C359640Dwd c359640Dwd = null;
                    if ((activityLIZ instanceof OrderSearchResultActivity) && (orderSearchResultActivity = (OrderSearchResultActivity) activityLIZ) != null && (orderSearchResultViewModelJ4 = orderSearchResultActivity.j4()) != null) {
                        c359640Dwd = orderSearchResultViewModelJ4.d;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("OrderSearchResultGULComponent-createLiveComponent: receiveError msg:");
                    sb.append(str2);
                    sb.append("  url:");
                    sb.append(str);
                    OrderCommonErrorMonitorKt.LIZ(c359640Dwd, "H5_GUL_ERROR", StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap());
                }
            };
            if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
                lifecycle = componentActivity.getLifecycle();
            } else {
                lifecycle = null;
            }
            IECLiveHybridComponent iECLiveHybridComponentCreateLiveHybridComponent = ECLiveHybridUtil.createLiveHybridComponent(context, strLIZIZ, mapLIZIZ, viewGroup, iECLiveHybridCallback, hybridType, lifecycle, true, false, null, null);
            if (iECLiveHybridComponentCreateLiveHybridComponent != null) {
                iECLiveHybridComponentCreateLiveHybridComponent.registerMethod("x.publishEvent", new BaseStatefulMethod.Provider() { // from class: X.0E0c
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        IExternalJsBridgeMethodInjectorAdapter externalJsBridgeMethodInjectorAdapter;
                        final OrderSearchResultGULComponent orderSearchResultGULComponent = this.a;
                        orderSearchResultGULComponent.getClass();
                        ECBaseBridgeMethod eCBaseBridgeMethod = new ECBaseBridgeMethod() { // from class: com.bytedance.android.shopping.orderlist.search.widget.gul.OrderSearchResultGULComponent$getBridgeMethod$bridgeMethod$1
                            public final String a = "x.publishEvent";

                            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                super.onStateChanged(lifecycleOwner, event);
                            }

                            @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
                            public final String getName() {
                                return this.a;
                            }

                            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
                            public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                                String strOptString = params.optString("eventName");
                                Lazy lazy = OrderCommonLog.LIZ;
                                OrderCommonLog.LIZJ("OrderSearchResultGULComponent", new ALambdaS105S1000000_7(strOptString, 74));
                                if (Intrinsics.areEqual(strOptString, "order_search_result_gul_show")) {
                                    OrderCommonLog.LIZJ("OrderSearchResultGULComponent", AFLambdaS303S0000000_7.get$arr$(642));
                                    OrderCommonBusinessMonitor orderCommonBusinessMonitorLIZJ2 = orderSearchResultGULComponent.LIZJ();
                                    if (orderCommonBusinessMonitorLIZJ2 != null) {
                                        orderCommonBusinessMonitorLIZJ2.LJ();
                                    }
                                    Function0<Unit> function02 = orderSearchResultGULComponent.LIZLLL;
                                    if (function02 != null) {
                                        function02.invoke();
                                    }
                                    orderSearchResultGULComponent.LIZLLL = null;
                                }
                            }
                        };
                        IExternalHybridServiceAdapter iExternaHybridService = ((IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class)).getIExternaHybridService();
                        if (iExternaHybridService != null && (externalJsBridgeMethodInjectorAdapter = iExternaHybridService.getExternalJsBridgeMethodInjectorAdapter()) != null) {
                            return externalJsBridgeMethodInjectorAdapter.liveBridgeMethodAdapter(eCBaseBridgeMethod);
                        }
                        return null;
                    }
                });
                iECLiveHybridComponent = iECLiveHybridComponentCreateLiveHybridComponent;
            }
            this.LIZJ = iECLiveHybridComponent;
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderSearchResultGULComponent", new ALambdaS44S0000100_4(jCurrentTimeMillis, 2));
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        IECLiveHybridComponent iECLiveHybridComponent2 = this.LIZJ;
        if (iECLiveHybridComponent2 != null) {
            iECLiveHybridComponent2.loadUrl(LIZIZ());
        }
        Lazy lazy2 = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultGULComponent", new ALambdaS44S0000100_4(jCurrentTimeMillis2, 3));
    }

    public OrderSearchResultGULComponent(Context context, ViewGroup container) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = context;
        this.LIZIZ = container;
    }
}
