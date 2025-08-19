package com.ss.android.ugc.aweme.search.optimize.preload;

import X.AbstractC898750Z7m;
import X.C891640Yrf;
import X.C891720Yrn;
import X.C893980YvR;
import X.C898690Z7g;
import X.C898700Z7h;
import X.C898710Z7i;
import X.C898820Z7t;
import X.InterfaceC898670Z7e;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost;
import com.ss.android.ugc.aweme.search.optimize.ResponseStatus;
import com.ss.android.ugc.aweme.search.optimize.preload.monitor.SearchPreloadMonitorExp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS40S0301000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchPreloadOptimize extends AbstractC898750Z7m<Object> {
    public final PreloadBeforeRefreshConfig LIZIZ;
    public final String LIZJ;
    public C898690Z7g LIZLLL;
    public C891640Yrf LJ;
    public List<RecyclerView.ViewHolder> LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;

    @Override // X.AbstractC898750Z7m, X.InterfaceC898840Z7v
    public final void LIZIZ(String scene) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!SearchPreloadMonitorExp.LIZ()) {
            return;
        }
        C898700Z7h c898700Z7hLIZ = C898820Z7t.LIZ(scene);
        if (c898700Z7hLIZ != null) {
            long j = this.LJII;
            long j2 = this.LJI;
            c898700Z7hLIZ.LJII(j - j2, this.LJIIIIZZ - j2);
        }
        if (Intrinsics.areEqual(scene, "saas_search")) {
            C891640Yrf c891640Yrf = this.LJ;
            if (c891640Yrf != null && c891640Yrf.LIZ.size() > 0 && c891640Yrf.LJI > 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("preload_card_count", c891640Yrf.LIZ.size());
                jSONObject.put("preload_card_failed_count", c891640Yrf.LIZIZ.size());
                jSONObject.put("real_use_cache_count", c891640Yrf.LIZLLL);
                jSONObject.put("first_screen_card_count", c891640Yrf.LJI);
                jSONObject.put("first_screen_card_count_config_preload", c891640Yrf.LJII);
                jSONObject.put("schema_list", c891640Yrf.LIZJ);
                jSONObject.put("format", c891640Yrf.LJ);
                jSONObject.put("enter_from", c891640Yrf.LJFF);
                jSONObject.put("cache_use_ratio", Float.valueOf(c891640Yrf.LIZLLL / c891640Yrf.LIZ.size()));
                jSONObject.put("first_screen_use_cache_ratio", Float.valueOf(c891640Yrf.LIZLLL / c891640Yrf.LJI));
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ec_search_result_preload_monitor", jSONObject, "com.ss.android.ugc.aweme.search.optimize.preload.monitor.ECSearchPreloadCacheHitMonitor", "com.ss.android.ugc.aweme.search.optimize.preload.monitor.ECSearchPreloadCacheHitMonitor", "sendMonitorEvent", "()V", "0");
            }
            this.LJ = null;
            C891720Yrn.LIZ.remove(scene);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPreloadOptimize(PreloadBeforeRefreshConfig config, InterfaceC898670Z7e<Object> core) {
        super(core);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(core, "core");
        this.LIZIZ = config;
        this.LIZJ = "SearchPreloadOptimize";
        this.LJFF = new ArrayList();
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

    public final void LIZLLL(Pair<? extends PreloadCardConfig, ? extends Object> pair, C898700Z7h c898700Z7h) {
        PreloadCardConfig first = pair.getFirst();
        Object second = pair.getSecond();
        if (first.getPreloadCount() > 5) {
            InterfaceC898670Z7e<T> interfaceC898670Z7e = this.LIZ;
            interfaceC898670Z7e.LJFF(interfaceC898670Z7e.LJIILIIL(second), first.getPreloadCount());
        }
        int i = 0;
        while (i < first.getPreloadCount()) {
            i++;
            this.LIZ.LIZLLL(second, new ALambdaS40S0301000_21(this, first, c898700Z7h, i, 0), new ALambdaS905S0100000_21(this, 205), first.getUseAsync());
        }
    }

    @Override // X.AbstractC898750Z7m, X.InterfaceC898840Z7v
    public final void LIZ(ResponseStatus responseStatus, C898710Z7i c898710Z7i) throws JSONException {
        String str;
        Set<String> set;
        String str2;
        Intrinsics.checkNotNullParameter(responseStatus, "responseStatus");
        if (!SearchPreloadMonitorExp.LIZ()) {
            return;
        }
        Set<String> set2 = null;
        if (responseStatus != ResponseStatus.ON_COMMON_DATA_RECEIVED && responseStatus != ResponseStatus.FORECAST_HIT && responseStatus != ResponseStatus.ON_REAL_DATA_RECEIVED_AFTER_MISS) {
            if (responseStatus != ResponseStatus.FORECAST_MISS) {
                if (!this.LIZIZ.getNoUseForForecastChunk() && this.LJIIIIZZ == 0) {
                    this.LJIIIIZZ = System.currentTimeMillis();
                }
                if (c898710Z7i != null) {
                    str2 = c898710Z7i.LIZJ;
                } else {
                    str2 = null;
                }
                C898700Z7h c898700Z7hLIZ = C898820Z7t.LIZ(str2);
                if (c898700Z7hLIZ != null) {
                    if (c898710Z7i != null) {
                        set2 = c898710Z7i.LJ;
                    }
                    c898700Z7hLIZ.LJIIIIZZ(responseStatus, set2);
                }
                C898690Z7g c898690Z7g = this.LIZLLL;
                if (c898690Z7g != null) {
                    c898690Z7g.LIZIZ(responseStatus, new LinkedHashSet());
                }
            }
        } else {
            if (c898710Z7i != null) {
                str = c898710Z7i.LIZJ;
            } else {
                str = null;
            }
            C898700Z7h c898700Z7hLIZ2 = C898820Z7t.LIZ(str);
            if (c898700Z7hLIZ2 != null) {
                if (c898710Z7i != null) {
                    set = c898710Z7i.LJ;
                } else {
                    set = null;
                }
                c898700Z7hLIZ2.LJIIIIZZ(responseStatus, set);
            }
            C898690Z7g c898690Z7g2 = this.LIZLLL;
            if (c898690Z7g2 != null) {
                c898690Z7g2.LIZIZ(responseStatus, new LinkedHashSet());
            }
            C898690Z7g c898690Z7g3 = this.LIZLLL;
            if (c898690Z7g3 != null) {
                c898690Z7g3.LIZ();
            }
            this.LIZLLL = null;
        }
        if ((responseStatus == ResponseStatus.FORECAST_MISS || responseStatus == ResponseStatus.FORECAST_HIT) && this.LIZIZ.getNoUseForForecastChunk() && (!this.LJFF.isEmpty())) {
            if (this.LJIIIIZZ == 0) {
                this.LJIIIIZZ = System.currentTimeMillis();
            }
            Iterator<RecyclerView.ViewHolder> it = this.LJFF.iterator();
            while (it.hasNext()) {
                this.LIZ.LIZIZ(it.next());
            }
            this.LJFF = new ArrayList();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01ad  */
    @Override // X.AbstractC898750Z7m, X.InterfaceC898840Z7v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(boolean r18, X.C898760Z7n r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 745
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.optimize.preload.SearchPreloadOptimize.LIZJ(boolean, X.0Z7n):void");
    }
}
