package kotlin.jvm.internal;

import X.C0YK7;
import X.C0YK8;
import X.C850710XIs;
import X.C896590Yze;
import X.C896600Yzf;
import X.C897600Z3b;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes15.dex */
public class ALambdaS113S0201000_21 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS113S0201000_21 aLambdaS113S0201000_21) {
        ((C0YK7) aLambdaS113S0201000_21.l1).Z2("coupon_card", aLambdaS113S0201000_21.i2, (SearchAggregateCommodity) aLambdaS113S0201000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS113S0201000_21 aLambdaS113S0201000_21) {
        ((C0YK8) aLambdaS113S0201000_21.l1).Z2("coupon_card", aLambdaS113S0201000_21.i2, (SearchAggregateCommodity) aLambdaS113S0201000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS113S0201000_21 aLambdaS113S0201000_21) {
        int i;
        int iLIZIZ;
        int iLIZIZ2;
        int i2;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        C897600Z3b c897600Z3b = (C897600Z3b) aLambdaS113S0201000_21.l1;
        int i3 = 8;
        if (c897600Z3b != null) {
            i = c897600Z3b.LJFF;
        } else {
            i = 8;
        }
        int iLIZIZ3 = (int) C850710XIs.LIZIZ(i);
        C897600Z3b c897600Z3b2 = (C897600Z3b) aLambdaS113S0201000_21.l1;
        if (c897600Z3b2 != null) {
            i3 = c897600Z3b2.LJI;
        }
        int iLIZIZ4 = (int) C850710XIs.LIZIZ(i3);
        C897600Z3b c897600Z3b3 = (C897600Z3b) aLambdaS113S0201000_21.l1;
        if (c897600Z3b3 != null && (num4 = c897600Z3b3.LJII) != null) {
            iLIZIZ = (int) C850710XIs.LIZIZ(num4.intValue());
        } else {
            iLIZIZ = 0;
        }
        C897600Z3b c897600Z3b4 = (C897600Z3b) aLambdaS113S0201000_21.l1;
        if (c897600Z3b4 != null && (num3 = c897600Z3b4.LJIIIIZZ) != null) {
            iLIZIZ2 = (int) C850710XIs.LIZIZ(num3.intValue());
        } else {
            iLIZIZ2 = 0;
        }
        C897600Z3b c897600Z3b5 = (C897600Z3b) aLambdaS113S0201000_21.l1;
        int i4 = 12;
        if (c897600Z3b5 != null) {
            i2 = c897600Z3b5.LIZ;
        } else {
            i2 = 12;
        }
        int iLIZIZ5 = (int) C850710XIs.LIZIZ(i2);
        C897600Z3b c897600Z3b6 = (C897600Z3b) aLambdaS113S0201000_21.l1;
        Integer numValueOf = null;
        if (c897600Z3b6 != null) {
            num = c897600Z3b6.LJ;
        } else {
            num = null;
        }
        int i5 = aLambdaS113S0201000_21.i2;
        if (c897600Z3b6 != null) {
            i4 = c897600Z3b6.LJIIIZ;
        }
        int iLIZIZ6 = (int) C850710XIs.LIZIZ(i4);
        C897600Z3b c897600Z3b7 = (C897600Z3b) aLambdaS113S0201000_21.l1;
        if (c897600Z3b7 != null && (num2 = c897600Z3b7.LJIIJ) != null) {
            numValueOf = Integer.valueOf((int) C850710XIs.LIZIZ(num2.intValue()));
        }
        return new C896600Yzf(new C896590Yze(iLIZIZ3, iLIZIZ4, iLIZIZ, iLIZIZ2, iLIZIZ5, num, i5, i5, iLIZIZ6, numValueOf), (AiContainerScene) aLambdaS113S0201000_21.l0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S0201000_21(C0YK8 c0yk8, SearchAggregateCommodity searchAggregateCommodity, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c0yk8;
        this.l0 = searchAggregateCommodity;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S0201000_21(C897600Z3b c897600Z3b, int i, AiContainerScene aiContainerScene, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c897600Z3b;
        this.i2 = i;
        this.l0 = aiContainerScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S0201000_21(C0YK7 c0yk7, SearchAggregateCommodity searchAggregateCommodity, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c0yk7;
        this.l0 = searchAggregateCommodity;
        this.i2 = i;
    }
}
