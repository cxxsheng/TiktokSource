package com.ss.android.ugc.aweme.mob;

import X.C1001050c32;
import X.C1001060c33;
import X.C1015700cQf;
import X.InterfaceC1002360c59;
import Y.AComparatorS792S0100000_6;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.alog.middleware.ALogService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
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
import kotlin.jvm.internal.AFLambdaS436S0000000_23;
import kotlin.jvm.internal.ALambdaS16S1101000_12;
import kotlin.jvm.internal.ALambdaS25S0000100_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class PoiChainDurationMonitor {
    public final String LIZ;
    public final long LIZIZ;
    public final ConcurrentHashMap<String, String> LIZJ;
    public final ConcurrentHashMap<String, Object> LIZLLL;
    public final Map<String, String> LJ;
    public final List<C1015700cQf> LJFF;
    public final List<C1015700cQf> LJI;
    public C1015700cQf LJII;
    public C1015700cQf LJIIIIZZ;
    public boolean LJIIIZ;
    public final C1001060c33 LJIIJ;
    public boolean LJIIJJI;

    public PoiChainDurationMonitor() {
        throw null;
    }

    public final Pair<Integer, Integer> LIZJ() {
        int i = 0;
        int i2 = 0;
        for (C1015700cQf c1015700cQf : this.LJI) {
            if (((ConcurrentHashMap) c1015700cQf.LIZIZ).containsKey("type")) {
                if (Intrinsics.areEqual(((ConcurrentHashMap) c1015700cQf.LIZIZ).get("type"), "0")) {
                    i2++;
                } else if (Intrinsics.areEqual(((ConcurrentHashMap) c1015700cQf.LIZIZ).get("type"), ProfileManager.VERSION)) {
                    i++;
                }
            }
        }
        return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final String LIZ(long j) {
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
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(MapsKt___MapsKt.toList(linkedHashMap2), new Comparator() { // from class: X.02C1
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
        String json = GsonUtil.toJson(arrayList);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final void LIZIZ(long j) {
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.LJI, (Function1) new ALambdaS25S0000100_23(j, 1));
        ArrayList arrayList = new ArrayList();
        List<C1015700cQf> list = this.LJI;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C1015700cQf c1015700cQf : list) {
            Object obj = ((ConcurrentHashMap) c1015700cQf.LIZIZ).get("name");
            Object arrayList2 = linkedHashMap.get(obj);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(obj, arrayList2);
            }
            ((List) arrayList2).add(c1015700cQf);
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith((Iterable) ((Map.Entry) it.next()).getValue(), new AComparatorS792S0100000_6(AFLambdaS436S0000000_23.get$arr$(34), 0));
            if (!listSortedWith.isEmpty()) {
                arrayList.add(listSortedWith.get(0));
            }
        }
        ((ArrayList) this.LJI).clear();
        ((ArrayList) this.LJI).addAll(arrayList);
    }

    public final void LIZLLL(C1015700cQf event) {
        Object next;
        Intrinsics.checkNotNullParameter(event, "event");
        synchronized (this) {
            if (this.LJIIJJI) {
                return;
            }
            if (event.LIZLLL) {
                Iterator it = ((ArrayList) this.LJFF).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        C1015700cQf c1015700cQf = (C1015700cQf) next;
                        if (Intrinsics.areEqual(c1015700cQf.LIZJ, event.LIZJ) && (!Intrinsics.areEqual(event.LIZJ, "poi_card_fill") || Intrinsics.areEqual(((ConcurrentHashMap) c1015700cQf.LIZIZ).get("name"), ((ConcurrentHashMap) event.LIZIZ).get("name")))) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (((C1015700cQf) next) != null) {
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
                LIZIZ(event.LIZ);
                Pair<Integer, Integer> pairLIZJ = LIZJ();
                Iterator it2 = ((ArrayList) this.LJI).iterator();
                while (it2.hasNext()) {
                    LJ((C1015700cQf) it2.next(), null);
                }
                ((ArrayList) this.LJI).clear();
                String strLIZ = LIZ(event.LIZ);
                LJ(event, new ALambdaS16S1101000_12((Pair) pairLIZJ, (Pair<Integer, Integer>) strLIZ, (String) strLIZ.hashCode(), 7));
                return;
            }
            if (Intrinsics.areEqual("poi_content_fill_start", event.LIZJ)) {
                this.LJII = event;
            }
            LJ(event, null);
        }
    }

    public final void LJFF(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            this.LIZJ.put(key, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5 A[LOOP:0: B:28:0x009f->B:30:0x00a5, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C1015700cQf r9, kotlin.jvm.functions.Function1<? super java.util.Map<java.lang.String, java.lang.String>, kotlin.Unit> r10) {
        /*
            r8 = this;
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            if (r10 == 0) goto La
            r10.invoke(r3)
        La:
            java.lang.String r1 = "session_id"
            java.lang.String r0 = r8.LIZ
            r3.put(r1, r0)
            long r4 = r9.LIZ
            long r0 = r8.LIZIZ
            long r4 = r4 - r0
            java.lang.String r1 = "total_duration"
            java.lang.String r0 = java.lang.String.valueOf(r4)
            r3.put(r1, r0)
            java.lang.String r4 = ""
            int r0 = r4.length()
            r6 = 0
            if (r0 != 0) goto Lb7
            X.0cQf r1 = r8.LJIIIIZZ
            if (r1 != 0) goto Ld7
            long r4 = r9.LIZ
            long r0 = r8.LIZIZ
        L30:
            long r4 = r4 - r0
            java.lang.String r2 = r9.LIZJ
            java.lang.String r0 = "poi_page_create"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            java.lang.String r1 = "poi_fmp_complete"
            if (r0 != 0) goto L63
            java.lang.String r0 = "poi_request_send"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L63
            java.lang.String r0 = "poi_request_cost"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L63
            java.lang.String r0 = "poi_request_finish"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L63
            java.lang.String r0 = "poi_content_fill_start"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L63
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r0 == 0) goto L83
        L63:
            java.lang.String r0 = r9.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L81
            java.util.Map<java.lang.String, java.lang.String> r1 = r9.LIZIZ
            java.lang.String r0 = "is_new"
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.Object r7 = r1.get(r0)
            java.lang.String r7 = (java.lang.String) r7
            r2 = 2
            r1 = 0
            java.lang.String r0 = "1"
            boolean r0 = kotlin.text.StringsKt.equals$default(r7, r0, r6, r2, r1)
            if (r0 == 0) goto L83
        L81:
            r8.LJIIIIZZ = r9
        L83:
            java.util.List<X.0cQf> r0 = r8.LJFF
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r9)
            java.lang.String r1 = "last_duration"
            java.lang.String r0 = java.lang.String.valueOf(r4)
            r3.put(r1, r0)
            java.util.Map<java.lang.String, java.lang.String> r0 = r9.LIZIZ
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L9f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Le4
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            r3.put(r1, r0)
            goto L9f
        Lb7:
            java.util.List<X.0cQf> r1 = r8.LJFF
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r0 = r1.size()
            java.util.ListIterator r2 = r1.listIterator(r0)
        Lc3:
            boolean r0 = r2.hasPrevious()
            if (r0 == 0) goto Lec
            java.lang.Object r1 = r2.previous()
            X.0cQf r1 = (X.C1015700cQf) r1
            java.lang.String r0 = r1.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto Lc3
        Ld7:
            java.lang.String r2 = r1.LIZJ
            java.lang.String r0 = "last_event"
            r3.put(r0, r2)
            long r4 = r9.LIZ
            long r0 = r1.LIZ
            goto L30
        Le4:
            X.0c33 r1 = r8.LJIIJ
            java.lang.String r0 = r9.LIZJ
            r1.LIZ(r0, r3)
            return
        Lec:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = "List contains no element matching the predicate."
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mob.PoiChainDurationMonitor.LJ(X.0cQf, kotlin.jvm.functions.Function1):void");
    }

    public PoiChainDurationMonitor(String page, String sessionId, long j, ConcurrentHashMap mPublicProps, int i) {
        ConcurrentHashMap<String, Object> mExtraPublicProps;
        sessionId = (i & 2) != 0 ? UUID.randomUUID().toString() : sessionId;
        j = (i & 4) != 0 ? SystemClock.elapsedRealtime() : j;
        mPublicProps = (i & 8) != 0 ? new ConcurrentHashMap() : mPublicProps;
        if ((i & 16) != 0) {
            mExtraPublicProps = new ConcurrentHashMap<>();
        } else {
            mExtraPublicProps = null;
        }
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(mPublicProps, "mPublicProps");
        Intrinsics.checkNotNullParameter(mExtraPublicProps, "mExtraPublicProps");
        this.LIZ = sessionId;
        this.LIZIZ = j;
        this.LIZJ = mPublicProps;
        this.LIZLLL = mExtraPublicProps;
        this.LJ = new ConcurrentHashMap();
        this.LJFF = new ArrayList();
        this.LJI = new ArrayList();
        InterfaceC1002360c59 interfaceC1002360c59 = new InterfaceC1002360c59() { // from class: X.0cQU
            @Override // X.InterfaceC1002360c59
            public final void LIZ(Context context, C1002320c55 trackModel) {
                Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                for (Map.Entry<String, String> entry : this.LIZ.LIZJ.entrySet()) {
                    trackModel.LIZIZ.put(entry.getKey(), entry.getValue());
                }
                trackModel.LIZIZ.put("extra_json", GsonUtil.toJson(this.LIZ.LIZLLL));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Event Name: ");
                sb.append(trackModel.LIZ);
                sb.append(", ");
                sb.append(FormatExtensionKtKt.toJSONObject(trackModel));
                ALogService.LIZLLL("PoiChainDurationMonitor", StringBuilderCache.release(sb));
            }
        };
        InterfaceC1002360c59 interfaceC1002360c592 = new InterfaceC1002360c59() { // from class: X.0cOX
            public final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"total_duration", "last_duration"});
            public final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"extra_json", "biz_code", "dito_page_entity_id", "is_new", "type", "is_location_permission_open", "page"});

            @Override // X.InterfaceC1002360c59
            public final void LIZ(Context context, C1002320c55 trackModel) {
                Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                if (Intrinsics.areEqual(trackModel.LIZ, "poi_fmp_complete")) {
                    try {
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
                        ApmAgent.monitorEvent(str, jSONObject, jSONObject2, null);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mob.PoiChainDurationMonitor$reportFmpCompleteToSlardarInterceptor$1", "pr", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        };
        C1001050c32 c1001050c32 = new C1001050c32(null);
        c1001050c32.LIZ(interfaceC1002360c59);
        c1001050c32.LIZ(interfaceC1002360c592);
        this.LJIIJ = c1001050c32.LIZIZ();
        mPublicProps.put("page", page);
    }
}
