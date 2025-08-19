package com.bytedance.locallife.biz.fmp;

import X.C02A8;
import X.C1015710cQg;
import X.C1015720cQh;
import X.C1015750cQk;
import X.InterfaceC1015310cQ2;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS16S1101000_12;
import kotlin.jvm.internal.ALambdaS25S0000100_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class PoiChainDurationMonitor {
    public final String LIZ;
    public final long LIZIZ;
    public final ConcurrentHashMap<String, String> LIZJ;
    public final ConcurrentHashMap<String, Object> LIZLLL;
    public final Map<String, String> LJ;
    public final List<C1015750cQk> LJFF;
    public final List<C1015750cQk> LJI;
    public C1015750cQk LJII;
    public C1015750cQk LJIIIIZZ;
    public boolean LJIIIZ;
    public Map<String, String> LJIIJ;
    public final C1015720cQh LJIIJJI;
    public boolean LJIIL;

    public PoiChainDurationMonitor() {
        throw null;
    }

    public final Pair<Integer, Integer> LIZLLL() {
        int i = 0;
        int i2 = 0;
        for (C1015750cQk c1015750cQk : this.LJI) {
            if (((ConcurrentHashMap) c1015750cQk.LIZIZ).containsKey("type")) {
                if (Intrinsics.areEqual(((ConcurrentHashMap) c1015750cQk.LIZIZ).get("type"), "0")) {
                    i2++;
                } else if (Intrinsics.areEqual(((ConcurrentHashMap) c1015750cQk.LIZIZ).get("type"), ProfileManager.VERSION)) {
                    i++;
                }
            }
        }
        return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final String LIZIZ(long j) {
        Map linkedHashMap;
        Object obj = this.LIZLLL.get("card_tags");
        if (!TypeIntrinsics.isMutableMap(obj) || (linkedHashMap = (Map) obj) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((Number) entry.getValue()).longValue() <= j) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(MapsKt___MapsKt.toList(linkedHashMap2), new Comparator() { // from class: X.02Bo
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues((Long) ((Pair) t2).getSecond(), (Long) ((Pair) t3).getSecond());
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList.add(((Pair) it.next()).getFirst());
        }
        String strLIZJ = C02A8.LIZJ(arrayList);
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "toJson(cardTagsInFmp)");
        return strLIZJ;
    }

    public final void LIZJ(long j) {
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.LJI, (Function1) new ALambdaS25S0000100_23(j, 0));
        ArrayList arrayList = new ArrayList();
        List<C1015750cQk> list = this.LJI;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C1015750cQk c1015750cQk : list) {
            Object obj = ((ConcurrentHashMap) c1015750cQk.LIZIZ).get("name");
            Object arrayList2 = linkedHashMap.get(obj);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(obj, arrayList2);
            }
            ((List) arrayList2).add(c1015750cQk);
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith((Iterable) ((Map.Entry) it.next()).getValue(), new Comparator() { // from class: X.0cQi
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    long j2;
                    C1015750cQk c1015750cQk2 = (C1015750cQk) obj2;
                    C1015750cQk c1015750cQk3 = (C1015750cQk) obj3;
                    long j3 = 0;
                    if (c1015750cQk3 != null) {
                        j2 = c1015750cQk3.LIZ;
                    } else {
                        j2 = 0;
                    }
                    if (c1015750cQk2 != null) {
                        j3 = c1015750cQk2.LIZ;
                    }
                    return (int) (j2 - j3);
                }
            });
            if (!listSortedWith.isEmpty()) {
                arrayList.add(listSortedWith.get(0));
            }
        }
        ((ArrayList) this.LJI).clear();
        ((ArrayList) this.LJI).addAll(arrayList);
    }

    public final void LJ(C1015750cQk event) {
        Object next;
        Intrinsics.checkNotNullParameter(event, "event");
        synchronized (this) {
            if (this.LJIIL) {
                return;
            }
            if (event.LIZLLL) {
                Iterator it = ((ArrayList) this.LJFF).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        C1015750cQk c1015750cQk = (C1015750cQk) next;
                        if (Intrinsics.areEqual(c1015750cQk.LIZJ, event.LIZJ) && (!Intrinsics.areEqual(event.LIZJ, "poi_card_fill") || Intrinsics.areEqual(((ConcurrentHashMap) c1015750cQk.LIZIZ).get("name"), ((ConcurrentHashMap) event.LIZIZ).get("name")))) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (((C1015750cQk) next) != null) {
                    return;
                }
            }
            if (Intrinsics.areEqual("poi_card_fill", event.LIZJ) && this.LJII != null) {
                if (!this.LJIIIZ) {
                    ((ArrayList) this.LJI).add(event);
                }
                return;
            }
            if (Intrinsics.areEqual("poi_fmp_complete", event.LIZJ) && StringsKt__StringsJVMKt.equals$default((String) ((ConcurrentHashMap) event.LIZIZ).get("is_new"), ProfileManager.VERSION, false, 2, null)) {
                this.LJIIIZ = true;
                LIZJ(event.LIZ);
                Pair<Integer, Integer> pairLIZLLL = LIZLLL();
                Iterator it2 = ((ArrayList) this.LJI).iterator();
                while (it2.hasNext()) {
                    LJFF((C1015750cQk) it2.next(), null);
                }
                ((ArrayList) this.LJI).clear();
                String strLIZIZ = LIZIZ(event.LIZ);
                LJFF(event, new ALambdaS16S1101000_12((Pair) pairLIZLLL, (Pair<Integer, Integer>) strLIZIZ, (String) strLIZIZ.hashCode(), 1));
                return;
            }
            if (Intrinsics.areEqual("poi_content_fill_start", event.LIZJ)) {
                this.LJII = event;
            }
            LJFF(event, null);
        }
    }

    public final void LJI(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        this.LJIIJJI.LIZ(eventName, map);
    }

    public final void LJII(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            this.LIZJ.put(key, str);
        }
    }

    public final void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((ConcurrentHashMap) this.LJ).put(key, value);
    }

    public final void LJFF(C1015750cQk c1015750cQk, Function1<? super Map<String, String>, Unit> function1) {
        long j;
        long j2;
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (function1 != null) {
            function1.invoke(linkedHashMap);
        }
        linkedHashMap.put("session_id", this.LIZ);
        linkedHashMap.put("total_duration", String.valueOf(c1015750cQk.LIZ - this.LIZIZ));
        C1015750cQk c1015750cQk2 = this.LJIIIIZZ;
        if (c1015750cQk2 != null) {
            linkedHashMap.put("last_event", c1015750cQk2.LIZJ);
            j = c1015750cQk.LIZ;
            j2 = c1015750cQk2.LIZ;
        } else {
            j = c1015750cQk.LIZ;
            j2 = this.LIZIZ;
        }
        long j3 = j - j2;
        String str = c1015750cQk.LIZJ;
        if (!Intrinsics.areEqual(str, "poi_page_create") && !Intrinsics.areEqual(str, "poi_request_send") && !Intrinsics.areEqual(str, "poi_request_cost") && !Intrinsics.areEqual(str, "poi_request_finish") && !Intrinsics.areEqual(str, "poi_content_fill_start") && !Intrinsics.areEqual(str, "poi_fmp_complete")) {
            z = false;
        } else {
            z = true;
        }
        if (z && (!Intrinsics.areEqual(c1015750cQk.LIZJ, "poi_fmp_complete") || StringsKt__StringsJVMKt.equals$default((String) ((ConcurrentHashMap) c1015750cQk.LIZIZ).get("is_new"), ProfileManager.VERSION, false, 2, null))) {
            this.LJIIIIZZ = c1015750cQk;
        }
        ((ArrayList) this.LJFF).add(c1015750cQk);
        linkedHashMap.put("last_duration", String.valueOf(j3));
        HostServiceUtilsKt.LJIIZILJ().LJIIJJI();
        for (Map.Entry entry : ((ConcurrentHashMap) c1015750cQk.LIZIZ).entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        if (Intrinsics.areEqual(c1015750cQk.LIZJ, "poi_fmp_complete") && Intrinsics.areEqual(linkedHashMap.get("is_page_fmp"), ProfileManager.VERSION)) {
            this.LJIIJ = linkedHashMap;
        }
        this.LJIIJJI.LIZ(c1015750cQk.LIZJ, linkedHashMap);
    }

    public PoiChainDurationMonitor(String page, String sessionId, long j, ConcurrentHashMap mPublicProps) {
        ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(mPublicProps, "mPublicProps");
        this.LIZ = sessionId;
        this.LIZIZ = j;
        this.LIZJ = mPublicProps;
        this.LIZLLL = concurrentHashMap;
        this.LJ = new ConcurrentHashMap();
        this.LJFF = new ArrayList();
        this.LJI = new ArrayList();
        InterfaceC1015310cQ2 interfaceC1015310cQ2 = new InterfaceC1015310cQ2() { // from class: X.0cQR
            @Override // X.InterfaceC1015310cQ2
            public final void LIZ(Context context, C1014730cP6 trackModel) throws JSONException {
                Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                for (Map.Entry<String, String> entry : this.LIZ.LIZJ.entrySet()) {
                    trackModel.LIZIZ.put(entry.getKey(), entry.getValue());
                }
                trackModel.LIZIZ.put("extra_json", C02A8.LIZJ(this.LIZ.LIZLLL));
                InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Event Name: ");
                sb.append(trackModel.LIZ);
                sb.append(", ");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("eventName", trackModel.LIZ);
                    jSONObject.put("params", trackModel.LIZIZ.toJson());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.etkit.TrackModel", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
                }
                sb.append(jSONObject);
                interfaceC1912620zlJLJIIIIZZ.LJII("PoiChainDurationMonitor", StringBuilderCache.release(sb));
            }
        };
        InterfaceC1015310cQ2 interfaceC1015310cQ22 = new InterfaceC1015310cQ2() { // from class: X.0cP7
            public final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"total_duration", "last_duration"});
            public final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"extra_json", "biz_code", "dito_page_entity_id", "is_new", "type", "is_location_permission_open", "page"});

            @Override // X.InterfaceC1015310cQ2
            public final void LIZ(Context context, C1014730cP6 trackModel) {
                Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                if (Intrinsics.areEqual(trackModel.LIZ, "poi_fmp_complete")) {
                    try {
                        InterfaceC1014750cP8 interfaceC1014750cP8LJIIIZ = HostServiceUtilsKt.LJIIIZ();
                        String str = trackModel.LIZ;
                        JSONObject jSONObject = new JSONObject();
                        for (String str2 : this.LIZIZ) {
                            Object obj = trackModel.LIZIZ.get(str2);
                            if (obj != null) {
                                jSONObject.put(str2, obj);
                            }
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        for (String str3 : this.LIZ) {
                            Object obj2 = trackModel.LIZIZ.get(str3);
                            if (obj2 != null && (obj2 instanceof String)) {
                                jSONObject2.put(str3, Integer.parseInt((String) obj2));
                            }
                        }
                        interfaceC1014750cP8LJIIIZ.LIZ(str, jSONObject, jSONObject2);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.biz.fmp.PoiChainDurationMonitor$reportFmpCompleteToSlardarInterceptor$1", "pr", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        };
        C1015710cQg c1015710cQg = new C1015710cQg(null);
        ((ArrayList) c1015710cQg.LIZIZ).add(interfaceC1015310cQ2);
        ((ArrayList) c1015710cQg.LIZIZ).add(interfaceC1015310cQ22);
        this.LJIIJJI = c1015710cQg.LIZ();
        mPublicProps.put("page", page);
    }
}
