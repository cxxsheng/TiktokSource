package kotlin.jvm.internal;

import X.C1I6V;
import X.C1I6Y;
import com.ss.android.ugc.aweme.davinci.bottom.panel.SelectSegmentInfo;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes49.dex */
public class ALambdaS194S0101000_52 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS194S0101000_52 aLambdaS194S0101000_52) {
        Iterator it = ((ArrayList) ((C1I6V) aLambdaS194S0101000_52.l0).b).iterator();
        while (it.hasNext()) {
            ((SelectSegmentInfo) it.next()).setSelect(false);
        }
        ((SelectSegmentInfo) ((ArrayList) ((C1I6V) aLambdaS194S0101000_52.l0).b).get(aLambdaS194S0101000_52.i1)).setSelect(true);
        ((C1I6V) aLambdaS194S0101000_52.l0).a.onSelect(aLambdaS194S0101000_52.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS194S0101000_52 aLambdaS194S0101000_52) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1I6Y c1i6y = (C1I6Y) aLambdaS194S0101000_52.l0;
        if (jCurrentTimeMillis - c1i6y.b >= 2000) {
            c1i6y.b = System.currentTimeMillis();
            Iterator it = ((ArrayList) ((C1I6Y) aLambdaS194S0101000_52.l0).c).iterator();
            while (it.hasNext()) {
                ((SelectSegmentInfo) it.next()).setSelect(false);
            }
            ((SelectSegmentInfo) ((ArrayList) ((C1I6Y) aLambdaS194S0101000_52.l0).c).get(aLambdaS194S0101000_52.i1)).setSelect(true);
            ((C1I6Y) aLambdaS194S0101000_52.l0).a.onSelect(aLambdaS194S0101000_52.i1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S0101000_52(C1I6Y c1i6y, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c1i6y;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS194S0101000_52(C1I6V c1i6v, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c1i6v;
        this.i1 = i;
    }
}
