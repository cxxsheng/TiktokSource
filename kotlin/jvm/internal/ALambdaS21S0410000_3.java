package kotlin.jvm.internal;

import X.C1734306jy;
import X.C1736306kI;
import X.C1736506kK;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class ALambdaS21S0410000_3 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S0410000_3 aLambdaS21S0410000_3) {
        ((C1736306kI) aLambdaS21S0410000_3.l3).h2((C1736506kK) aLambdaS21S0410000_3.l2);
        Function1 function1 = (Function1) aLambdaS21S0410000_3.l1;
        String str = ((C1734306jy) aLambdaS21S0410000_3.l0).LIZ;
        if (str == null) {
            str = "";
        }
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S0410000_3 aLambdaS21S0410000_3) {
        ((C1736306kI) aLambdaS21S0410000_3.l3).h2((C1736506kK) aLambdaS21S0410000_3.l2);
        Function1 function1 = (Function1) aLambdaS21S0410000_3.l1;
        String str = ((C1734306jy) aLambdaS21S0410000_3.l0).LIZ;
        if (str == null) {
            str = "";
        }
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS21S0410000_3(C1736306kI c1736306kI, C1736306kI c1736306kI2, boolean z, C1736506kK c1736506kK, Function1<? super String, Unit> function1, C1734306jy c1734306jy) {
        super(0);
        this.$t = c1734306jy;
        this.l3 = c1736306kI;
        this.z4 = c1736306kI2;
        this.l2 = z;
        this.l1 = c1736506kK;
        this.l0 = function1;
    }
}
