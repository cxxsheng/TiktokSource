package com.bytedance.android.shopping.orderlist.list.starter;

import X.C0DV5;
import X.C0E05;
import X.C0E07;
import X.C361670Dzu;
import X.InterfaceC359500DwP;
import X.InterfaceC362410E2q;
import android.net.Uri;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.base.event.EventActionImpl;
import com.bytedance.android.shopping.orderlist.common.controller.OrderListPreloadController;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.FirstScreenPoint;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitor;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRequestType;
import com.bytedance.android.shopping.orderlist.list.model.PageContext;
import com.bytedance.android.shopping.orderlist.list.network.OrderListRequestViewModel;
import com.bytedance.android.shopping.orderlist.list.starter.OrderListParams;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes53.dex */
public final class OrderListStarter implements InterfaceC362410E2q {
    public static final /* synthetic */ int h = 0;
    public final /* synthetic */ C0DV5 a;
    public final String b;
    public final String c;
    public C0E05 d;
    public OrderListRequestViewModel e;
    public OrderListParams f;
    public int g;

    @Override // X.InterfaceC362410E2q
    public final void LJLLILLLL() {
        this.a.LJLLILLLL();
    }

    @Override // X.InterfaceC362410E2q
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    public final void LIZIZ() {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("OrderListStarter", new ALambdaS838S0100000_7(this, 869));
        LJLLILLLL();
    }

    public final void LIZ() {
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor2;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor3;
        OrderListParams orderListParams;
        if (OrderListPreloadController.LIZIZ(OrderListPreloadController.LJFF, null)) {
            return;
        }
        boolean z = false;
        if ((BusinessSample.LJIILLIIL() && (orderListParams = this.f) != null && orderListParams.getTabId() == 0) || (BusinessSample.LJIIZILJ() && ArraysKt___ArraysKt.contains(CollectionsKt___CollectionsKt.toIntArray(ECSettingKeys.getEC_ORDER_LIST_STREAM_TAB()), 0))) {
            z = true;
        }
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("OrderListStarter", AFLambdaS303S0000000_7.get$arr$(567));
        if (this.f == null) {
            return;
        }
        C0E05 c0e05 = this.d;
        if (c0e05 != null && (orderCommonFirstScreenMonitor3 = c0e05.LIZ) != null) {
            orderCommonFirstScreenMonitor3.LIZ(FirstScreenPoint.REQUEST_START);
        }
        C0E05 c0e052 = this.d;
        if (c0e052 != null && (orderCommonFirstScreenMonitor2 = c0e052.LIZ) != null) {
            orderCommonFirstScreenMonitor2.LIZ(FirstScreenPoint.QUERY_NET_START);
        }
        C0E05 c0e053 = this.d;
        if (c0e053 != null && (orderCommonFirstScreenMonitor = c0e053.LIZ) != null) {
            orderCommonFirstScreenMonitor.LIZ(FirstScreenPoint.FETCH_START);
        }
        int i = this.g + 1;
        this.g = i;
        final C361670Dzu c361670Dzu = new C361670Dzu(this.b, this.f, "a1.b6871.c0.d0", 261997);
        InterfaceC359500DwP interfaceC359500DwP = new InterfaceC359500DwP(c361670Dzu) { // from class: X.0Dwl
            public final EventActionImpl LIZ;

            @Override // X.InterfaceC359500DwP
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC359500DwP
            public final Map<String, Object> LIZJ() {
                return new LinkedHashMap();
            }

            {
                String enterFrom;
                String previousPage;
                Intrinsics.checkNotNullParameter(c361670Dzu, "orderStaticState");
                EventActionImpl eventActionImpl = new EventActionImpl();
                this.LIZ = eventActionImpl;
                Pair[] pairArr = new Pair[12];
                pairArr[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
                pairArr[1] = TuplesKt.to("page_name", "order_list_page");
                pairArr[2] = TuplesKt.to("btm", "a1.b6871.c0.d0");
                pairArr[3] = TuplesKt.to("EVENT_PAGE_TECHNOLOGY", "YATA_Android");
                pairArr[4] = TuplesKt.to("spma", "a1.b6871.c0.d0");
                pairArr[5] = TuplesKt.to("font_scale", ECAppInfoService.INSTANCE.getCurrentFontScale());
                pairArr[6] = TuplesKt.to("session_id", c361670Dzu.LIZIZ);
                OrderListParams orderListParams2 = c361670Dzu.LJ;
                if (orderListParams2 != null) {
                    enterFrom = orderListParams2.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                pairArr[7] = TuplesKt.to("enter_from", enterFrom);
                OrderListParams orderListParams3 = c361670Dzu.LJ;
                if (orderListParams3 != null) {
                    previousPage = orderListParams3.getPreviousPage();
                } else {
                    previousPage = null;
                }
                pairArr[8] = TuplesKt.to("previous_page", previousPage);
                pairArr[9] = TuplesKt.to("btm", c361670Dzu.LJII);
                pairArr[10] = TuplesKt.to("spma", c361670Dzu.LJII);
                OrderListParams orderListParams4 = c361670Dzu.LJ;
                pairArr[11] = TuplesKt.to("tab_id", orderListParams4 != null ? Integer.valueOf(orderListParams4.getTabId()) : null);
                eventActionImpl.LIZ(MapsKt__MapsKt.mapOf(pairArr));
            }

            @Override // X.InterfaceC359500DwP
            public final void LIZ(String name, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(params, "params");
                EventActionImpl eventActionImpl = this.LIZ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(params);
                eventActionImpl.nk0(null, name, linkedHashMap);
            }
        };
        OrderListRequestViewModel orderListRequestViewModel = this.e;
        if (orderListRequestViewModel != null) {
            orderListRequestViewModel.LIZ(new C0E07(OrderListRequestType.FIRST_REQUEST, i, true, true, false, interfaceC359500DwP, 96), z);
        }
    }

    public OrderListStarter(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.a = new C0DV5();
        this.b = sessionId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("YATA-OrderListStarter-");
        sb.append(sessionId);
        this.c = StringBuilderCache.release(sb);
    }

    public static final class Companion {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v26, types: [T, java.lang.Integer] */
        public static OrderListParams LIZ(Uri uri) {
            T intOrNull;
            Intrinsics.checkNotNullParameter(uri, "uri");
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "tab_id");
            if (queryParameterSafely != null) {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameterSafely);
            } else {
                intOrNull = 0;
            }
            objectRef.element = intOrNull;
            if (intOrNull == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("OrderListStarter-composeQueryParams: tabId is null originTabId:");
                sb.append(SchemaUtilsKt.getQueryParameterSafely(uri, "tab_id"));
                OrderCommonErrorMonitorKt.LIZ(null, "SCHEMA_ERROR", StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap());
                objectRef.element = 0;
            }
            final String queryParameterSafely2 = SchemaUtilsKt.getQueryParameterSafely(uri, "enter_from");
            String str = "";
            if (queryParameterSafely2 == null) {
                queryParameterSafely2 = "";
            }
            if (!uri.getQueryParameterNames().contains("enter_from")) {
                OrderCommonErrorMonitorKt.LIZ(null, "SCHEMA_ERROR", "OrderListStarter-composeQueryParams: do not contain enter_from", MapsKt__MapsKt.emptyMap());
            }
            String queryParameterSafely3 = SchemaUtilsKt.getQueryParameterSafely(uri, "biz_identity");
            if (queryParameterSafely3 != null) {
                str = queryParameterSafely3;
            }
            HashMap<String, String> queryMap = SchemaUtilsKt.getQueryMap(uri);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : queryMap.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            String queryParameter = uri.getQueryParameter("source_btm_token");
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderListStarter", new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.list.starter.OrderListStarter$Companion$composeQueryParams$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    Ref.ObjectRef<Integer> objectRef2 = objectRef;
                    String str2 = queryParameterSafely2;
                    StringBuilder sb2 = new StringBuilder();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("openDirectly tabId:");
                    sb3.append(objectRef2.element);
                    sb3.append(" enterFrom:");
                    sb3.append(str2);
                    sb3.append(' ');
                    sb2.append(StringBuilderCache.release(sb3));
                    String string = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                }
            });
            OrderListParams orderListParams = new OrderListParams();
            orderListParams.setTabId(((Number) objectRef.element).intValue());
            orderListParams.setSourceBtmToken(queryParameter);
            orderListParams.setSchemaParamsMap(linkedHashMap);
            PageContext pageContext = new PageContext();
            pageContext.setEnvironment("fullscreen");
            orderListParams.setPageContext(pageContext);
            orderListParams.setBizIdentity(str);
            return orderListParams;
        }
    }
}
