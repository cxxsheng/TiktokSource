package kotlin.jvm.internal;

import com.bytedance.android.live.openplatform.impl.minigameaudience.toolbar.CandyToolbarContextService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes25.dex */
public class ALambdaS65S0200100_30 extends Lambda implements Function0 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS65S0200100_30 aLambdaS65S0200100_30) throws JSONException {
        ((CandyToolbarContextService) aLambdaS65S0200100_30.l1).LJII(aLambdaS65S0200100_30.j2, true, false);
        ((Function0) aLambdaS65S0200100_30.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS65S0200100_30 aLambdaS65S0200100_30) throws JSONException {
        ((CandyToolbarContextService) aLambdaS65S0200100_30.l1).LJII(aLambdaS65S0200100_30.j2, false, true);
        ((Function0) aLambdaS65S0200100_30.l0).invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS65S0200100_30) (LINE:67239943) kotlin.jvm.internal.ALambdaS65S0200100_30.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS65S0200100_30(CandyToolbarContextService candyToolbarContextService, CandyToolbarContextService candyToolbarContextService2, long j, Function0<Unit> function0) {
        Object obj;
        super(0);
        this.$t = function0;
        this.l1 = candyToolbarContextService;
        this.j2 = candyToolbarContextService2;
        this.l0 = obj;
    }
}
