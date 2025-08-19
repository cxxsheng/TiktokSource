package kotlin.jvm.internal;

import X.C891640Yrf;
import X.C898700Z7h;
import X.C898790Z7q;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.dynamic.ab.SearchLynxRecycledLogEnable;
import com.ss.android.ugc.aweme.search.optimize.preload.PreloadCardConfig;
import com.ss.android.ugc.aweme.search.optimize.preload.SearchPreloadOptimize;
import com.ss.android.ugc.aweme.search.optimize.preload.forecast.SearchPreloadForecastOptimize;
import com.ss.android.ugc.aweme.search.optimize.preload.monitor.SearchPreloadMonitorExp;
import com.ss.android.ugc.aweme.search.preload.SearchPreloadForecastModel;
import java.util.HashSet;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes15.dex */
public class ALambdaS40S0301000_21 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS40S0301000_21 aLambdaS40S0301000_21, Object obj) {
        String strValueOf;
        C898700Z7h c898700Z7h;
        Map<String, C898790Z7q> map;
        RecyclerView.ViewHolder holder = (RecyclerView.ViewHolder) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            ((SearchPreloadOptimize) aLambdaS40S0301000_21.l2).LJII = System.currentTimeMillis();
            if (((SearchPreloadOptimize) aLambdaS40S0301000_21.l2).LIZIZ.getNoUseForForecastChunk()) {
                ((SearchPreloadOptimize) aLambdaS40S0301000_21.l2).LJFF.add(holder);
            } else {
                ((SearchPreloadOptimize) aLambdaS40S0301000_21.l2).LIZ.LIZIZ(holder);
            }
            String cardTypeName = ((PreloadCardConfig) aLambdaS40S0301000_21.l1).getCardTypeName();
            if (cardTypeName != null && (c898700Z7h = (C898700Z7h) aLambdaS40S0301000_21.l0) != null && (map = c898700Z7h.LIZJ) != null) {
                map.put(String.valueOf(holder.hashCode()), new C898790Z7q(new HashSet(), cardTypeName));
            }
            C891640Yrf c891640Yrf = ((SearchPreloadOptimize) aLambdaS40S0301000_21.l2).LJ;
            if (c891640Yrf != null && (strValueOf = String.valueOf(holder.hashCode())) != null) {
                c891640Yrf.LIZ.add(strValueOf);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRequestStart: done, index=");
            sb.append(aLambdaS40S0301000_21.i3);
            sb.append(", schema=");
            sb.append(((PreloadCardConfig) aLambdaS40S0301000_21.l1).getSchema());
            StringBuilderCache.release(sb);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.opt.pre1.SearchPreloadOptimize$handlePreloadCard$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ((SearchPreloadOptimize) aLambdaS40S0301000_21.l2).LJ("error after success", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS40S0301000_21 aLambdaS40S0301000_21, Object obj) {
        C898700Z7h c898700Z7h;
        Map<String, C898790Z7q> map;
        RecyclerView.ViewHolder holder = (RecyclerView.ViewHolder) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            SearchPreloadForecastOptimize searchPreloadForecastOptimize = (SearchPreloadForecastOptimize) aLambdaS40S0301000_21.l2;
            if (searchPreloadForecastOptimize.LJI == 0) {
                searchPreloadForecastOptimize.LJI = System.currentTimeMillis();
            }
            ((SearchPreloadForecastOptimize) aLambdaS40S0301000_21.l2).LIZ.LIZIZ(holder);
            if (SearchPreloadMonitorExp.LIZ()) {
                String cardTypeName = ((SearchPreloadForecastModel) aLambdaS40S0301000_21.l1).getCardTypeName();
                Lazy lazy = SearchLynxRecycledLogEnable.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preload card, cardTypeName is ");
                sb.append(cardTypeName);
                sb.append(", viewType is ");
                sb.append(holder.getItemViewType());
                sb.append(", originSchema is ");
                sb.append((SearchPreloadForecastModel) aLambdaS40S0301000_21.l1);
                sb.append(".schema");
                SearchLynxRecycledLogEnable.LIZ(StringBuilderCache.release(sb));
                if (cardTypeName != null && (c898700Z7h = (C898700Z7h) aLambdaS40S0301000_21.l0) != null && (map = c898700Z7h.LIZJ) != null) {
                    map.put(String.valueOf(holder.hashCode()), new C898790Z7q(new HashSet(), cardTypeName));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.opt.pre1.forecast.SearchPreloadForecastOptimize$handlePreloadCard$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ((SearchPreloadForecastOptimize) aLambdaS40S0301000_21.l2).LJ("error after success", e);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0301000_21(SearchPreloadForecastOptimize searchPreloadForecastOptimize, SearchPreloadForecastModel searchPreloadForecastModel, C898700Z7h c898700Z7h, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = searchPreloadForecastOptimize;
        this.l1 = searchPreloadForecastModel;
        this.l0 = c898700Z7h;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0301000_21(SearchPreloadOptimize searchPreloadOptimize, PreloadCardConfig preloadCardConfig, C898700Z7h c898700Z7h, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = searchPreloadOptimize;
        this.l1 = preloadCardConfig;
        this.l0 = c898700Z7h;
        this.i3 = i;
    }
}
