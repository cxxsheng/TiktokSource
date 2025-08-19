package com.ss.android.ugc.aweme.search.optimize.preload.forecast;

import X.AbstractC898750Z7m;
import X.C1165970gL2;
import X.C1181130gjU;
import X.C893980YvR;
import X.C898690Z7g;
import X.C898700Z7h;
import X.C898710Z7i;
import X.C898760Z7n;
import X.C898770Z7o;
import X.C898780Z7p;
import X.C898810Z7s;
import X.C898820Z7t;
import X.InterfaceC898670Z7e;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost;
import com.ss.android.ugc.aweme.search.optimize.ResponseStatus;
import com.ss.android.ugc.aweme.search.optimize.ab.SearchLynxTemplatePreloadEnableExp;
import com.ss.android.ugc.aweme.search.optimize.preload.forecast.SearchPreloadForecastOptimize;
import com.ss.android.ugc.aweme.search.optimize.preload.monitor.SearchPreloadMonitorExp;
import com.ss.android.ugc.aweme.search.preload.AbstractPreloadForecastContext;
import com.ss.android.ugc.aweme.search.preload.SearchForecastDataResponse;
import com.ss.android.ugc.aweme.search.preload.SearchPreloadForecastModel;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS140S0400000_21;
import kotlin.jvm.internal.ALambdaS40S0301000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes15.dex */
public final class SearchPreloadForecastOptimize extends AbstractC898750Z7m<Object> {
    public final PreloadForecastBeforeRefreshConfig LIZIZ;
    public final String LIZJ;
    public C898710Z7i LIZLLL;
    public C898690Z7g LJ;
    public long LJFF;
    public long LJI;
    public long LJII;

    @Override // X.AbstractC898750Z7m, X.InterfaceC898840Z7v
    public final void LIZIZ(String scene) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C898700Z7h c898700Z7hLIZ = C898820Z7t.LIZ(scene);
        if (c898700Z7hLIZ != null) {
            long j = this.LJI;
            long j2 = this.LJFF;
            c898700Z7hLIZ.LJII(j - j2, this.LJII - j2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPreloadForecastOptimize(PreloadForecastBeforeRefreshConfig config, InterfaceC898670Z7e<Object> core) {
        super(core);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(core, "core");
        this.LIZIZ = config;
        this.LIZJ = "PreloadForecastOptimize";
    }

    @Override // X.AbstractC898750Z7m, X.InterfaceC898840Z7v
    public final void LIZ(ResponseStatus responseStatus, C898710Z7i c898710Z7i) throws JSONException {
        Intrinsics.checkNotNullParameter(responseStatus, "responseStatus");
        if (!SearchPreloadMonitorExp.LIZ()) {
            return;
        }
        if (responseStatus != ResponseStatus.ON_COMMON_DATA_RECEIVED && responseStatus != ResponseStatus.FORECAST_HIT && responseStatus != ResponseStatus.ON_REAL_DATA_RECEIVED_AFTER_MISS) {
            if (responseStatus != ResponseStatus.FORECAST_MISS) {
                if (this.LJII == 0) {
                    this.LJII = System.currentTimeMillis();
                }
                LJFF(responseStatus, c898710Z7i);
                return;
            }
            return;
        }
        LJFF(responseStatus, c898710Z7i);
        C898690Z7g c898690Z7g = this.LJ;
        if (c898690Z7g != null) {
            c898690Z7g.LIZ();
        }
        this.LJ = null;
    }

    public final void LIZLLL(Pair<SearchPreloadForecastModel, ? extends Object> pair, C898700Z7h c898700Z7h) {
        SearchPreloadForecastModel first = pair.getFirst();
        Object second = pair.getSecond();
        int i = 0;
        while (i < first.getPreloadCount()) {
            i++;
            this.LIZ.LIZLLL(second, new ALambdaS40S0301000_21(this, first, c898700Z7h, i, 1), new ALambdaS905S0100000_21(this, 206), true);
        }
    }

    public final void LJ(String str, Throwable th) {
        ISearchDynamicHost.LIZ.getClass();
        ISearchDynamicHost iSearchDynamicHostLIZIZ = C893980YvR.LIZIZ();
        if (iSearchDynamicHostLIZIZ != null) {
            iSearchDynamicHostLIZIZ.LIZLLL(th);
        }
        ISearchDynamicHost iSearchDynamicHostLIZIZ2 = C893980YvR.LIZIZ();
        if (iSearchDynamicHostLIZIZ2 != null) {
            String str2 = this.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(", ");
            sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
            iSearchDynamicHostLIZIZ2.LJ(str2, StringBuilderCache.release(sb));
        }
    }

    public final void LJFF(ResponseStatus responseStatus, C898710Z7i c898710Z7i) {
        String str;
        String str2;
        String str3;
        String str4;
        C898690Z7g c898690Z7g;
        Set<C898770Z7o> set;
        int i;
        Set<C898770Z7o> set2;
        Set<String> set3 = null;
        if (c898710Z7i != null) {
            str = c898710Z7i.LIZJ;
        } else {
            str = null;
        }
        C898700Z7h c898700Z7hLIZ = C898820Z7t.LIZ(str);
        if (c898700Z7hLIZ != null) {
            if (c898710Z7i != null) {
                set3 = c898710Z7i.LJ;
            }
            c898700Z7hLIZ.LJIIIIZZ(responseStatus, set3);
        }
        if (c898710Z7i != null && (str2 = c898710Z7i.LIZ) != null && (str3 = c898710Z7i.LIZIZ) != null && (str4 = c898710Z7i.LIZJ) != null) {
            String strLIZIZ = C1165970gL2.LIZIZ(str4, str2, str3);
            C898690Z7g c898690Z7g2 = this.LJ;
            if (c898690Z7g2 != null && Intrinsics.areEqual(C1165970gL2.LIZIZ(c898690Z7g2.LIZJ, c898690Z7g2.LIZ, c898690Z7g2.LIZIZ), strLIZIZ) && (c898690Z7g = this.LJ) != null) {
                HashSet hashSet = new HashSet();
                C898710Z7i c898710Z7i2 = this.LIZLLL;
                if (c898710Z7i2 != null && (set = c898710Z7i2.LIZLLL) != null) {
                    for (C898770Z7o c898770Z7o : set) {
                        String str5 = c898770Z7o.LIZ;
                        int i2 = c898770Z7o.LIZIZ;
                        if (c898710Z7i != null && (set2 = c898710Z7i.LIZLLL) != null) {
                            i = 0;
                            for (C898770Z7o c898770Z7o2 : set2) {
                                if (Intrinsics.areEqual(c898770Z7o2.LIZ, str5)) {
                                    i += c898770Z7o2.LIZIZ;
                                }
                            }
                        } else {
                            i = 0;
                        }
                        hashSet.add(new C898780Z7p(str5, i2, i));
                    }
                }
                c898690Z7g.LIZIZ(responseStatus, hashSet);
            }
        }
    }

    @Override // X.AbstractC898750Z7m, X.InterfaceC898840Z7v
    public final void LIZJ(boolean z, final C898760Z7n c898760Z7n) throws JSONException {
        String str;
        String str2;
        final String str3;
        this.LIZLLL = null;
        this.LJFF = 0L;
        this.LJI = 0L;
        this.LJII = 0L;
        if (!z || c898760Z7n == null || (str = c898760Z7n.LIZ) == null || (str2 = c898760Z7n.LIZIZ) == null || (str3 = c898760Z7n.LIZJ) == null) {
            return;
        }
        if (SearchPreloadMonitorExp.LIZ()) {
            C898690Z7g c898690Z7g = this.LJ;
            if (c898690Z7g != null) {
                c898690Z7g.LIZ();
                this.LJ = null;
            }
            this.LJ = new C898690Z7g(str, str2, str3);
            C898820Z7t.LIZ.put(str3, new C898700Z7h(str, str2, str3, new LinkedHashMap()));
        }
        C898690Z7g c898690Z7g2 = this.LJ;
        if (c898690Z7g2 != null) {
            c898690Z7g2.LJI = System.currentTimeMillis();
        }
        final boolean usePendingJs = this.LIZIZ.getUsePendingJs();
        ConcurrentHashMap<String, AbstractPreloadForecastContext> concurrentHashMap = C1165970gL2.LIZ;
        new C898810Z7s(str, str2, str3, null, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try fetchData, keyword: ");
        sb.append(str);
        sb.append(", searchSource: ");
        sb.append(str2);
        sb.append(", scene: ");
        sb.append(str3);
        C1181130gjU.LIZJ("PreloadForecastManager", StringBuilderCache.release(sb));
        if (StringsKt__StringsKt.isBlank(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("skip fetchData, keyword is ");
            sb2.append(str);
            C1181130gjU.LIZIZ("PreloadForecastManager", StringBuilderCache.release(sb2), new Throwable());
            return;
        }
        if (StringsKt__StringsKt.isBlank(str2)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("skip fetchData, searchSource is ");
            sb3.append(str2);
            C1181130gjU.LIZIZ("PreloadForecastManager", StringBuilderCache.release(sb3), new Throwable());
            return;
        }
        if (StringsKt__StringsKt.isBlank(str3)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("skip fetchData, scene is ");
            sb4.append(str3);
            C1181130gjU.LIZIZ("PreloadForecastManager", StringBuilderCache.release(sb4), new Throwable());
            return;
        }
        AbstractPreloadForecastContext abstractPreloadForecastContextRemove = C1165970gL2.LIZ.remove(C1165970gL2.LIZIZ(str3, str, str2));
        if (abstractPreloadForecastContextRemove == null) {
            abstractPreloadForecastContextRemove = ISearchService.Companion.LIZ(ISearchService.LIZ).LLLZZ(str, str2, str3, null, null);
            if (abstractPreloadForecastContextRemove != null) {
                abstractPreloadForecastContextRemove.LIZ();
            } else {
                return;
            }
        }
        Task<SearchForecastDataResponse> taskLIZIZ = abstractPreloadForecastContextRemove.LIZIZ();
        if (taskLIZIZ != null) {
            taskLIZIZ.continueWith(new Continuation(usePendingJs, str3, c898760Z7n) { // from class: X.0Z7f
                public final /* synthetic */ String b;
                public final /* synthetic */ C898760Z7n c;

                {
                    this.b = str3;
                    this.c = c898760Z7n;
                }

                @Override // bolts.Continuation
                public final Object then(Task task) {
                    String str4;
                    String str5;
                    String str6;
                    String rawData;
                    String str7;
                    C898690Z7g c898690Z7g3;
                    if (SearchPreloadMonitorExp.LIZ() && (c898690Z7g3 = this.a.LJ) != null) {
                        c898690Z7g3.LJII = System.currentTimeMillis();
                    }
                    List<SearchPreloadForecastModel> preloadConfig = ((SearchForecastDataResponse) task.getResult()).getPreloadConfig();
                    SearchPreloadForecastOptimize searchPreloadForecastOptimize = this.a;
                    String str8 = this.b;
                    C898700Z7h c898700Z7hLIZ = C898820Z7t.LIZ(str8);
                    searchPreloadForecastOptimize.getClass();
                    searchPreloadForecastOptimize.LJFF = System.currentTimeMillis();
                    if (preloadConfig != null) {
                        for (SearchPreloadForecastModel searchPreloadForecastModel : preloadConfig) {
                            String schema = searchPreloadForecastModel.getSchema();
                            if (schema != null && (rawData = searchPreloadForecastModel.getRawData()) != null) {
                                ISearchDynamicHost.LIZ.getClass();
                                ISearchDynamicHost iSearchDynamicHostLIZIZ = C893980YvR.LIZIZ();
                                if (iSearchDynamicHostLIZIZ != null && iSearchDynamicHostLIZIZ.LJIIIZ(str8, schema)) {
                                    Object objLJJIJIIJIL = searchPreloadForecastOptimize.LIZ.LJJIJIIJIL(searchPreloadForecastModel.getCardType(), schema, rawData);
                                    if (searchPreloadForecastModel.getPreloadCount() > 5) {
                                        InterfaceC898670Z7e<T> interfaceC898670Z7e = searchPreloadForecastOptimize.LIZ;
                                        interfaceC898670Z7e.LJFF(interfaceC898670Z7e.LJIILIIL(objLJJIJIIJIL), searchPreloadForecastModel.getPreloadCount());
                                    }
                                    if (Intrinsics.areEqual(str8, "general_search")) {
                                        str7 = "general";
                                    } else {
                                        str7 = str8;
                                    }
                                    if (SearchLynxTemplatePreloadEnableExp.LIZ(str7)) {
                                        searchPreloadForecastOptimize.LIZ.LJIL(schema, new ALambdaS140S0400000_21(searchPreloadForecastModel, searchPreloadForecastOptimize, objLJJIJIIJIL, c898700Z7hLIZ, 3));
                                    } else {
                                        searchPreloadForecastOptimize.LIZLLL(new Pair<>(searchPreloadForecastModel, objLJJIJIIJIL), c898700Z7hLIZ);
                                    }
                                } else if (c898700Z7hLIZ != null) {
                                    String cardTypeName = searchPreloadForecastModel.getCardTypeName();
                                    if (c898700Z7hLIZ.LJI.get(schema) == null) {
                                        c898700Z7hLIZ.LJI.put(schema, cardTypeName);
                                    }
                                }
                            }
                        }
                    }
                    if (SearchPreloadMonitorExp.LIZ()) {
                        HashMap map = new HashMap();
                        if (preloadConfig != null) {
                            Iterator<T> it = preloadConfig.iterator();
                            while (it.hasNext()) {
                                String cardTypeName2 = ((SearchPreloadForecastModel) it.next()).getCardTypeName();
                                if (cardTypeName2 == null) {
                                    cardTypeName2 = "";
                                }
                                C898770Z7o c898770Z7o = (C898770Z7o) map.get(cardTypeName2);
                                if (c898770Z7o == null) {
                                    c898770Z7o = new C898770Z7o(cardTypeName2);
                                }
                                c898770Z7o.LIZIZ++;
                                map.put(cardTypeName2, c898770Z7o);
                            }
                        }
                        HashSet hashSet = new HashSet();
                        Collection collectionValues = map.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        Iterator it2 = collectionValues.iterator();
                        while (it2.hasNext()) {
                            hashSet.add(it2.next());
                        }
                        SearchPreloadForecastOptimize searchPreloadForecastOptimize2 = this.a;
                        C898760Z7n c898760Z7n2 = this.c;
                        if (c898760Z7n2 != null) {
                            str4 = c898760Z7n2.LIZ;
                            str5 = c898760Z7n2.LIZIZ;
                            str6 = c898760Z7n2.LIZJ;
                        } else {
                            str4 = null;
                            str5 = null;
                            str6 = null;
                        }
                        searchPreloadForecastOptimize2.LIZLLL = new C898710Z7i(str4, str5, str6, hashSet, null);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
