package kotlin.jvm.internal;

import X.C0ZJU;
import X.C1182070gl0;
import X.C1182900gmL;
import X.C901820ZJh;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes20.dex */
public class ALambdaS36S1101000_26 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS36S1101000_26 aLambdaS36S1101000_26) {
        C0ZJU c0zju = ((C901820ZJh) aLambdaS36S1101000_26.l1).F5;
        if (c0zju != null) {
            c0zju.LJJJJJ(Integer.valueOf(aLambdaS36S1101000_26.i2), aLambdaS36S1101000_26.s0, true);
        }
        C901820ZJh c901820ZJh = (C901820ZJh) aLambdaS36S1101000_26.l1;
        c901820ZJh.getClass();
        c901820ZJh.h = "by_change_address";
        c901820ZJh.rW(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS36S1101000_26 aLambdaS36S1101000_26) {
        C1182070gl0 c1182070gl0 = ((C1182900gmL) aLambdaS36S1101000_26.l1).b;
        if (c1182070gl0 != null) {
            c1182070gl0.nl1(Integer.valueOf(aLambdaS36S1101000_26.i2), aLambdaS36S1101000_26.s0, true);
        }
        C1182070gl0 c1182070gl02 = ((C1182900gmL) aLambdaS36S1101000_26.l1).b;
        if (c1182070gl02 != null) {
            c1182070gl02.fl1();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S1101000_26(C901820ZJh c901820ZJh, String str, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c901820ZJh;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S1101000_26(C1182900gmL c1182900gmL, String str, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c1182900gmL;
        this.s0 = str;
        this.i2 = i;
    }
}
