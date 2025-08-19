package com.ss.android.ugc.aweme.search.prefetch;

import X.C0CX0;
import X.C1167410gNM;
import X.C1168140gOX;
import X.C1169560gQp;
import X.C1169580gQr;
import X.C1170670gSc;
import X.C1865690yXc;
import X.C553640Lgl;
import X.C840820Wrt;
import X.InterfaceC1169670gR0;
import Y.ACallableS5S2000000_26;
import Y.ACallableS6S2100000_26;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchTransferFeedPrefetchConfigExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchTransferFeedPrefetchMap;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes20.dex */
public final class SearchIntermediatePrefetcher implements InterfaceC1169670gR0 {
    public static final SearchIntermediatePrefetcher LIZIZ = new SearchIntermediatePrefetcher();
    public static final Set<String> LIZJ = SetsKt__SetsKt.setOf((Object[]) new String[]{"goldInfo", "hotInfo"});
    public static final MutableLiveData<Map<String, C1169560gQp>> LIZLLL;
    public static final MutableLiveData LJ;
    public static final AtomicInteger LJFF;
    public static int LJI;
    public static final ConcurrentHashMap<String, Call<?>> LJII;
    public static final ConcurrentHashMap<String, Long> LJIIIIZZ;
    public static final ConcurrentHashMap<String, Long> LJIIIZ;
    public static final Lazy LJIIJ;
    public static String LJIIJJI;
    public static SearchEnterParam LJIIL;
    public static boolean LJIILIIL;

    static {
        MutableLiveData<Map<String, C1169560gQp>> mutableLiveData = new MutableLiveData<>();
        LIZLLL = mutableLiveData;
        LJ = mutableLiveData;
        LJFF = new AtomicInteger(0);
        LJII = new ConcurrentHashMap<>();
        LJIIIIZZ = new ConcurrentHashMap<>();
        LJIIIZ = new ConcurrentHashMap<>();
        LJIIJ = LazyKt__LazyJVMKt.lazy((SearchIntermediatePrefetcher$prefetchConfigs$2) new Function0<Map<String, ? extends C1169580gQr>>() { // from class: com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher$prefetchConfigs$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ? extends C1169580gQr> invoke() {
                Map<String, LinkedTreeMap<String, Object>> map;
                SearchIntermediatePrefetcher searchIntermediatePrefetcher = SearchIntermediatePrefetcher.LIZIZ;
                List<String> config = SearchTransferFeedPrefetchConfigExp.INSTANCE.getConfig();
                if (config != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : config) {
                        if (!SearchIntermediatePrefetcher.LIZJ.contains(obj)) {
                            arrayList.add(obj);
                        }
                    }
                    if ((!arrayList.isEmpty()) && (map = SearchTransferFeedPrefetchMap.INSTANCE.getMap()) != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        for (Map.Entry<String, LinkedTreeMap<String, Object>> entry : map.entrySet()) {
                            if (arrayList.contains(entry.getKey())) {
                                linkedHashMap2.put(entry.getKey(), entry.getValue());
                            }
                        }
                        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                            Object key = entry2.getKey();
                            Map properties = (Map) entry2.getValue();
                            Intrinsics.checkNotNullParameter(properties, "properties");
                            Object obj2 = properties.get("url");
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                            Map map2 = (Map) properties.get("params");
                            String str = (String) properties.get("ack_url");
                            Map map3 = (Map) properties.get("ack_params");
                            Object obj3 = properties.get(MiPushMessage.KEY_ALIAS);
                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                            linkedHashMap.put(key, new C1169580gQr((String) obj2, str, (String) obj3, map2, map3));
                        }
                        return linkedHashMap;
                    }
                }
                return MapsKt__MapsKt.emptyMap();
            }
        });
    }

    @Override // X.InterfaceC1169670gR0
    public final void cancel() {
        String enterSearchFrom;
        String str = LJIIJJI;
        SearchEnterParam searchEnterParam = LJIIL;
        if (searchEnterParam != null) {
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        boolean z = LJIILIIL;
        Map map = (Map) LJ.getValue();
        if (str != null && !z) {
            Task.callInBackground(new ACallableS6S2100000_26(map, enterSearchFrom, str, 0));
        }
        Iterator<Map.Entry<String, Call<?>>> it = LJII.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().cancel();
        }
        LJII.clear();
        LJIIIIZZ.clear();
        LJIIIZ.clear();
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0gQv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SearchIntermediatePrefetcher.LIZLLL.setValue(MapsKt__MapsKt.emptyMap());
            }
        });
        LJIIJJI = null;
        LJIIL = null;
        LJIILIIL = false;
    }

    public static boolean LIZJ(Map map) {
        Lazy lazy = LJIIJ;
        if (((Map) lazy.getValue()).isEmpty()) {
            return true;
        }
        if (map == null || ((Map) lazy.getValue()).size() != map.size()) {
            return false;
        }
        for (Object obj : map.values()) {
            if (!((C1169560gQp) obj).LIZLLL) {
                if (obj == null) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public static Map LIZIZ(Map map, Map map2) {
        C0CX0 c0cx0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    final String text = (String) value;
                    Intrinsics.checkNotNullParameter(text, "text");
                    if (StringsKt__StringsJVMKt.startsWith$default(text, "$", false, 2, null)) {
                        final String strSubstring = text.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        c0cx0 = new C0CX0(strSubstring) { // from class: X.0CX2
                            public final String LIZ;

                            {
                                Intrinsics.checkNotNullParameter(strSubstring, "name");
                                this.LIZ = strSubstring;
                            }

                            @Override // X.C0CX0
                            public final String LIZ(Map<String, ? extends Object> map3) {
                                Object obj;
                                String string;
                                if (map3 == null || (obj = map3.get(this.LIZ)) == null || (string = obj.toString()) == null) {
                                    return "";
                                }
                                return string;
                            }
                        };
                    } else {
                        c0cx0 = new C0CX0(text) { // from class: X.0CX1
                            public final String LIZ;

                            @Override // X.C0CX0
                            public final String LIZ(Map<String, ? extends Object> map3) {
                                return this.LIZ;
                            }

                            {
                                Intrinsics.checkNotNullParameter(text, "text");
                                this.LIZ = text;
                            }
                        };
                    }
                    linkedHashMap.put(key, c0cx0.LIZ(map2));
                } else {
                    linkedHashMap.put(key, value);
                }
            }
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC1169670gR0
    public final boolean LIZ(SearchEnterParam searchEnterParam, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(searchEnterParam, "searchEnterParam");
        if (searchEnterParam.getIntermediatePrefetch() || !C1168140gOX.LJIIJJI(searchEnterParam) || SearchTransferFeedPrefetchMap.INSTANCE.LIZ()) {
            return false;
        }
        cancel();
        LJI = LJFF.incrementAndGet();
        AhaUtil.Companion.getClass();
        Context context = C840820Wrt.LIZJ();
        int iLIZIZ = C1865690yXc.LIZIZ(C553640Lgl.LIZIZ(context));
        Intrinsics.checkNotNullParameter(context, "context");
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("gid", searchEnterParam.getGroupId()), TuplesKt.to("screenWidth", Integer.valueOf(Integer.valueOf(iLIZIZ).intValue())), TuplesKt.to("screenHeight", Integer.valueOf(Integer.valueOf(C1865690yXc.LIZIZ(UIUtils.getScreenHeight(context))).intValue())), TuplesKt.to("enter_from", searchEnterParam.getEnterSearchFrom()), TuplesKt.to("feed_total_play_duration", C1167410gNM.LIZIZ(searchEnterParam)), TuplesKt.to("search_session_id", new C1170670gSc(LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(787)))), TuplesKt.to("history_search_query", new C1170670gSc(LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(searchEnterParam, 946)))));
        for (Map.Entry entry : ((Map) LJIIJ.getValue()).entrySet()) {
            final String str2 = (String) entry.getKey();
            C1169580gQr c1169580gQr = (C1169580gQr) entry.getValue();
            if (str != null && IMExtensionsKt.isNonNullOrEmpty(c1169580gQr.LIZJ)) {
                z = true;
            } else {
                z = false;
            }
            SearchApi.RealApi realApiLIZ = SearchApi.LIZ();
            String str3 = c1169580gQr.LIZ;
            Map<String, Object> mapLIZIZ = LIZIZ(c1169580gQr.LIZIZ, mapMapOf);
            if (z) {
                mapLIZIZ.put("is_prefetch", 1);
            }
            Call<String> callPostAsCall = realApiLIZ.postAsCall(str3, mapLIZIZ);
            LJIIIIZZ.put(str2, Long.valueOf(System.currentTimeMillis()));
            final int i = LJI;
            callPostAsCall.enqueue(new Callback<String>() { // from class: X.0gQt
                /* JADX WARN: Removed duplicated region for block: B:21:0x0090  */
                @Override // com.bytedance.retrofit2.Callback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onFailure(com.bytedance.retrofit2.Call<java.lang.String> r7, java.lang.Throwable r8) {
                    /*
                        r6 = this;
                        int r1 = r1
                        int r0 = com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher.LJI
                        if (r1 == r0) goto L7
                        return
                    L7:
                        java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Long> r5 = com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher.LJIIIZ
                        java.lang.String r2 = r2
                        long r0 = java.lang.System.currentTimeMillis()
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        r5.put(r2, r0)
                        com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher r0 = com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher.LIZIZ
                        java.lang.String r4 = r2
                        X.0gQp r1 = new X.0gQp
                        r2 = 1
                        r3 = 0
                        r1.<init>(r2, r3, r3)
                        X.0gQu r0 = new X.0gQu
                        r0.<init>(r4, r1)
                        com.ss.android.ugc.aweme.base.utils.ThreadUtils.LIZIZ(r0)
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "prefetch failed, scene: "
                        r1.append(r0)
                        java.lang.String r0 = r2
                        r1.append(r0)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r0 = "SearchPrefetcher"
                        X.C1181120gjT.LIZJ(r0, r1, r8)
                        java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.retrofit2.Call<?>> r1 = com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher.LJII
                        java.lang.String r0 = r2
                        r1.remove(r0)
                        boolean r0 = com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher.LJIILIIL
                        if (r0 != 0) goto L8f
                        com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher.LJIILIIL = r2
                        java.lang.String r2 = com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher.LJIIJJI
                        com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher.LJIIL
                        if (r0 == 0) goto L57
                        java.lang.String r3 = r0.getEnterSearchFrom()
                    L57:
                        if (r2 == 0) goto L62
                        Y.ACallableS5S2000000_26 r1 = new Y.ACallableS5S2000000_26
                        r0 = 0
                        r1.<init>(r3, r2, r0)
                        bolts.Task.callInBackground(r1)
                    L62:
                        java.lang.String r4 = r2
                        java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Long> r0 = com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher.LJIIIIZZ
                        java.lang.Object r1 = r0.get(r4)
                        java.lang.Long r1 = (java.lang.Long) r1
                        if (r1 == 0) goto L90
                        java.lang.String r0 = r2
                        long r2 = r1.longValue()
                        java.lang.Object r0 = r5.get(r0)
                        java.lang.Long r0 = (java.lang.Long) r0
                        if (r0 == 0) goto L90
                        long r0 = r0.longValue()
                        long r0 = r0 - r2
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        if (r0 == 0) goto L90
                        long r1 = r0.longValue()
                    L8b:
                        r0 = 0
                        com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher.LIZLLL(r0, r1, r4)
                    L8f:
                        return
                    L90:
                        r1 = -1
                        goto L8b
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1169600gQt.onFailure(com.bytedance.retrofit2.Call, java.lang.Throwable):void");
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<String> call, SsResponse<String> ssResponse) {
                    String strBody;
                    Long lValueOf;
                    Object next;
                    Long lValueOf2;
                    if (i != SearchIntermediatePrefetcher.LJI) {
                        return;
                    }
                    ConcurrentHashMap<String, Long> concurrentHashMap = SearchIntermediatePrefetcher.LJIIIZ;
                    concurrentHashMap.put(str2, Long.valueOf(System.currentTimeMillis()));
                    String value = null;
                    if (ssResponse != null) {
                        strBody = ssResponse.body();
                    } else {
                        strBody = null;
                    }
                    long jLongValue = -1;
                    if (strBody == null) {
                        SearchIntermediatePrefetcher searchIntermediatePrefetcher = SearchIntermediatePrefetcher.LIZIZ;
                        ThreadUtils.LIZIZ(new RunnableC1169610gQu(str2, new C1169560gQp(2, null, null)));
                        String str4 = str2;
                        Long l = SearchIntermediatePrefetcher.LJIIIIZZ.get(str4);
                        if (l != null) {
                            String str5 = str2;
                            long jLongValue2 = l.longValue();
                            Long l2 = concurrentHashMap.get(str5);
                            if (l2 != null && (lValueOf2 = Long.valueOf(l2.longValue() - jLongValue2)) != null) {
                                jLongValue = lValueOf2.longValue();
                            }
                        }
                        SearchIntermediatePrefetcher.LIZLLL(0, jLongValue, str4);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("prefetch empty, scene: ");
                        sb.append(str2);
                        C1181120gjT.LIZJ("SearchPrefetcher", StringBuilderCache.release(sb), null);
                    } else {
                        List<Header> listHeaders = ssResponse.headers();
                        if (listHeaders != null) {
                            Iterator<T> it = listHeaders.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (Intrinsics.areEqual(((Header) next).getName(), "x-tt-logid")) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            Header header = (Header) next;
                            if (header != null) {
                                value = header.getValue();
                            }
                        }
                        SearchIntermediatePrefetcher searchIntermediatePrefetcher2 = SearchIntermediatePrefetcher.LIZIZ;
                        ThreadUtils.LIZIZ(new RunnableC1169610gQu(str2, new C1169560gQp(0, strBody, value)));
                        String str6 = str2;
                        Long l3 = SearchIntermediatePrefetcher.LJIIIIZZ.get(str6);
                        if (l3 != null) {
                            String str7 = str2;
                            long jLongValue3 = l3.longValue();
                            Long l4 = SearchIntermediatePrefetcher.LJIIIZ.get(str7);
                            if (l4 != null && (lValueOf = Long.valueOf(l4.longValue() - jLongValue3)) != null) {
                                jLongValue = lValueOf.longValue();
                            }
                        }
                        SearchIntermediatePrefetcher.LIZLLL(1, jLongValue, str6);
                    }
                    SearchIntermediatePrefetcher.LJII.remove(str2);
                }
            });
            LJII.put(str2, callPostAsCall);
        }
        LJIIJJI = str;
        LJIIL = searchEnterParam;
        searchEnterParam.setIntermediatePrefetch(true);
        String enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        if (str != null) {
            Task.callInBackground(new ACallableS5S2000000_26(enterSearchFrom, str, 1));
        }
        return true;
    }

    public static void LIZLLL(final int i, final long j, String str) {
        if (str != null && Intrinsics.areEqual(str, "guessYouWantSeeInfo")) {
            Task.callInBackground(new Callable() { // from class: X.0gQw
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C1169640gQx c1169640gQx = InterfaceC1169670gR0.LIZ;
                    int i2 = i;
                    long j2 = j;
                    c1169640gQx.getClass();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("touch_prefetch_api_cost_time", j2);
                    eventMapBuilderNewBuilder.appendParam("touch_prefetch_api_is_success", i2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("search_intermediate_feed_prefetch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.prefetch.ISearchPrefetcher", "com.ss.android.ugc.aweme.search.prefetch.ISearchPrefetcher$Companion", "sendIntermediatePrefetchFeedMob", "(IJ)V", "0");
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
