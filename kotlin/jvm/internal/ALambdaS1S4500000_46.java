package kotlin.jvm.internal;

import X.C1758680vl1;
import X.C1790480waJ;
import X.C1BUJ;
import X.C1BVM;
import X.C1BXW;
import X.C2333311GFa;
import X.C853280XSp;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.experiment.HomeDotTabAsyncSetting;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import com.ss.android.ugc.aweme.homepage.touch.utils.ABMessageReachBadgeVerifyProcessReuse;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public class ALambdaS1S4500000_46 extends Lambda implements Function0 {
    public final int $t;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S4500000_46 aLambdaS1S4500000_46) {
        C853280XSp c853280XSp = (C853280XSp) aLambdaS1S4500000_46.l6;
        if (c853280XSp == null) {
            c853280XSp = new C853280XSp(null, null, null, null, 15);
        }
        if (HomeDotTabAsyncSetting.LIZ(aLambdaS1S4500000_46.s2)) {
            int iLLJIJIL = ((MPFBottomTabComponent) aLambdaS1S4500000_46.l8).LLJIJIL(aLambdaS1S4500000_46.s2, aLambdaS1S4500000_46.s3, aLambdaS1S4500000_46.s0, aLambdaS1S4500000_46.s1, c853280XSp, (C1758680vl1) aLambdaS1S4500000_46.l4, (List) aLambdaS1S4500000_46.l7);
            Function1 function1 = (Function1) aLambdaS1S4500000_46.l5;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(iLLJIJIL));
            }
        } else {
            ABMessageReachBadgeVerifyProcessReuse.LIZ.getClass();
            if (ABMessageReachBadgeVerifyProcessReuse.LIZIZ() && C2333311GFa.LIZIZ((MPFBottomTabComponent) aLambdaS1S4500000_46.l8, aLambdaS1S4500000_46.s2, aLambdaS1S4500000_46.s1, 102)) {
                ((MPFBottomTabComponent) aLambdaS1S4500000_46.l8).showBadgeTextV2(aLambdaS1S4500000_46.s2, aLambdaS1S4500000_46.s3, aLambdaS1S4500000_46.s0, aLambdaS1S4500000_46.s1, (Function1) aLambdaS1S4500000_46.l5, c853280XSp, (C1758680vl1) aLambdaS1S4500000_46.l4, (List) aLambdaS1S4500000_46.l7);
            } else {
                ((MPFBottomTabComponent) aLambdaS1S4500000_46.l8).showBadgeTextV1(aLambdaS1S4500000_46.s2, aLambdaS1S4500000_46.s3, aLambdaS1S4500000_46.s0, aLambdaS1S4500000_46.s1, (Function1) aLambdaS1S4500000_46.l5, c853280XSp, (C1758680vl1) aLambdaS1S4500000_46.l4, (List) aLambdaS1S4500000_46.l7);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S4500000_46 aLambdaS1S4500000_46) {
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomTab.showBadgeTextV2: ");
        sb.append(aLambdaS1S4500000_46.s3);
        sb.append(", \ttabId:");
        sb.append(aLambdaS1S4500000_46.s2);
        sb.append(" \tbizId:");
        sb.append(aLambdaS1S4500000_46.s0);
        sb.append("\tcomponentId:");
        sb.append(aLambdaS1S4500000_46.s1);
        sb.append("\textraMobParams:");
        sb.append(((C853280XSp) aLambdaS1S4500000_46.l6).LIZ);
        c1buj.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        String str = aLambdaS1S4500000_46.s2;
        String str2 = aLambdaS1S4500000_46.s0;
        String str3 = aLambdaS1S4500000_46.s1;
        MPFBottomTabComponent mPFBottomTabComponent = (MPFBottomTabComponent) aLambdaS1S4500000_46.l8;
        C1BXW c1bxw = mPFBottomTabComponent.y;
        Function1 function1 = (Function1) aLambdaS1S4500000_46.l5;
        C853280XSp c853280XSp = (C853280XSp) aLambdaS1S4500000_46.l6;
        C1BVM.LIZLLL("BottomTab.showBadgeTextV2", "bottom_bar", "BadgeText", str, str2, str3, null, c1bxw, function1, c853280XSp, (List) aLambdaS1S4500000_46.l7, new ALambdaS16S2300000_46(c853280XSp, mPFBottomTabComponent, aLambdaS1S4500000_46.s3, str2, (C1758680vl1) aLambdaS1S4500000_46.l4, 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1S4500000_46 aLambdaS1S4500000_46) {
        C853280XSp c853280XSp = (C853280XSp) aLambdaS1S4500000_46.l6;
        if (c853280XSp == null) {
            c853280XSp = new C853280XSp(null, null, null, null, 15);
        }
        if (HomeDotTabAsyncSetting.LIZ(aLambdaS1S4500000_46.s2)) {
            int iLLILZLL = ((MFTopTabComponent) aLambdaS1S4500000_46.l8).LLILZLL(aLambdaS1S4500000_46.s2, aLambdaS1S4500000_46.s3, aLambdaS1S4500000_46.s0, aLambdaS1S4500000_46.s1, c853280XSp, (C1758680vl1) aLambdaS1S4500000_46.l4, (List) aLambdaS1S4500000_46.l7);
            Function1 function1 = (Function1) aLambdaS1S4500000_46.l5;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(iLLILZLL));
            }
        } else {
            ABMessageReachBadgeVerifyProcessReuse.LIZ.getClass();
            if (ABMessageReachBadgeVerifyProcessReuse.LIZIZ() && C2333311GFa.LIZIZ((MFTopTabComponent) aLambdaS1S4500000_46.l8, aLambdaS1S4500000_46.s2, aLambdaS1S4500000_46.s1, 102)) {
                ((MFTopTabComponent) aLambdaS1S4500000_46.l8).showBadgeTextV2(aLambdaS1S4500000_46.s2, aLambdaS1S4500000_46.s3, aLambdaS1S4500000_46.s0, aLambdaS1S4500000_46.s1, (Function1) aLambdaS1S4500000_46.l5, c853280XSp, (C1758680vl1) aLambdaS1S4500000_46.l4, (List) aLambdaS1S4500000_46.l7);
            } else {
                ((MFTopTabComponent) aLambdaS1S4500000_46.l8).showBadgeTextV1(aLambdaS1S4500000_46.s2, aLambdaS1S4500000_46.s3, aLambdaS1S4500000_46.s0, aLambdaS1S4500000_46.s1, (Function1) aLambdaS1S4500000_46.l5, c853280XSp, (C1758680vl1) aLambdaS1S4500000_46.l4, (List) aLambdaS1S4500000_46.l7);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x014e  */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS1S4500000_46 r20) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S4500000_46.invoke$1(kotlin.jvm.internal.ALambdaS1S4500000_46):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x016b  */
    /* JADX WARN: Type inference failed for: r1v18, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS1S4500000_46 r20) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S4500000_46.invoke$4(kotlin.jvm.internal.ALambdaS1S4500000_46):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S4500000_46(String str, String str2, String str3, String str4, String str5, C853280XSp c853280XSp, MPFBottomTabComponent mPFBottomTabComponent, Function1<? super Integer, Unit> function1, List<C1790480waJ> list, C1758680vl1 c1758680vl1) {
        super(0);
        this.$t = c1758680vl1;
        this.s3 = str;
        this.s2 = str2;
        this.s0 = str3;
        this.s1 = str4;
        this.l6 = str5;
        this.l8 = c853280XSp;
        this.l5 = mPFBottomTabComponent;
        this.l7 = function1;
        this.l4 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S4500000_46(String str, String str2, MPFBottomTabComponent mPFBottomTabComponent, String str3, String str4, String str5, C853280XSp c853280XSp, C1758680vl1 c1758680vl1, List<C1790480waJ> list, Function1<? super Integer, Unit> function1) {
        super(0);
        this.$t = function1;
        this.s2 = str;
        this.l8 = str2;
        this.s3 = mPFBottomTabComponent;
        this.s0 = str3;
        this.s1 = str4;
        this.l6 = str5;
        this.l4 = c853280XSp;
        this.l7 = c1758680vl1;
        this.l5 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S4500000_46(C853280XSp c853280XSp, C853280XSp c853280XSp2, String str, MFTopTabComponent mFTopTabComponent, String str2, String str3, String str4, C1758680vl1 c1758680vl1, List<C1790480waJ> list, Function1<? super Integer, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l6 = c853280XSp;
        this.s2 = c853280XSp2;
        this.l8 = str;
        this.s3 = mFTopTabComponent;
        this.s0 = str2;
        this.s1 = str3;
        this.l4 = str4;
        this.l7 = c1758680vl1;
        this.l5 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S4500000_46(String str, String str2, MFTopTabComponent mFTopTabComponent, String str3, String str4, String str5, C853280XSp c853280XSp, C1758680vl1 c1758680vl1, List<C1790480waJ> list, Function1<? super Integer, Unit> function1) {
        super(0);
        this.$t = function1;
        this.s2 = str;
        this.l8 = str2;
        this.s3 = mFTopTabComponent;
        this.s0 = str3;
        this.s1 = str4;
        this.l6 = str5;
        this.l4 = c853280XSp;
        this.l7 = c1758680vl1;
        this.l5 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S4500000_46(C853280XSp c853280XSp, C853280XSp c853280XSp2, String str, MPFBottomTabComponent mPFBottomTabComponent, String str2, String str3, String str4, C1758680vl1 c1758680vl1, List<C1790480waJ> list, Function1<? super Integer, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l6 = c853280XSp;
        this.s2 = c853280XSp2;
        this.l8 = str;
        this.s3 = mPFBottomTabComponent;
        this.s0 = str2;
        this.s1 = str3;
        this.l4 = str4;
        this.l7 = c1758680vl1;
        this.l5 = list;
    }
}
