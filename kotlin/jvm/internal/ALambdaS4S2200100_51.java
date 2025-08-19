package kotlin.jvm.internal;

import X.C2340921GdT;
import X.C2340931GdU;
import X.InterfaceC2340831GdK;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes48.dex */
public class ALambdaS4S2200100_51 extends Lambda implements Function0 {
    public final int $t;
    public long j4;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S2200100_51 aLambdaS4S2200100_51) {
        ((LiveLocalLifeViewModel) aLambdaS4S2200100_51.l3).K = new C2340921GdT(aLambdaS4S2200100_51.s0, aLambdaS4S2200100_51.j4, aLambdaS4S2200100_51.s1, (InterfaceC2340831GdK) aLambdaS4S2200100_51.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S2200100_51 aLambdaS4S2200100_51) {
        ((com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel) aLambdaS4S2200100_51.l3).K = new C2340931GdU(aLambdaS4S2200100_51.s0, aLambdaS4S2200100_51.j4, aLambdaS4S2200100_51.s1, (InterfaceC2340831GdK) aLambdaS4S2200100_51.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2200100_51(LiveLocalLifeViewModel liveLocalLifeViewModel, String str, long j, String str2, InterfaceC2340831GdK interfaceC2340831GdK, int i) {
        super(0);
        this.$t = i;
        this.l3 = liveLocalLifeViewModel;
        this.s0 = str;
        this.j4 = j;
        this.s1 = str2;
        this.l2 = interfaceC2340831GdK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S2200100_51(com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel liveLocalLifeViewModel, String str, long j, String str2, InterfaceC2340831GdK interfaceC2340831GdK, int i) {
        super(0);
        this.$t = i;
        this.l3 = liveLocalLifeViewModel;
        this.s0 = str;
        this.j4 = j;
        this.s1 = str2;
        this.l2 = interfaceC2340831GdK;
    }
}
