package kotlin.jvm.internal;

import X.C853280XSp;
import X.InterfaceC2210841BXz;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent$showAnimation$4$1;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent$showAnimationOpt$1;
import com.ss.android.ugc.aweme.homepage.tab.lottie.HomeTabLottieHambOptExp;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent$showAnimation$4$1;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent$showAnimationOpt$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes19.dex */
public class ALambdaS22S2300000_25 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S2300000_25 aLambdaS22S2300000_25) {
        if (HomeTabLottieHambOptExp.LIZ()) {
            MPFBottomTabComponent mPFBottomTabComponent = (MPFBottomTabComponent) aLambdaS22S2300000_25.l4;
            String str = aLambdaS22S2300000_25.s1;
            String str2 = aLambdaS22S2300000_25.s0;
            C853280XSp c853280XSp = (C853280XSp) aLambdaS22S2300000_25.l3;
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(mPFBottomTabComponent.getActivity()), null, null, new MPFBottomTabComponent$showAnimationOpt$1(mPFBottomTabComponent, str, str2, (InterfaceC2210841BXz) aLambdaS22S2300000_25.l2, c853280XSp, null), 3, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(((MPFBottomTabComponent) aLambdaS22S2300000_25.l4).getActivity()), null, null, new MPFBottomTabComponent$showAnimation$4$1((MPFBottomTabComponent) aLambdaS22S2300000_25.l4, aLambdaS22S2300000_25.s1, aLambdaS22S2300000_25.s0, (InterfaceC2210841BXz) aLambdaS22S2300000_25.l2, (C853280XSp) aLambdaS22S2300000_25.l3, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S2300000_25 aLambdaS22S2300000_25) {
        if (HomeTabLottieHambOptExp.LIZ()) {
            MFTopTabComponent mFTopTabComponent = (MFTopTabComponent) aLambdaS22S2300000_25.l4;
            String str = aLambdaS22S2300000_25.s1;
            String str2 = aLambdaS22S2300000_25.s0;
            C853280XSp c853280XSp = (C853280XSp) aLambdaS22S2300000_25.l3;
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(mFTopTabComponent.getActivity()), null, null, new MFTopTabComponent$showAnimationOpt$1(mFTopTabComponent, str, str2, (InterfaceC2210841BXz) aLambdaS22S2300000_25.l2, c853280XSp, null), 3, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(((MFTopTabComponent) aLambdaS22S2300000_25.l4).getActivity()), null, null, new MFTopTabComponent$showAnimation$4$1((MFTopTabComponent) aLambdaS22S2300000_25.l4, aLambdaS22S2300000_25.s1, aLambdaS22S2300000_25.s0, (InterfaceC2210841BXz) aLambdaS22S2300000_25.l2, (C853280XSp) aLambdaS22S2300000_25.l3, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S2300000_25(MFTopTabComponent mFTopTabComponent, String str, String str2, C853280XSp c853280XSp, InterfaceC2210841BXz interfaceC2210841BXz, int i) {
        super(0);
        this.$t = i;
        this.l4 = mFTopTabComponent;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = c853280XSp;
        this.l2 = interfaceC2210841BXz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S2300000_25(MPFBottomTabComponent mPFBottomTabComponent, String str, String str2, C853280XSp c853280XSp, InterfaceC2210841BXz interfaceC2210841BXz, int i) {
        super(0);
        this.$t = i;
        this.l4 = mPFBottomTabComponent;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = c853280XSp;
        this.l2 = interfaceC2210841BXz;
    }
}
