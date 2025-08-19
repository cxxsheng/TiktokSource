package kotlin.jvm.internal;

import X.AnonymousClass1646;
import X.C164B;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes38.dex */
public class ALambdaS22S0102000_42 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S0102000_42 aLambdaS22S0102000_42) {
        List<Integer> list = ((C164B) aLambdaS22S0102000_42.l0).r;
        if (list != null) {
            list.set(aLambdaS22S0102000_42.i1, Integer.valueOf(aLambdaS22S0102000_42.i2));
        }
        ((C164B) aLambdaS22S0102000_42.l0).notifyItemChanged(aLambdaS22S0102000_42.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S0102000_42 aLambdaS22S0102000_42) {
        List<Integer> list = ((AnonymousClass1646) aLambdaS22S0102000_42.l0).r;
        if (list != null) {
            list.set(aLambdaS22S0102000_42.i1, Integer.valueOf(aLambdaS22S0102000_42.i2));
        }
        ((AnonymousClass1646) aLambdaS22S0102000_42.l0).notifyItemChanged(aLambdaS22S0102000_42.i1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0102000_42(AnonymousClass1646 anonymousClass1646, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = anonymousClass1646;
        this.i1 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0102000_42(C164B c164b, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = c164b;
        this.i1 = i;
        this.i2 = i2;
    }
}
