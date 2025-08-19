package kotlin.jvm.internal;

import X.C0O4I;
import X.C1240040iGV;
import X.C1240050iGW;
import X.C1240130iGe;
import X.InterfaceC1240230iGo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.cache.loader.store.FeedCacheDataMaintainer;
import com.ss.android.ugc.aweme.feed.cache.loader.store.FeedCacheDataMaintainer$updateCache$1;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.tetris.ComponentsLoggerIntercepter;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes21.dex */
public class ALambdaS146S0400000_27 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS146S0400000_27 aLambdaS146S0400000_27) {
        ((Function0) aLambdaS146S0400000_27.l0).invoke();
        ((FeedCacheDataMaintainer) aLambdaS146S0400000_27.l2).getClass();
        FeedCacheDataMaintainer.LJ();
        ((InterfaceC1240230iGo) aLambdaS146S0400000_27.l1).LIZ((FeedCacheDataMaintainer$updateCache$1) aLambdaS146S0400000_27.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS146S0400000_27 aLambdaS146S0400000_27) {
        C1240040iGV c1240040iGV = (C1240040iGV) aLambdaS146S0400000_27.l3;
        c1240040iGV.LIZIZ.addAll(c1240040iGV.LIZ.recycle());
        ((C1240050iGW) aLambdaS146S0400000_27.l0).LIZJ -= ((List) aLambdaS146S0400000_27.l1).size();
        ((C1240130iGe) aLambdaS146S0400000_27.l2).LIZIZ((C1240050iGW) aLambdaS146S0400000_27.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS146S0400000_27 aLambdaS146S0400000_27) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((Function0) aLambdaS146S0400000_27.l2).invoke();
        ComponentsLoggerIntercepter.LIZ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ComponentsLoggerIntercepter.LIZLLL(aLambdaS146S0400000_27.l1, (State) aLambdaS146S0400000_27.l3, ((C0O4I) aLambdaS146S0400000_27.l0).LIZIZ));
        sb.append('-');
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        StringBuilderCache.release(sb);
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS146S0400000_27(C1240040iGV c1240040iGV, C1240040iGV c1240040iGV2, C1240050iGW c1240050iGW, List<Aweme> list, C1240130iGe<C1240050iGW> c1240130iGe) {
        super(0);
        this.$t = c1240130iGe;
        this.l3 = c1240040iGV;
        this.l0 = c1240040iGV2;
        this.l1 = c1240050iGW;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS146S0400000_27(Function0 function0, Function0<Unit> function02, FeedCacheDataMaintainer feedCacheDataMaintainer, InterfaceC1240230iGo interfaceC1240230iGo, FeedCacheDataMaintainer$updateCache$1 feedCacheDataMaintainer$updateCache$1) {
        super(0);
        this.$t = feedCacheDataMaintainer$updateCache$1;
        this.l0 = function0;
        this.l2 = function02;
        this.l1 = feedCacheDataMaintainer;
        this.l3 = interfaceC1240230iGo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS146S0400000_27(Function0 function0, Function0<Unit> function02, Object obj, State state, C0O4I<State> c0o4i) {
        super(0);
        this.$t = c0o4i;
        this.l2 = function0;
        this.l1 = function02;
        this.l3 = obj;
        this.l0 = state;
    }
}
