package kotlin.jvm.internal;

import X.AbstractC21114417dD;
import X.C21111617cl;
import X.C21120317eA;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes39.dex */
public class ALambdaS28S0410000_43 extends Lambda implements Function0 {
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
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS28S0410000_43 aLambdaS28S0410000_43) {
        C21111617cl c21111617cl = (C21111617cl) aLambdaS28S0410000_43.l3;
        AbstractC21114417dD abstractC21114417dD = (AbstractC21114417dD) aLambdaS28S0410000_43.l1;
        c21111617cl.notifyItemRangeChanged(abstractC21114417dD.LIZ, abstractC21114417dD.LIZIZ, (Map) aLambdaS28S0410000_43.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS28S0410000_43 aLambdaS28S0410000_43) {
        C21111617cl c21111617cl = (C21111617cl) aLambdaS28S0410000_43.l3;
        AbstractC21114417dD abstractC21114417dD = (AbstractC21114417dD) aLambdaS28S0410000_43.l1;
        c21111617cl.notifyItemRangeRemoved(abstractC21114417dD.LIZ, abstractC21114417dD.LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS28S0410000_43 aLambdaS28S0410000_43) {
        C21111617cl c21111617cl = (C21111617cl) aLambdaS28S0410000_43.l3;
        AbstractC21114417dD abstractC21114417dD = (AbstractC21114417dD) aLambdaS28S0410000_43.l1;
        c21111617cl.notifyItemRangeInserted(abstractC21114417dD.LIZ, abstractC21114417dD.LIZIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0410000_43(AbstractC21114417dD abstractC21114417dD, Map map, C21111617cl c21111617cl, boolean z, C21120317eA c21120317eA, int i) {
        super(0);
        this.$t = i;
        this.l1 = abstractC21114417dD;
        this.l0 = map;
        this.l3 = c21111617cl;
        this.z4 = z;
        this.l2 = c21120317eA;
    }
}
