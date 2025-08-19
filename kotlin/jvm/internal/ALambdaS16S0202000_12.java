package kotlin.jvm.internal;

import X.C503370Jhs;
import X.C503690JiO;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public class ALambdaS16S0202000_12 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public int i3;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S0202000_12 aLambdaS16S0202000_12) {
        ((Function2) aLambdaS16S0202000_12.l0).invoke(((C503370Jhs) aLambdaS16S0202000_12.l1).LIZ, Integer.valueOf(aLambdaS16S0202000_12.i3 - aLambdaS16S0202000_12.i2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S0202000_12 aLambdaS16S0202000_12) {
        ((Function2) aLambdaS16S0202000_12.l0).invoke(((C503370Jhs) aLambdaS16S0202000_12.l1).LIZ, Integer.valueOf(aLambdaS16S0202000_12.i3 - aLambdaS16S0202000_12.i2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S0202000_12(Function2 function2, Function2<? super List<C503690JiO>, ? super Integer, Unit> function22, C503370Jhs c503370Jhs, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = function2;
        this.l1 = function22;
        this.i3 = c503370Jhs;
        this.i2 = i;
    }
}
