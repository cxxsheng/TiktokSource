package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.CommonActionBar;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class ALambdaS0S0130000_34 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0130000_34 aLambdaS0S0130000_34) {
        ((CommonActionBar) aLambdaS0S0130000_34.l0).LIZLLL(aLambdaS0S0130000_34.z1, aLambdaS0S0130000_34.z3, true, true, aLambdaS0S0130000_34.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0130000_34 aLambdaS0S0130000_34) {
        ((CommonActionBar) aLambdaS0S0130000_34.l0).LJ(aLambdaS0S0130000_34.z1, aLambdaS0S0130000_34.z3, aLambdaS0S0130000_34.z2, true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0130000_34(CommonActionBar commonActionBar, boolean z, boolean z2, boolean z3, int i) {
        super(0);
        this.$t = i;
        this.l0 = commonActionBar;
        this.z1 = z;
        this.z3 = z2;
        this.z2 = z3;
    }
}
