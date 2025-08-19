package com.bytedance.android.shopping.orderlist.search.starter;

import X.C0D25;
import X.C0E05;
import X.C361590Dzm;
import X.C361690Dzw;
import X.C620602Nl;
import X.HandlerC361130Dz2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.router.IECRouter;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.FirstScreenPoint;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitor;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonThreadUtils;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultActivity;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class NativeOrderSearchResultRouter implements IECRouter {
    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final String schema() {
        return "ecom_order_search";
    }

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final boolean supportDeepLink() {
        return IECRouter.DefaultImpls.supportDeepLink(this);
    }

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final boolean open(Context context, Uri uri, boolean z) {
        String strLIZ;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor2;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor3;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor4;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor5;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor6;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor7;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor8;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("NativeOrderSearchRouter", new ALambdaS832S0100000_1(uri, 48));
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C361590Dzm c361590Dzm = new C361590Dzm(string);
        OrderCommonLog.LIZJ(c361590Dzm.LIZIZ, new ALambdaS832S0100000_1(uri, 49));
        C0D25.LIZ.getClass();
        C0D25.LIZ(context);
        C0E05 c0e05LIZIZ = C361690Dzw.LIZIZ(c361590Dzm.LIZ, "yata_order_search_result", MonitorScenes.FPS_SCENE_ORDER_SEARCH_RESULT, uri);
        c361590Dzm.LIZJ = c0e05LIZIZ;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor9 = c0e05LIZIZ.LIZ;
        if (orderCommonFirstScreenMonitor9 != null) {
            orderCommonFirstScreenMonitor9.LJ(MonitorScenes.EC_PERF_PAGE_START_ORDER_SEARCH_RESULT);
        }
        C0E05 c0e05 = c361590Dzm.LIZJ;
        if (c0e05 != null && (orderCommonFirstScreenMonitor8 = c0e05.LIZ) != null) {
            orderCommonFirstScreenMonitor8.LIZ(FirstScreenPoint.INITIAL);
        }
        C0E05 c0e052 = c361590Dzm.LIZJ;
        if (c0e052 != null && (orderCommonFirstScreenMonitor7 = c0e052.LIZ) != null) {
            orderCommonFirstScreenMonitor7.LIZ(FirstScreenPoint.C_PAGE_INIT);
        }
        C0E05 c0e053 = c361590Dzm.LIZJ;
        if (c0e053 != null && (orderCommonFirstScreenMonitor6 = c0e053.LIZ) != null) {
            orderCommonFirstScreenMonitor6.LIZ(FirstScreenPoint.PRELOAD_TEMPLATE_START);
        }
        HandlerC361130Dz2 handlerC361130Dz2 = OrderCommonThreadUtils.LIZ;
        OrderCommonThreadUtils.LIZIZ(new ALambdaS838S0100000_7(context, 917));
        C0E05 c0e054 = c361590Dzm.LIZJ;
        if (c0e054 != null && (orderCommonFirstScreenMonitor5 = c0e054.LIZ) != null) {
            orderCommonFirstScreenMonitor5.LIZ(FirstScreenPoint.PRELOAD_TEMPLATE_END);
        }
        C0E05 c0e055 = c361590Dzm.LIZJ;
        if (c0e055 != null && (orderCommonFirstScreenMonitor4 = c0e055.LIZ) != null) {
            orderCommonFirstScreenMonitor4.LIZ(FirstScreenPoint.PARSE_SCHEMA_START);
        }
        String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "keyword");
        if (queryParameterSafely != null) {
            strLIZ = C620602Nl.LIZ(queryParameterSafely);
        } else {
            strLIZ = "";
        }
        if (StringsKt__StringsKt.isBlank(strLIZ)) {
            OrderCommonErrorMonitorKt.LIZ(null, "SCHEMA_ERROR", "OrderSearchResultStarter-composeQueryParams: keyword is null", MapsKt__MapsKt.emptyMap());
        }
        OrderCommonLog.LIZJ(c361590Dzm.LIZIZ, new ALambdaS838S0100000_7(uri, 916));
        HashMap<String, String> queryMap = SchemaUtilsKt.getQueryMap(uri);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : queryMap.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        OrderSearchResultParams orderSearchResultParams = new OrderSearchResultParams(uri.getQueryParameter("source_btm_token"), linkedHashMap);
        C0E05 c0e056 = c361590Dzm.LIZJ;
        if (c0e056 != null && (orderCommonFirstScreenMonitor3 = c0e056.LIZ) != null) {
            orderCommonFirstScreenMonitor3.LIZ(FirstScreenPoint.PARSE_SCHEMA_END);
        }
        C0E05 c0e057 = c361590Dzm.LIZJ;
        if (c0e057 != null && (orderCommonFirstScreenMonitor2 = c0e057.LIZ) != null) {
            orderCommonFirstScreenMonitor2.LIZ(FirstScreenPoint.CONTAINER_INIT_START);
        }
        C0E05 c0e058 = c361590Dzm.LIZJ;
        if (c0e058 != null && (orderCommonFirstScreenMonitor = c0e058.LIZ) != null) {
            orderCommonFirstScreenMonitor.LIZ(FirstScreenPoint.T_CONTAINER_INIT);
        }
        String sessionId = c361590Dzm.LIZ;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intent intent = new Intent(context, (Class<?>) OrderSearchResultActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("ORDER_SEARCH_PARAM", orderSearchResultParams);
        bundle.putSerializable("PrefetchSessionId", sessionId);
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        return true;
    }
}
