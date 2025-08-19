package com.ss.android.ugc.aweme.search.monitor;

import X.AbstractC1213440hZb;
import X.AbstractC779530UbE;
import X.C0URQ;
import X.C0Z65;
import X.C0Z7E;
import X.C0Z83;
import X.C0Z8N;
import X.C0Z9N;
import X.C1178580gfN;
import X.C1186340grt;
import X.C1212870hYg;
import X.C1213370hZU;
import X.C1213380hZV;
import X.C1213430hZa;
import X.C1213450hZc;
import X.C1213480hZf;
import X.C1213500hZh;
import X.C1213540hZl;
import X.C2380391I0c;
import X.C2380551I0s;
import X.C2380591I0w;
import X.C900590ZEo;
import X.InterfaceC1170510gSM;
import X.InterfaceC1213390hZW;
import X.InterfaceC1213420hZZ;
import Y.AConsumerS113S0100000_26;
import Y.ASListenerS16S0100000_26;
import android.content.Context;
import android.os.SystemClock;
import android.util.LruCache;
import android.view.Window;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.discover.absettings.SearchDoFrameOptExp;
import com.ss.android.ugc.aweme.discover.lynx.abtest.SearchLynxTraceOptimize;
import com.ss.android.ugc.aweme.performance.ISearchDoFrameService;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.monitor.experiment.SearchFastSlowSlideAB;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchFluencyMonitor extends AbstractC779530UbE {
    public static final /* synthetic */ int x = 0;
    public Long c;
    public Long d;
    public Long e;
    public int g;
    public JsonObject h;
    public Window k;
    public C2380391I0c l;

    /* renamed from: m, reason: collision with root package name */
    public final C1213370hZU f12139m;
    public int n;
    public C1213540hZl o;
    public String p;
    public Disposable q;
    public C1213380hZV r;
    public C0Z8N s;

    /* renamed from: t, reason: collision with root package name */
    public final SearchFastSlowSlideMonitor f12140t;
    public Boolean u;
    public int v;
    public final ConcurrentHashMap<String, String> w;
    public final ArrayList<InterfaceC1213420hZZ<?>> b = new ArrayList<>();
    public boolean f = true;
    public String i = "";
    public String j = "";

    public final void el1() {
        this.f = true;
        this.d = Long.valueOf(SystemClock.uptimeMillis());
        this.g++;
    }

    public SearchFluencyMonitor() {
        C1213370hZU c1213370hZU = new C1213370hZU();
        this.f12139m = c1213370hZU;
        this.f12140t = c1213370hZU.LJIIIZ;
        this.w = new ConcurrentHashMap<>();
    }

    public final Set<C0URQ> Yk1() {
        InterfaceC1213420hZZ<?> next;
        C2380591I0w c2380591I0w;
        LruCache<C0URQ, Boolean> lruCache;
        Map<C0URQ, Boolean> mapSnapshot;
        Set<C0URQ> setKeySet;
        Iterator<InterfaceC1213420hZZ<?>> it = this.b.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!(next instanceof C2380591I0w));
        if (!(next instanceof C2380591I0w) || (c2380591I0w = (C2380591I0w) next) == null || (lruCache = c2380591I0w.d) == null || (mapSnapshot = lruCache.snapshot()) == null || (setKeySet = mapSnapshot.keySet()) == null) {
            Set<C0URQ> setEmptySet = Collections.emptySet();
            Intrinsics.checkNotNullExpressionValue(setEmptySet, "emptySet(...)");
            return setEmptySet;
        }
        return setKeySet;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.s = null;
        this.k = null;
        Disposable disposable = this.q;
        if (disposable != null) {
            disposable.dispose();
        }
        this.q = null;
        Iterator<InterfaceC1213420hZZ<?>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().EZ();
        }
        this.b.clear();
    }

    public final void stop() {
        String str;
        Long l = this.c;
        if (l != null) {
            final long jLongValue = l.longValue();
            final C1213380hZV c1213380hZV = this.r;
            if (c1213380hZV == null) {
                return;
            }
            this.r = null;
            ArrayList<InterfaceC1213420hZZ<?>> arrayList = this.b;
            final ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator<InterfaceC1213420hZZ<?>> it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(it.next().EZ());
            }
            final long jUptimeMillis = SystemClock.uptimeMillis() - jLongValue;
            this.c = null;
            c1213380hZV.LIZ = this.f;
            c1213380hZV.LIZIZ = this.g;
            C1213370hZU c1213370hZU = this.f12139m;
            c1213380hZV.LIZJ = c1213370hZU.LIZ;
            c1213380hZV.LIZLLL = c1213370hZU.LIZIZ;
            c1213380hZV.LJ = c1213370hZU.LIZJ;
            c1213380hZV.LJFF = c1213370hZU.LIZLLL;
            c1213380hZV.LJIIL = this.p;
            this.p = null;
            if (SearchLynxTraceOptimize.LIZ()) {
                C1186340grt.LIZLLL("search_scroll");
            }
            C1213370hZU c1213370hZU2 = this.f12139m;
            float fAbs = Math.abs(c1213370hZU2.LIZ);
            long j = c1213370hZU2.LIZIZ;
            float fAbs2 = Math.abs(c1213370hZU2.LIZJ);
            long j2 = c1213370hZU2.LIZLLL;
            long j3 = c1213370hZU2.LJII;
            float f = c1213370hZU2.LIZ;
            float f2 = c1213370hZU2.LIZJ;
            if (f <= 0.0f && (f < 0.0f || f2 < 0.0f)) {
                str = "up";
            } else {
                str = "down";
            }
            c1213370hZU2.LJIIIIZZ = new C1212870hYg(str, c1213370hZU2.LJI, fAbs, j, j3, fAbs2, j2);
            c1213370hZU2.LIZ();
            Task.callInBackground(new Callable() { // from class: X.0hZe
                /* JADX WARN: Code restructure failed: missing block: B:86:0x0319, code lost:
                
                    if (r11 == false) goto L91;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:87:0x031b, code lost:
                
                    r1 = java.lang.System.currentTimeMillis();
                    r3 = X.C2380491I0m.LIZ(r1, r7);
                    r0.put("scroll_id", r1);
                    r0.put("jank_reason", r3.LIZ.getKey());
                    r1 = r3.LIZJ;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:88:0x0337, code lost:
                
                    if (r1 == null) goto L90;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:89:0x0339, code lost:
                
                    r6 = r1.getValue();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:90:0x033d, code lost:
                
                    r0.put("jank_blame_segment", r6);
                    r0.put("cause_jank_card_name", r3.LIZLLL);
                    r0.put("cause_jank_create_card_name", r3.LJFF);
                    r0.put("cause_jank_cost", r3.LIZIZ);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:91:0x0355, code lost:
                
                    r3 = ((java.util.LinkedHashMap) r5.a).entrySet().iterator();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:93:0x0365, code lost:
                
                    if (r3.hasNext() == false) goto L112;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:94:0x0367, code lost:
                
                    r1 = (java.util.Map.Entry) r3.next();
                    r0.put((java.lang.String) r1.getKey(), r1.getValue());
                 */
                /* JADX WARN: Code restructure failed: missing block: B:96:0x037f, code lost:
                
                    if (com.ss.android.ugc.aweme.discover.lynx.abtest.SearchLynxTraceOptimize.LIZ() == false) goto L98;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:97:0x0381, code lost:
                
                    bolts.Task.call(new Y.ACallableS408S0100000_21(r0, 14), bolts.Task.UI_THREAD_EXECUTOR);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:98:0x038d, code lost:
                
                    com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3("search_list_fluency", r0, "com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor", "com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor", "reportData", "(Ljava/lang/String;JJLjava/util/List;Lcom/ss/android/ugc/aweme/search/monitor/FluencyMonitorEventData;)V", "0");
                 */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object call() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 941
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC1213470hZe.call():java.lang.Object");
                }
            });
            this.f = false;
            ConcurrentHashSet<InterfaceC1170510gSM> concurrentHashSet = C0Z83.LIZ;
            String name = this.j;
            Intrinsics.checkNotNullParameter(name, "name");
            Iterator<InterfaceC1170510gSM> it2 = C0Z83.LIZ.iterator();
            while (it2.hasNext()) {
                InterfaceC1170510gSM next = it2.next();
                if (next != null) {
                    next.LJIILLIIL(name);
                }
            }
        }
    }

    public final void gl1(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.j = str;
    }

    public final void al1(int i) {
        C1213370hZU c1213370hZU = this.f12139m;
        int i2 = this.v;
        SearchFastSlowSlideMonitor searchFastSlowSlideMonitor = c1213370hZU.LJIIIZ;
        if (i2 != 1) {
            if (i2 != 2) {
                searchFastSlowSlideMonitor.getClass();
                if (i2 != 1) {
                    if (i2 != 2) {
                        return;
                    }
                }
            } else {
                searchFastSlowSlideMonitor.LIZIZ += i;
            }
            c1213370hZU.LIZJ += i;
            return;
        }
        searchFastSlowSlideMonitor.LIZ += i;
        c1213370hZU.LIZ += i;
    }

    public final void dl1(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.n = 0;
        C1213430hZa tag = new AbstractC1213440hZb() { // from class: X.0hZa
        };
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.w.put("is_cachalot", "0");
        Object layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null && (layoutManager instanceof C0Z8N)) {
            this.s = (C0Z8N) layoutManager;
        }
        this.u = null;
        this.v = 0;
        this.f12139m.LIZ();
        recyclerView.addOnScrollListener(new ASListenerS16S0100000_26(this, 14));
    }

    public final void bl1(final C0Z65 feedContainer) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(feedContainer, "feedContainer");
        this.n = 1;
        C1213450hZc tag = new AbstractC1213440hZb() { // from class: X.0hZc
        };
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.w.put("is_cachalot", ProfileManager.VERSION);
        C0Z8N c0z8nE = feedContainer.e();
        if (c0z8nE != null) {
            this.s = c0z8nE;
        }
        this.u = null;
        this.v = 0;
        this.f12139m.LIZ();
        if (SearchFastSlowSlideAB.LIZ() && (recyclerView = feedContainer.getRecyclerView()) != null) {
            recyclerView.setOnFlingListener(new RecyclerView.OnFlingListener() { // from class: X.0hZY
                @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
                public final boolean onFling(int i, int i2) {
                    this.LIZ.f12139m.LJIIIZ.LIZLLL = i2;
                    return false;
                }
            });
        }
        feedContainer.J(new C900590ZEo() { // from class: X.0Z40
            @Override // X.C900590ZEo, X.C0ZFA
            public final void onScrollStateChanged(int i) {
                this.b.Zk1(i, new InterfaceC1213390hZW(feedContainer) { // from class: X.0Z3z
                    public final C0Z65 LIZ;

                    @Override // X.InterfaceC1213390hZW
                    public final int LJI() {
                        return this.LIZ.LJI();
                    }

                    @Override // X.InterfaceC1213390hZW
                    public final int LJII() {
                        return this.LIZ.LIZLLL();
                    }

                    @Override // X.InterfaceC1213390hZW
                    public final boolean LJIIIIZZ() {
                        return this.LIZ.g0();
                    }

                    @Override // X.InterfaceC1213390hZW
                    public final int LJIIIZ() {
                        return this.LIZ.getFirstVisibleItemPosition();
                    }

                    @Override // X.InterfaceC1213390hZW
                    public final Context getContext() {
                        Context context = this.LIZ.getView().getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        return context;
                    }

                    @Override // X.InterfaceC1213390hZW
                    public final List<String> LJIIJ() {
                        List<CachalotCard<?>> listLLZZZZ = this.LIZ.LLZZZZ();
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLLZZZZ, 10));
                        Iterator<T> it = listLLZZZZ.iterator();
                        while (it.hasNext()) {
                            String cardTypeName = ((CachalotCard) it.next()).getCardTypeName();
                            if (cardTypeName == null) {
                                cardTypeName = "";
                            }
                            arrayList.add(cardTypeName);
                        }
                        return arrayList;
                    }

                    {
                        Intrinsics.checkNotNullParameter(container, "container");
                        this.LIZ = container;
                    }
                });
            }

            @Override // X.C900590ZEo, X.C0ZFA
            public final void LIZIZ(int i, int i2) {
                this.b.al1(i2);
            }
        });
        this.q = AppMonitor.INSTANCE.getActivityDestoryedOb().subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 539), 35));
        final String str = this.j;
        final ALambdaS956S0100000_19 aLambdaS956S0100000_19 = new ALambdaS956S0100000_19(this, 36);
        feedContainer.p(new C0Z7E(str, aLambdaS956S0100000_19) { // from class: X.0Z8E
            public final String LIZ;
            public final Function2<String, Object, Unit> LIZIZ;
            public C0Z8H LIZJ;

            @Override // X.C0Z7E
            public final void LIZIZ() {
                this.LIZJ = null;
            }

            @Override // X.C0Z7E
            public final void LIZJ(C0Z8D record) {
                Intrinsics.checkNotNullParameter(record, "record");
                String str2 = record.LJ;
                if (str2 != null) {
                    C0Z8F c0z8f = new C0Z8F(this.LIZ, str2, record.LIZ, record.LJIIIIZZ, record.LJIIJ);
                    String str3 = record.LJFF;
                    if (str3 == null) {
                        str3 = "unknown";
                    }
                    c0z8f.LJI = str3;
                    C0Z8G c0z8g = C0Z8G.LIZ;
                    C0Z8G c0z8g2 = C0Z8G.LIZ;
                    CopyOnWriteArraySet<C0Z8M> copyOnWriteArraySet = C0Z8G.LIZIZ;
                    if (!copyOnWriteArraySet.isEmpty()) {
                        if (c0z8f.LIZJ >= 0) {
                            if (C0Z8G.LJFF > 0) {
                                C0Z8G.LJ.add(c0z8f);
                            }
                            Iterator<C0Z8M> it = copyOnWriteArraySet.iterator();
                            while (it.hasNext()) {
                                C0Z8M next = it.next();
                                if (Intrinsics.areEqual(next.Wb(), c0z8f.LIZ) || Intrinsics.areEqual(next.Wb(), "ALL_SCENE")) {
                                    next.uU(c0z8f);
                                }
                            }
                        }
                        C0Z8G.LIZLLL = 0L;
                    }
                }
            }

            /* JADX WARN: Code restructure failed: missing block: B:157:0x0049, code lost:
            
                r16 = -1;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:109:0x01bf  */
            @Override // X.C0Z7E
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJ(X.C0Z8D r25) throws java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 637
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0Z8E.LJ(X.0Z8D):void");
            }

            @Override // X.C0Z7E
            public final void LIZ(long j, long j2) {
                C0Z8H c0z8h = this.LIZJ;
                if (c0z8h != null) {
                    c0z8h.LJIIJ = j2;
                }
            }

            @Override // X.C0Z7E
            public final void LIZLLL(long j, long j2) {
                C0Z8H c0z8h = this.LIZJ;
                if (c0z8h != null) {
                    c0z8h.LJIIL = j2;
                }
            }

            @Override // X.C0Z7E
            public final void LJFF(long j, long j2) {
                C0Z8H c0z8h = this.LIZJ;
                if (c0z8h != null) {
                    c0z8h.LJIIJJI = j2;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(str, "scene");
                Intrinsics.checkNotNullParameter(aLambdaS956S0100000_19, "passThroughMethod");
                this.LIZ = str;
                this.LIZIZ = aLambdaS956S0100000_19;
            }
        });
    }

    public final void fl1(JSONObject jSONObject) throws JSONException {
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        JsonPrimitive asJsonPrimitive;
        try {
            JsonObject jsonObject = this.h;
            if (jsonObject != null && (setEntrySet = jsonObject.entrySet()) != null) {
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    JsonElement jsonElement = (JsonElement) entry.getValue();
                    if (jsonElement != null && jsonElement.isJsonPrimitive() && (asJsonPrimitive = jsonElement.getAsJsonPrimitive()) != null) {
                        if (asJsonPrimitive.isNumber()) {
                            jSONObject.put((String) entry.getKey(), asJsonPrimitive.getAsNumber());
                        } else if (asJsonPrimitive.isBoolean()) {
                            jSONObject.put((String) entry.getKey(), asJsonPrimitive.getAsBoolean());
                        } else if (asJsonPrimitive.isString()) {
                            jSONObject.put((String) entry.getKey(), asJsonPrimitive.getAsString());
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mon.sea146", "puser1ticos", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void hl1(SearchFluencyMonitor searchFluencyMonitor) {
        searchFluencyMonitor.getClass();
        searchFluencyMonitor.r = new C1213380hZV();
        if (searchFluencyMonitor.b.isEmpty()) {
            ArrayList<InterfaceC1213420hZZ<?>> arrayList = searchFluencyMonitor.b;
            arrayList.add(new C2380591I0w(searchFluencyMonitor.k, searchFluencyMonitor.j));
            arrayList.add(new InterfaceC1213420hZZ<C1213500hZh>() { // from class: X.0hZj
                public C1213530hZk a;

                @Override // X.InterfaceC1213420hZZ
                public final void VM() {
                    if (this.a != null) {
                        return;
                    }
                    C1213530hZk c1213530hZk = new C1213530hZk();
                    if (!c1213530hZk.a) {
                        c1213530hZk.a = true;
                        MainThreadMonitor mainThreadMonitor = MainThreadMonitor.LJJII;
                        if (!mainThreadMonitor.LJJIFFI) {
                            mainThreadMonitor.LJI();
                        }
                        mainThreadMonitor.LIZLLL(c1213530hZk);
                    }
                    this.a = c1213530hZk;
                }

                @Override // X.InterfaceC1213420hZZ
                public final C0Z8Q EZ() throws NoSuchFieldException, SecurityException {
                    C1213530hZk c1213530hZk = this.a;
                    if (c1213530hZk == null) {
                        return null;
                    }
                    this.a = null;
                    if (!c1213530hZk.a) {
                        return null;
                    }
                    c1213530hZk.a = false;
                    MainThreadMonitor.LJJII.LJIIJJI(c1213530hZk);
                    return new C1213500hZh(c1213530hZk.b, c1213530hZk.c, c1213530hZk.d, c1213530hZk.e);
                }
            });
            final String str = searchFluencyMonitor.j;
            arrayList.add(new InterfaceC1213420hZZ<C1213480hZf>(str) { // from class: X.0Z8J
                public final String a;
                public C0Z8I b;

                @Override // X.InterfaceC1213420hZZ
                public final void VM() {
                    if (this.b != null) {
                        return;
                    }
                    C0Z8I c0z8i = new C0Z8I(this.a);
                    if (!c0z8i.b) {
                        c0z8i.b = true;
                        C0Z8G c0z8g = C0Z8G.LIZ;
                        C0Z8G.LJIIIIZZ(c0z8i);
                    }
                    this.b = c0z8i;
                }

                @Override // X.InterfaceC1213420hZZ
                public final C0Z8Q EZ() {
                    int i;
                    C0Z8I c0z8i = this.b;
                    C1213480hZf c1213480hZf = null;
                    if (c0z8i != null) {
                        this.b = null;
                        synchronized (c0z8i) {
                            if (!c0z8i.b) {
                                return null;
                            }
                            c0z8i.b = false;
                            List<C0Z8H> list = c0z8i.l;
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            Iterator it = ((ArrayList) list).iterator();
                            while (it.hasNext()) {
                                C0Z8H c0z8h = (C0Z8H) it.next();
                                arrayList2.add(new C1G9V(c0z8h.LJIIZILJ, c0z8h.LJIIIZ, c0z8h.LJIIIIZZ, c0z8h.LJIILLIIL));
                            }
                            C0Z8G c0z8g = C0Z8G.LIZ;
                            C0Z8G.LIZIZ.remove(c0z8i);
                            int i2 = -1;
                            if (((ArrayList) c0z8i.l).isEmpty()) {
                                i = -1;
                            } else {
                                Iterator it2 = ((ArrayList) c0z8i.l).iterator();
                                if (it2.hasNext()) {
                                    i = ((C0Z8H) it2.next()).LIZJ;
                                    while (it2.hasNext()) {
                                        int i3 = ((C0Z8H) it2.next()).LIZJ;
                                        if (i < i3) {
                                            i = i3;
                                        }
                                    }
                                } else {
                                    throw new NoSuchElementException();
                                }
                            }
                            if (!((ArrayList) c0z8i.l).isEmpty()) {
                                Iterator it3 = ((ArrayList) c0z8i.l).iterator();
                                if (it3.hasNext()) {
                                    i2 = ((C0Z8H) it3.next()).LIZJ;
                                    while (it3.hasNext()) {
                                        int i4 = ((C0Z8H) it3.next()).LIZJ;
                                        if (i2 > i4) {
                                            i2 = i4;
                                        }
                                    }
                                } else {
                                    throw new NoSuchElementException();
                                }
                            }
                            int i5 = c0z8i.e;
                            long j = c0z8i.c + c0z8i.d;
                            int i6 = c0z8i.f;
                            int i7 = c0z8i.g;
                            HashSet<Integer> hashSet = c0z8i.h;
                            Integer num = c0z8i.i;
                            String string = c0z8i.j.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            c1213480hZf = new C1213480hZf(i5, j, i6, i7, hashSet, num, string, i, i2, arrayList2, c0z8i.f2650m, c0z8i.k);
                        }
                    }
                    return c1213480hZf;
                }

                {
                    Intrinsics.checkNotNullParameter(str, "scene");
                    this.a = str;
                }
            });
            C2380391I0c c2380391I0c = searchFluencyMonitor.l;
            if (c2380391I0c != null) {
                arrayList.add(c2380391I0c);
            }
            final C0Z8N c0z8n = searchFluencyMonitor.s;
            if (c0z8n != null) {
                arrayList.add(new InterfaceC1213420hZZ<C2380551I0s>(c0z8n) { // from class: X.1I0y
                    public final C0Z8N a;
                    public C2380621I0z b;

                    @Override // X.InterfaceC1213420hZZ
                    public final C0Z8Q EZ() {
                        C2380621I0z c2380621I0z = this.b;
                        if (c2380621I0z != null) {
                            this.b = null;
                            if (c2380621I0z.LJI) {
                                C2380551I0s c2380551I0s = new C2380551I0s(c2380621I0z.LIZIZ, c2380621I0z.LIZJ, c2380621I0z.LIZLLL, c2380621I0z.LJ, c2380621I0z.LJFF);
                                c2380621I0z.LIZ.LIZIZ(c2380621I0z);
                                c2380621I0z.LJI = false;
                                c2380621I0z.LIZIZ = null;
                                return c2380551I0s;
                            }
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1213420hZZ
                    public final void VM() {
                        if (this.b != null) {
                            return;
                        }
                        C2380621I0z c2380621I0z = new C2380621I0z(this.a);
                        if (!c2380621I0z.LJI) {
                            c2380621I0z.LIZIZ = new ArrayList();
                            c2380621I0z.LIZJ = new ArrayList();
                            c2380621I0z.LIZLLL = new ArrayList();
                            c2380621I0z.LJ = new ArrayList();
                            c2380621I0z.LJFF = new ArrayList();
                            c2380621I0z.LIZ.LJII(c2380621I0z);
                            c2380621I0z.LJI = true;
                        }
                        this.b = c2380621I0z;
                    }

                    {
                        Intrinsics.checkNotNullParameter(c0z8n, "recorderHolder");
                        this.a = c0z8n;
                    }
                });
            }
        }
        Long lValueOf = Long.valueOf(SystemClock.uptimeMillis());
        searchFluencyMonitor.c = lValueOf;
        if (searchFluencyMonitor.d != null && lValueOf != null) {
            Intrinsics.checkNotNull(lValueOf);
            long jLongValue = lValueOf.longValue();
            Long l = searchFluencyMonitor.d;
            Intrinsics.checkNotNull(l);
            searchFluencyMonitor.e = Long.valueOf(jLongValue - l.longValue());
        }
        Iterator<InterfaceC1213420hZZ<?>> it = searchFluencyMonitor.b.iterator();
        while (it.hasNext()) {
            it.next().VM();
        }
        if (SearchLynxTraceOptimize.LIZ()) {
            C1186340grt.LIZJ("search_scroll");
        }
        ConcurrentHashSet<InterfaceC1170510gSM> concurrentHashSet = C0Z83.LIZ;
        String name = searchFluencyMonitor.j;
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator<InterfaceC1170510gSM> it2 = C0Z83.LIZ.iterator();
        while (it2.hasNext()) {
            InterfaceC1170510gSM next = it2.next();
            if (next != null) {
                next.LJJIIZ(name);
            }
        }
    }

    public final Function0<Unit> cl1(RecyclerView recyclerView, String tag) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.u = null;
        this.v = 0;
        this.f12139m.LIZ();
        this.f = false;
        this.a.put("horizontal_tag", tag);
        ASListenerS16S0100000_26 aSListenerS16S0100000_26 = new ASListenerS16S0100000_26(this, 13);
        recyclerView.addOnScrollListener(aSListenerS16S0100000_26);
        return new ALambdaS551S0200000_26(recyclerView, aSListenerS16S0100000_26, 60);
    }

    public final void Zk1(int i, InterfaceC1213390hZW interfaceC1213390hZW) {
        SearchCommonMobParam searchCommonMobParamLIZ;
        if (((Boolean) SearchDoFrameOptExp.LIZJ.getValue()).booleanValue() || ((Boolean) SearchDoFrameOptExp.LIZLLL.getValue()).booleanValue()) {
            if (i != 0) {
                if (i == 1) {
                    ISearchDoFrameService.LIZ.getClass();
                    ISearchDoFrameService iSearchDoFrameServiceLIZ = C0Z9N.LIZ();
                    if (iSearchDoFrameServiceLIZ != null) {
                        iSearchDoFrameServiceLIZ.LIZ();
                    }
                }
            } else {
                ISearchDoFrameService.LIZ.getClass();
                ISearchDoFrameService iSearchDoFrameServiceLIZ2 = C0Z9N.LIZ();
                if (iSearchDoFrameServiceLIZ2 != null) {
                    iSearchDoFrameServiceLIZ2.LIZIZ();
                }
            }
        }
        interfaceC1213390hZW.getContext();
        this.v = i;
        C1213370hZU c1213370hZU = this.f12139m;
        Boolean bool = this.u;
        String str = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    c1213370hZU.getClass();
                } else {
                    c1213370hZU.LIZJ();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c1213370hZU.LJFF = jCurrentTimeMillis;
                    c1213370hZU.LJII = jCurrentTimeMillis;
                }
            } else {
                c1213370hZU.LIZIZ();
                SearchFastSlowSlideMonitor.LIZIZ(c1213370hZU.LJIIIZ, Integer.valueOf(i), bool, null, 4);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                c1213370hZU.LJ = jCurrentTimeMillis2;
                c1213370hZU.LJI = jCurrentTimeMillis2;
            }
            Boolean bool2 = this.u;
            Boolean bool3 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool2, bool3)) {
                hl1(this);
                C1213380hZV c1213380hZV = this.r;
                if (c1213380hZV != null) {
                    c1213380hZV.LJI = interfaceC1213390hZW.LJIIIZ();
                    c1213380hZV.LJII = interfaceC1213390hZW.LJII();
                    c1213380hZV.LJIIJJI = interfaceC1213390hZW.LJIIIIZZ();
                }
            }
            this.u = bool3;
            return;
        }
        c1213370hZU.LIZJ();
        c1213370hZU.LIZIZ();
        SearchFastSlowSlideMonitor.LIZIZ(c1213370hZU.LJIIIZ, Integer.valueOf(i), bool, null, 4);
        this.d = Long.valueOf(SystemClock.uptimeMillis());
        Boolean bool4 = this.u;
        Boolean bool5 = Boolean.FALSE;
        if (!Intrinsics.areEqual(bool4, bool5)) {
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
            if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
                str = searchCommonMobParamLIZ.LIZ;
            }
            HashMap map = new HashMap();
            map.put("search_id", str);
            this.a.putAll(map);
            C1213380hZV c1213380hZV2 = this.r;
            if (c1213380hZV2 != null) {
                c1213380hZV2.LJIIIIZZ = interfaceC1213390hZW.LJIIIZ();
                c1213380hZV2.LJIIIZ = interfaceC1213390hZW.LJII();
                c1213380hZV2.LJIIJ = interfaceC1213390hZW.LJI();
                c1213380hZV2.LJIILIIL = interfaceC1213390hZW.LJIIJ();
            }
            stop();
        }
        this.u = bool5;
    }
}
