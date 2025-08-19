package kotlin.jvm.internal;

import X.C1701320uGV;
import X.C1701380uGb;
import X.InterfaceC1701270uGQ;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.commonfeed.RTSFeedPlayletAutoPlayViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes28.dex */
public class ALambdaS103S0210000_33 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS103S0210000_33 aLambdaS103S0210000_33, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jLongValue = ((Number) obj2).longValue();
        if (zBooleanValue && jLongValue >= C1701320uGV.LIZ() && aLambdaS103S0210000_33.z2) {
            String strLIZLLL = ((RTSFeedPlayletAutoPlayViewModel) aLambdaS103S0210000_33.l1).LJIILIIL().LIZLLL();
            Aweme aweme = (Aweme) aLambdaS103S0210000_33.l0;
            InterfaceC1701270uGQ interfaceC1701270uGQ = C1701380uGb.LIZ;
            if (interfaceC1701270uGQ != null) {
                interfaceC1701270uGQ.LIZLLL(jLongValue, aweme, strLIZLLL, true);
            }
            ((RTSFeedPlayletAutoPlayViewModel) aLambdaS103S0210000_33.l1).LJJIIZI((Aweme) aLambdaS103S0210000_33.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS103S0210000_33 aLambdaS103S0210000_33, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jLongValue = ((Number) obj2).longValue();
        if (zBooleanValue && jLongValue >= C1701320uGV.LIZ() && aLambdaS103S0210000_33.z2) {
            String strLIZLLL = ((RTSFeedPlayletAutoPlayViewModel) aLambdaS103S0210000_33.l1).LJIILIIL().LIZLLL();
            Aweme aweme = (Aweme) aLambdaS103S0210000_33.l0;
            InterfaceC1701270uGQ interfaceC1701270uGQ = C1701380uGb.LIZ;
            if (interfaceC1701270uGQ != null) {
                interfaceC1701270uGQ.LIZLLL(jLongValue, aweme, strLIZLLL, true);
            }
            ((RTSFeedPlayletAutoPlayViewModel) aLambdaS103S0210000_33.l1).LJJIIZI((Aweme) aLambdaS103S0210000_33.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS103S0210000_33(boolean z, RTSFeedPlayletAutoPlayViewModel rTSFeedPlayletAutoPlayViewModel, Aweme aweme, int i) {
        super(2);
        this.$t = i;
        this.z2 = z;
        this.l1 = rTSFeedPlayletAutoPlayViewModel;
        this.l0 = aweme;
    }
}
