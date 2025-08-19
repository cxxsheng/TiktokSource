package kotlin.jvm.internal;

import X.C1099170ebI;
import X.C1111820evh;
import android.content.Context;
import com.ss.android.ugc.aweme.deeplink.route.SearchMiuiWidgetDeeplinkRoute;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.marketing.impl.preload.icon.IconPreloadService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.cut_ui.MediaItem;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes19.dex */
public class ALambdaS188S1200000_25 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS188S1200000_25 aLambdaS188S1200000_25, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            ((IconPreloadService) aLambdaS188S1200000_25.l2).LIZLLL(aLambdaS188S1200000_25.s0, (ConcurrentHashMap) aLambdaS188S1200000_25.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS188S1200000_25 aLambdaS188S1200000_25, Object obj, Object obj2) {
        ISearchService loadServiceByUser = (ISearchService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        ThreadUtilsKt.runOnMainThread(new ALambdaS153S1200000_25((SearchMiuiWidgetDeeplinkRoute) aLambdaS188S1200000_25.l2, (Context) aLambdaS188S1200000_25.l1, aLambdaS188S1200000_25.s0, 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS188S1200000_25 aLambdaS188S1200000_25, Object obj, Object obj2) {
        ((Number) obj).intValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS188S1200000_25.l1;
        C1099170ebI c1099170ebI = new C1099170ebI(false, msg, ((MediaItem) aLambdaS188S1200000_25.l2).l, aLambdaS188S1200000_25.s0);
        Result.m1866constructorimpl(c1099170ebI);
        cancellableContinuation.resumeWith(c1099170ebI);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS188S1200000_25(SearchMiuiWidgetDeeplinkRoute searchMiuiWidgetDeeplinkRoute, Context context, String str, int i) {
        super(2);
        this.$t = i;
        this.l2 = searchMiuiWidgetDeeplinkRoute;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS188S1200000_25(CancellableContinuation cancellableContinuation, CancellableContinuation<? super C1099170ebI> cancellableContinuation2, MediaItem mediaItem, String str) {
        super(2);
        this.$t = str;
        this.l1 = cancellableContinuation;
        this.l2 = cancellableContinuation2;
        this.s0 = mediaItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS188S1200000_25(IconPreloadService iconPreloadService, IconPreloadService iconPreloadService2, ConcurrentHashMap<String, C1111820evh> concurrentHashMap, String str) {
        super(2);
        this.$t = str;
        this.l2 = iconPreloadService;
        this.l1 = iconPreloadService2;
        this.s0 = concurrentHashMap;
    }
}
