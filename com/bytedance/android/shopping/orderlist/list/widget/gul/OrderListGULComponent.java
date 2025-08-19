package com.bytedance.android.shopping.orderlist.list.widget.gul;

import X.C0E05;
import X.C0E1C;
import X.C0E26;
import X.C396401Zf;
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
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.starter.OrderListParams;
import com.bytedance.android.shopping.orderlist.list.tracker.OrderListTracker;
import com.bytedance.android.shopping.orderlist.list.widget.gul.OrderListGULComponent;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS7S0000200_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class OrderListGULComponent implements C0E1C {
    public final Context LIZ;
    public final OrderListFragment LIZIZ;
    public final ViewGroup LIZJ;
    public IECLiveHybridComponent LIZLLL;
    public Function0<Unit> LJ;
    public final Lazy LJFF;

    @Override // X.C0E1C
    public final void release() {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListGULComponent", AFLambdaS303S0000000_7.get$arr$(570));
        IECLiveHybridComponent iECLiveHybridComponent = this.LIZLLL;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.release();
        }
    }

    @Override // X.C0E1C
    public final void LIZ(Function0<Unit> function0) {
        Lifecycle lifecycle;
        ComponentActivity componentActivity;
        OrderCommonBusinessMonitor orderCommonBusinessMonitor;
        C0E05 c0e05 = this.LIZIZ.I;
        IECLiveHybridComponent iECLiveHybridComponent = null;
        if (c0e05 != null && (orderCommonBusinessMonitor = c0e05.LIZJ) != null) {
            orderCommonBusinessMonitor.LIZLLL = System.currentTimeMillis();
            orderCommonBusinessMonitor.LIZJ("load_gul_start", null);
        }
        this.LJ = function0;
        if (this.LIZLLL == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ViewGroup viewGroup = this.LIZJ;
            ECLiveHybridUtil eCLiveHybridUtil = ECLiveHybridUtil.INSTANCE;
            Context context = this.LIZ;
            ECLiveHybridUtil.HybridType hybridType = ECLiveHybridUtil.HybridType.LYNX;
            String str = (String) this.LJFF.getValue();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("module_param", new JSONObject());
            jSONObject.put("mob_data", new JSONObject());
            Map<String, Object> mapLIZIZ = C396401Zf.LIZIZ(jSONObject);
            IECLiveHybridCallback iECLiveHybridCallback = new IECLiveHybridCallback() { // from class: X.0E0Z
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
                public final void onInnerFallback(int i, String str2) {
                    IECLiveHybridCallback.DefaultImpls.onInnerFallback(this, i, str2);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final void onPageFinished(View view, String str2) {
                    IECLiveHybridCallback.DefaultImpls.onPageFinished(this, view, str2);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final void onPageStart(View view, String str2) {
                    IECLiveHybridCallback.DefaultImpls.onPageStart(this, view, str2);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final boolean onFallback(int i, String str2) {
                    return IECLiveHybridCallback.DefaultImpls.onFallback(this, i, str2);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final void onTemplateLoaded(View view, boolean z) {
                    IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final void onLoadFailed(View lynxView, String str2) {
                    OrderCommonBusinessMonitor orderCommonBusinessMonitor2;
                    Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                    IECLiveHybridCallback.DefaultImpls.onLoadFailed(this, lynxView, str2);
                    OrderListTracker orderListTracker = this.a.LIZIZ.zV().c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("OrderListGULComponent-createLiveComponent: onLoadFailed msg:");
                    sb.append(str2);
                    OrderCommonErrorMonitorKt.LIZ(orderListTracker, "LYNX_GUL_ERROR", StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap());
                    C0E05 c0e052 = this.a.LIZIZ.I;
                    if (c0e052 != null && (orderCommonBusinessMonitor2 = c0e052.LIZJ) != null) {
                        orderCommonBusinessMonitor2.LIZLLL(str2);
                    }
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final void onTemplateLoaded(View view, boolean z, String str2) {
                    IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z, str2);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final boolean enableInvoke(String str2, JSONObject jSONObject2, String str3) {
                    return IECLiveHybridCallback.DefaultImpls.enableInvoke(this, str2, jSONObject2, str3);
                }

                @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
                public final void onReceivedError(View view, String str2, String str3) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    IECLiveHybridCallback.DefaultImpls.onReceivedError(this, view, str2, str3);
                    OrderListTracker orderListTracker = this.a.LIZIZ.zV().c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("OrderListGULComponent-createLiveComponent: receiveError msg:");
                    sb.append(str3);
                    sb.append("  url:");
                    sb.append(str2);
                    OrderCommonErrorMonitorKt.LIZ(orderListTracker, "LYNX_GUL_ERROR", StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap());
                }
            };
            if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
                lifecycle = componentActivity.getLifecycle();
            } else {
                lifecycle = null;
            }
            IECLiveHybridComponent iECLiveHybridComponentCreateLiveHybridComponent = ECLiveHybridUtil.createLiveHybridComponent(context, str, mapLIZIZ, viewGroup, iECLiveHybridCallback, hybridType, lifecycle, true, false, null, null);
            if (iECLiveHybridComponentCreateLiveHybridComponent != null) {
                iECLiveHybridComponentCreateLiveHybridComponent.registerMethod("x.publishEvent", new BaseStatefulMethod.Provider() { // from class: X.0E0b
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        IExternalJsBridgeMethodInjectorAdapter externalJsBridgeMethodInjectorAdapter;
                        final OrderListGULComponent orderListGULComponent = this.a;
                        orderListGULComponent.getClass();
                        ECBaseBridgeMethod eCBaseBridgeMethod = new ECBaseBridgeMethod() { // from class: com.bytedance.android.shopping.orderlist.list.widget.gul.OrderListGULComponent$getBridgeMethod$bridgeMethod$1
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
                                OrderCommonBusinessMonitor orderCommonBusinessMonitor2;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                                String strOptString = params.optString("eventName");
                                Lazy lazy = OrderCommonLog.LIZ;
                                OrderCommonLog.LIZJ("OrderListGULComponent", new ALambdaS105S1000000_7(strOptString, 72));
                                if (Intrinsics.areEqual(strOptString, "cart_gul_show")) {
                                    OrderCommonLog.LIZJ("OrderListGULComponent", AFLambdaS303S0000000_7.get$arr$(569));
                                    C0E05 c0e052 = orderListGULComponent.LIZIZ.I;
                                    if (c0e052 != null && (orderCommonBusinessMonitor2 = c0e052.LIZJ) != null) {
                                        orderCommonBusinessMonitor2.LJ();
                                    }
                                    Function0<Unit> function02 = orderListGULComponent.LJ;
                                    if (function02 != null) {
                                        function02.invoke();
                                    }
                                    orderListGULComponent.LJ = null;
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
            this.LIZLLL = iECLiveHybridComponent;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderListGULComponent", new ALambdaS7S0000200_4(jCurrentTimeMillis2, jCurrentTimeMillis, 0));
            return;
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        IECLiveHybridComponent iECLiveHybridComponent2 = this.LIZLLL;
        if (iECLiveHybridComponent2 != null) {
            iECLiveHybridComponent2.loadUrl((String) this.LJFF.getValue());
        }
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        Lazy lazy2 = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListGULComponent", new ALambdaS7S0000200_4(jCurrentTimeMillis4, jCurrentTimeMillis3, 1));
    }

    public OrderListGULComponent(Context context, OrderListFragment fragment, ViewGroup container) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = context;
        this.LIZIZ = fragment;
        this.LIZJ = container;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.list.widget.gul.OrderListGULComponent$gulUrl$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                Map<String, String> schemaParamsMap;
                String string;
                OrderListGULComponent orderListGULComponent = this.this$0;
                orderListGULComponent.getClass();
                Uri.Builder builderBuildUpon = Uri.parse(ECSettingKeys.getEC_ORDER_CONFIG().getOrderListGULUrl()).buildUpon();
                OrderListParams orderListParams = orderListGULComponent.LIZIZ.zV().b.LJ;
                String str = null;
                if (orderListParams != null) {
                    schemaParamsMap = orderListParams.getSchemaParamsMap();
                } else {
                    schemaParamsMap = null;
                }
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_from", "current_tab", "hide_title", "technology"});
                boolean z = true;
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
                    str = schemaParamsMap.get("history_path");
                    if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                        z = false;
                    }
                }
                String str2 = "";
                if (z && (schemaParamsMap == null || (str = schemaParamsMap.get("enter_from")) == null)) {
                    str = "";
                }
                builderBuildUpon.appendQueryParameter("enter_from", str);
                C0E26 c0e26 = orderListGULComponent.LIZIZ.zV().b.LJFF;
                if (c0e26 != null && (string = Integer.valueOf(c0e26.LIZLLL).toString()) != null) {
                    str2 = string;
                }
                builderBuildUpon.appendQueryParameter("current_tab", str2);
                builderBuildUpon.appendQueryParameter("hide_title", "true");
                String string2 = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                return string2;
            }
        });
    }
}
