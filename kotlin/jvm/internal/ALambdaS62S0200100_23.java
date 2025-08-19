package kotlin.jvm.internal;

import X.AbstractC1021420cZt;
import X.C1021060cZJ;
import X.C1021390cZq;
import X.C1021430cZu;
import X.C972310bIg;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors.StartRefreshInterceptor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes17.dex */
public class ALambdaS62S0200100_23 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS62S0200100_23 aLambdaS62S0200100_23) {
        StartRefreshInterceptor startRefreshInterceptor = (StartRefreshInterceptor) aLambdaS62S0200100_23.l1;
        startRefreshInterceptor.LIZJ.LIZJ.invoke(startRefreshInterceptor.LIZIZ, (List) aLambdaS62S0200100_23.l0, Long.valueOf(System.currentTimeMillis() - aLambdaS62S0200100_23.j2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS62S0200100_23 aLambdaS62S0200100_23) throws JSONException {
        Map<String, Object> mapLIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = AbstractC1021420cZt.LIZIZ;
        boolean zLIZ = C1021430cZu.LIZ(((C1021060cZJ) aLambdaS62S0200100_23.l0).LJ);
        C1021390cZq c1021390cZq = (C1021390cZq) aLambdaS62S0200100_23.l1;
        if (c1021390cZq != null) {
            mapLIZ = c1021390cZq.LIZ((C1021060cZJ) aLambdaS62S0200100_23.l0, true, zLIZ, aLambdaS62S0200100_23.j2, jCurrentTimeMillis);
        } else {
            mapLIZ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("badge metric: ");
        sb.append(mapLIZ);
        ALog.i("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb));
        return mapLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS62S0200100_23(C1021060cZJ c1021060cZJ, C1021390cZq c1021390cZq, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1021060cZJ;
        this.l1 = c1021390cZq;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS62S0200100_23) (LINE:67305472) kotlin.jvm.internal.ALambdaS62S0200100_23.$t int, block:B:2:0x0000 */
    public ALambdaS62S0200100_23(StartRefreshInterceptor startRefreshInterceptor, StartRefreshInterceptor startRefreshInterceptor2, List<C972310bIg> list, long j) {
        int i;
        super(0);
        this.$t = i;
        this.l1 = startRefreshInterceptor;
        this.l0 = startRefreshInterceptor2;
        this.j2 = list;
    }
}
