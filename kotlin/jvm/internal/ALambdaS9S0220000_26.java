package kotlin.jvm.internal;

import X.C1212270hXi;
import X.C1212290hXk;
import X.InterfaceC1184090goG;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler;
import kotlin.jvm.functions.Function1;

/* loaded from: classes20.dex */
public class ALambdaS9S0220000_26 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S0220000_26 aLambdaS9S0220000_26, Object obj) {
        boolean z;
        if (aLambdaS9S0220000_26.z2 && ((KiwiFruitHandler) aLambdaS9S0220000_26.l1).checkKiwiMode((C1212290hXk) aLambdaS9S0220000_26.l0) && aLambdaS9S0220000_26.z3) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S0220000_26 aLambdaS9S0220000_26, Object obj) {
        boolean z;
        if (aLambdaS9S0220000_26.z2 && ((InterfaceC1184090goG) aLambdaS9S0220000_26.l1).lx0((C1212270hXi) aLambdaS9S0220000_26.l0) && aLambdaS9S0220000_26.z3) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0220000_26(boolean z, KiwiFruitHandler kiwiFruitHandler, C1212290hXk c1212290hXk, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = kiwiFruitHandler;
        this.l0 = c1212290hXk;
        this.z3 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S0220000_26(boolean z, InterfaceC1184090goG interfaceC1184090goG, C1212270hXi c1212270hXi, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = interfaceC1184090goG;
        this.l0 = c1212270hXi;
        this.z3 = z2;
    }
}
