package kotlin.jvm.internal;

import X.C853040XRr;
import X.C853050XRs;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.HomeSideBarAbilityComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes14.dex */
public class ALambdaS0S2120000_20 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;
    public boolean z3;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2120000_20 aLambdaS0S2120000_20) {
        ((HomeSideBarAbilityComponent) aLambdaS0S2120000_20.l2).LLII(aLambdaS0S2120000_20.s0, aLambdaS0S2120000_20.s1, aLambdaS0S2120000_20.z3, aLambdaS0S2120000_20.z4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2120000_20 aLambdaS0S2120000_20) {
        ((C853040XRr) aLambdaS0S2120000_20.l2).LIZLLL(aLambdaS0S2120000_20.s0, aLambdaS0S2120000_20.s1, aLambdaS0S2120000_20.z3, aLambdaS0S2120000_20.z4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S2120000_20 aLambdaS0S2120000_20) {
        ((C853050XRs) aLambdaS0S2120000_20.l2).LIZLLL(aLambdaS0S2120000_20.s0, aLambdaS0S2120000_20.s1, aLambdaS0S2120000_20.z3, aLambdaS0S2120000_20.z4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2120000_20(C853040XRr c853040XRr, String str, boolean z, String str2, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l2 = c853040XRr;
        this.s0 = str;
        this.z3 = z;
        this.s1 = str2;
        this.z4 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2120000_20(C853050XRs c853050XRs, String str, boolean z, String str2, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l2 = c853050XRs;
        this.s0 = str;
        this.z3 = z;
        this.s1 = str2;
        this.z4 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2120000_20(HomeSideBarAbilityComponent homeSideBarAbilityComponent, String str, boolean z, String str2, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l2 = homeSideBarAbilityComponent;
        this.s0 = str;
        this.z3 = z;
        this.s1 = str2;
        this.z4 = z2;
    }
}
