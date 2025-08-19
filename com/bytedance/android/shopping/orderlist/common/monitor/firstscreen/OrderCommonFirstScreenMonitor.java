package com.bytedance.android.shopping.orderlist.common.monitor.firstscreen;

import X.C0E5M;
import X.C359490DwO;
import X.C599702Fk;
import X.HandlerC361130Dz2;
import X.InterfaceC338530D8u;
import android.net.Uri;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonThreadUtils;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS55S0010000_4;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonFirstScreenMonitor {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final Lazy LIZLLL;
    public final Map<String, Object> LJ;
    public final List<FirstScreenPoint> LJFF;
    public final ConcurrentHashMap<FirstScreenPoint, Long> LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;

    public final String LIZJ() {
        return (String) this.LIZLLL.getValue();
    }

    public final void LJI(Map<String, ? extends Object> paramMap) {
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        this.LJ.putAll(paramMap);
    }

    public final void LIZIZ(boolean z) {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ(this.LIZIZ, new ALambdaS55S0010000_4(z, 5));
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            this.LJIIJJI = false;
        } else {
            this.LJIIJJI = !z;
        }
        OrderCommonLog.LIZ(this.LIZIZ, new ALambdaS838S0100000_7(this, 793));
    }

    public final void LJ(MonitorScenes scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (this.LJIIIZ) {
            return;
        }
        this.LJIIIZ = true;
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            this.LJIIJJI = ECSPService.INSTANCE.getBoolean("ies_ecommerce_fe_custom_log_up_sampling", false);
        }
        HandlerC361130Dz2 handlerC361130Dz2 = OrderCommonThreadUtils.LIZ;
        OrderCommonThreadUtils.LIZIZ(new ALambdaS532S0200000_7(scene, this, 156));
    }

    public final void LIZ(FirstScreenPoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LJIIIIZZ) {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZ(this.LIZIZ, new ALambdaS838S0100000_7(point, 786));
            return;
        }
        if (this.LJII) {
            Lazy lazy2 = OrderCommonLog.LIZ;
            OrderCommonLog.LIZ(this.LIZIZ, new ALambdaS838S0100000_7(point, 787));
            return;
        }
        if (this.LJI.containsKey(point)) {
            Lazy lazy3 = OrderCommonLog.LIZ;
            OrderCommonLog.LIZ(this.LIZIZ, new ALambdaS838S0100000_7(point, 788));
            this.LJII = true;
            return;
        }
        this.LJI.put(point, Long.valueOf(jCurrentTimeMillis));
        if (point == FirstScreenPoint.END) {
            this.LJIIIIZZ = true;
            Lazy lazy4 = OrderCommonLog.LIZ;
            OrderCommonLog.LIZ(this.LIZIZ, new ALambdaS838S0100000_7(point, 789));
            if (this.LJIIJJI && new SecureRandom().nextFloat() > ECSettingKeys.getIESEC_TRADE_TTI_SAMPLING_RATE()) {
                if (!this.LJIIJJI) {
                    return;
                }
                OrderCommonLog.LIZ(this.LIZIZ, new ALambdaS838S0100000_7(point, 791));
                return;
            }
            OrderCommonLog.LIZ(this.LIZIZ, new ALambdaS838S0100000_7(point, 790));
            InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(LIZJ());
            if (interfaceC338530D8u != null) {
                for (Map.Entry<String, Object> entry : this.LJ.entrySet()) {
                    interfaceC338530D8u.LIZIZ(String.valueOf(entry.getValue()), entry.getKey());
                }
                for (Map.Entry entry2 : ((LinkedHashMap) this.LIZJ).entrySet()) {
                    interfaceC338530D8u.LIZIZ(entry2.getValue(), (String) entry2.getKey());
                }
            }
            InterfaceC338530D8u interfaceC338530D8u2 = C0E5M.LIZ.get(LIZJ());
            if (interfaceC338530D8u2 != null) {
                interfaceC338530D8u2.report();
            }
            if (!ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                return;
            }
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("preload_template_duration", TuplesKt.to(FirstScreenPoint.PRELOAD_TEMPLATE_END, FirstScreenPoint.PRELOAD_TEMPLATE_START)), TuplesKt.to("parse_schema_duration", TuplesKt.to(FirstScreenPoint.PARSE_SCHEMA_END, FirstScreenPoint.PARSE_SCHEMA_START)), TuplesKt.to("api_duration", TuplesKt.to(FirstScreenPoint.REQUEST_END, FirstScreenPoint.REQUEST_START)), TuplesKt.to("query_net_duration", TuplesKt.to(FirstScreenPoint.QUERY_NET_END, FirstScreenPoint.QUERY_NET_START)), TuplesKt.to("parse_response_duration", TuplesKt.to(FirstScreenPoint.PARSE_RESPONSE_END, FirstScreenPoint.PARSE_RESPONSE_START)), TuplesKt.to("container_init_duration", TuplesKt.to(FirstScreenPoint.CONTAINER_INIT_END, FirstScreenPoint.CONTAINER_INIT_START)), TuplesKt.to("page_init_duration", TuplesKt.to(FirstScreenPoint.PAGE_INIT_END, FirstScreenPoint.PAGE_INIT_START)), TuplesKt.to("yata_init_duration", TuplesKt.to(FirstScreenPoint.YATA_INIT_END, FirstScreenPoint.YATA_INIT_START)), TuplesKt.to("yata_render_duration", TuplesKt.to(FirstScreenPoint.YATA_RENDER_END, FirstScreenPoint.YATA_RENDER_START)), TuplesKt.to("render_duration", TuplesKt.to(FirstScreenPoint.RENDER_END, FirstScreenPoint.RENDER_START)), TuplesKt.to("duration", TuplesKt.to(FirstScreenPoint.END, FirstScreenPoint.INITIAL))});
            Lazy lazy5 = OrderCommonLog.LIZ;
            OrderCommonLog.LIZ(this.LIZIZ, new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitor$printDebugLog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    long jLongValue;
                    List<Pair<String, Pair<FirstScreenPoint, FirstScreenPoint>>> list = listListOf;
                    OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor = this;
                    StringBuilder sb = new StringBuilder();
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append((String) pair.getFirst());
                        sb2.append(':');
                        Long l = orderCommonFirstScreenMonitor.LJI.get(((Pair) pair.getSecond()).getFirst());
                        long jLongValue2 = 0;
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        Long l2 = orderCommonFirstScreenMonitor.LJI.get(((Pair) pair.getSecond()).getSecond());
                        if (l2 != null) {
                            jLongValue2 = l2.longValue();
                        }
                        sb2.append(jLongValue - jLongValue2);
                        sb2.append("  ");
                        sb.append(StringBuilderCache.release(sb2));
                    }
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                }
            });
            return;
        }
        Lazy lazy6 = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ(this.LIZIZ, new ALambdaS838S0100000_7(point, 792));
        if (this.LJFF.contains(point)) {
            if (point == FirstScreenPoint.RENDER_END) {
                HandlerC361130Dz2 handlerC361130Dz2 = OrderCommonThreadUtils.LIZ;
                OrderCommonThreadUtils.LIZJ(new ALambdaS532S0200000_7(this, point, 155));
                return;
            } else {
                InterfaceC338530D8u interfaceC338530D8u3 = C0E5M.LIZ.get(LIZJ());
                if (interfaceC338530D8u3 == null) {
                    return;
                }
                interfaceC338530D8u3.LIZJ(jCurrentTimeMillis, point.getValue());
                return;
            }
        }
        InterfaceC338530D8u interfaceC338530D8u4 = C0E5M.LIZ.get(LIZJ());
        if (interfaceC338530D8u4 == null) {
            return;
        }
        interfaceC338530D8u4.LIZIZ(Long.valueOf(jCurrentTimeMillis), point.getValue());
    }

    public final void LJFF(Map<String, String> params, LifecycleOwner fragment) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZJ.putAll(params);
        InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(LIZJ());
        for (Map.Entry<String, String> entry : params.entrySet()) {
            if (interfaceC338530D8u != null) {
                interfaceC338530D8u.LIZIZ(entry.getValue(), entry.getKey());
            }
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (fragment instanceof OrderListFragment) {
            str = "a1.b6871.c0.d0";
        } else {
            str = "a1.b5418.c0.d0";
        }
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        for (Map.Entry<String, Object> entry2 : btmSDK.createReportParams(str, pageFinderVia).entrySet()) {
            this.LIZJ.put(entry2.getKey(), String.valueOf(entry2.getValue()));
        }
    }

    public OrderCommonFirstScreenMonitor(String bizCode, Uri uri) {
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = "ies_ecommerce_fe_custom_log";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderCommonFirstScreenMonitor_");
        sb.append("ies_ecommerce_fe_custom_log");
        this.LIZIZ = StringBuilderCache.release(sb);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(C359490DwO.LIZ);
        linkedHashMap.put(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C599702Fk.LIZIZ(SchemaUtilsKt.getQueryMap(uri))));
        this.LIZJ = linkedHashMap;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitor$durationMonitorKey$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                String strCreate = C0E5M.LIZ.create(this.this$0.LIZ);
                for (Map.Entry entry : ((LinkedHashMap) this.this$0.LIZJ).entrySet()) {
                    InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(strCreate);
                    if (interfaceC338530D8u != null) {
                        interfaceC338530D8u.LIZIZ(entry.getValue(), (String) entry.getKey());
                    }
                }
                return strCreate;
            }
        });
        this.LJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("page_name", "order_list_page"), TuplesKt.to("btm", "a1.b6871.c0.d0"), TuplesKt.to("spma", "a1.b6871.c0.d0"), TuplesKt.to("font_scale", ECAppInfoService.INSTANCE.getCurrentFontScale()));
        this.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new FirstScreenPoint[]{FirstScreenPoint.INITIAL, FirstScreenPoint.REQUEST_START, FirstScreenPoint.REQUEST_END, FirstScreenPoint.RENDER_START, FirstScreenPoint.RENDER_END});
        this.LJI = new ConcurrentHashMap<>();
        this.LJIIJJI = true;
    }

    public final void LIZLLL(final MonitorScenes scene, final Integer num, final String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (num == null || num.intValue() != 0) {
            this.LJII = true;
        }
        if (this.LJIIJ) {
            return;
        }
        this.LJIIJ = true;
        HandlerC361130Dz2 handlerC361130Dz2 = OrderCommonThreadUtils.LIZ;
        OrderCommonThreadUtils.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitor$onPageShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                int i;
                CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
                MonitorScenes monitorScenes = scene;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor = this;
                Integer num2 = num;
                String str2 = str;
                linkedHashMap.putAll(orderCommonFirstScreenMonitor.LIZJ);
                if (num2 != null && num2.intValue() == 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                linkedHashMap.put("status", String.valueOf(i));
                linkedHashMap.put("error_code", String.valueOf(num2));
                if (str2 == null) {
                    str2 = "";
                }
                linkedHashMap.put("error_msg", str2);
                commerceMonitorManager.createAndReportMonitor(monitorScenes, null, linkedHashMap, null);
                return Unit.INSTANCE;
            }
        });
    }
}
