package kotlin.jvm.internal;

import X.C1758680vl1;
import X.C1791600wc7;
import X.C1BVM;
import X.C1BXW;
import X.C853280XSp;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public class ALambdaS2S3600000_46 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S3600000_46 aLambdaS2S3600000_46, Object obj) {
        C1BXW c1bxw;
        C1791600wc7 verifyResult = (C1791600wc7) obj;
        Intrinsics.checkNotNullParameter(verifyResult, "verifyResult");
        C1BXW c1bxw2 = ((MPFBottomTabComponent) aLambdaS2S3600000_46.l8).y;
        if (c1bxw2 != null) {
            c1bxw2.LJIILIIL(aLambdaS2S3600000_46.s1, (BadgeTask) aLambdaS2S3600000_46.l4);
        }
        if (verifyResult.LJ()) {
            C1BXW c1bxw3 = ((MPFBottomTabComponent) aLambdaS2S3600000_46.l8).y;
            if (c1bxw3 != null) {
                c1bxw3.LJIIIZ(4, aLambdaS2S3600000_46.s1, "");
            }
            ((C853280XSp) aLambdaS2S3600000_46.l6).LJ = C1BVM.LIZ((MPFBottomTabComponent) aLambdaS2S3600000_46.l8, aLambdaS2S3600000_46.s1, (String) ((Ref.ObjectRef) aLambdaS2S3600000_46.l7).element, "BadgeText", aLambdaS2S3600000_46.s2, null);
            int iLLIZ = ((MPFBottomTabComponent) aLambdaS2S3600000_46.l8).LLIZ(aLambdaS2S3600000_46.s1, aLambdaS2S3600000_46.s2, aLambdaS2S3600000_46.s0, (String) ((Ref.ObjectRef) aLambdaS2S3600000_46.l7).element, (C853280XSp) aLambdaS2S3600000_46.l6, verifyResult, (C1758680vl1) aLambdaS2S3600000_46.l3);
            if (iLLIZ != 2 && (c1bxw = ((MPFBottomTabComponent) aLambdaS2S3600000_46.l8).y) != null) {
                c1bxw.LJIILJJIL(aLambdaS2S3600000_46.s1, (BadgeTask) aLambdaS2S3600000_46.l4);
            }
            Function1 function1 = (Function1) aLambdaS2S3600000_46.l5;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(iLLIZ));
            }
        } else {
            Function1 function12 = (Function1) aLambdaS2S3600000_46.l5;
            if (function12 != null) {
                function12.invoke(2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S3600000_46 aLambdaS2S3600000_46, Object obj) {
        C1BXW c1bxw;
        C1791600wc7 verifyResult = (C1791600wc7) obj;
        Intrinsics.checkNotNullParameter(verifyResult, "verifyResult");
        C1BXW c1bxw2 = ((MPFBottomTabComponent) aLambdaS2S3600000_46.l8).y;
        if (c1bxw2 != null) {
            c1bxw2.LJIILIIL(aLambdaS2S3600000_46.s2, (BadgeTask) aLambdaS2S3600000_46.l3);
        }
        if (verifyResult.LJ()) {
            C1BXW c1bxw3 = ((MPFBottomTabComponent) aLambdaS2S3600000_46.l8).y;
            if (c1bxw3 != null) {
                c1bxw3.LJIIIZ(4, aLambdaS2S3600000_46.s2, "");
            }
            ((C853280XSp) aLambdaS2S3600000_46.l6).LJ = C1BVM.LIZ((MPFBottomTabComponent) aLambdaS2S3600000_46.l8, aLambdaS2S3600000_46.s2, (String) ((Ref.ObjectRef) aLambdaS2S3600000_46.l7).element, aLambdaS2S3600000_46.s0, null, (Integer) aLambdaS2S3600000_46.l5);
            int iLLJ = ((MPFBottomTabComponent) aLambdaS2S3600000_46.l8).LLJ(aLambdaS2S3600000_46.s2, (Integer) aLambdaS2S3600000_46.l5, aLambdaS2S3600000_46.s1, (String) ((Ref.ObjectRef) aLambdaS2S3600000_46.l7).element, (C853280XSp) aLambdaS2S3600000_46.l6, verifyResult, null);
            if (iLLJ != 2 && (c1bxw = ((MPFBottomTabComponent) aLambdaS2S3600000_46.l8).y) != null) {
                c1bxw.LJIILJJIL(aLambdaS2S3600000_46.s2, (BadgeTask) aLambdaS2S3600000_46.l3);
            }
            Function1 function1 = (Function1) aLambdaS2S3600000_46.l4;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(iLLJ));
            }
        } else {
            Function1 function12 = (Function1) aLambdaS2S3600000_46.l4;
            if (function12 != null) {
                function12.invoke(2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S3600000_46 aLambdaS2S3600000_46, Object obj) {
        C1BXW c1bxw;
        C1791600wc7 verifyResult = (C1791600wc7) obj;
        Intrinsics.checkNotNullParameter(verifyResult, "verifyResult");
        C1BXW c1bxw2 = ((MFTopTabComponent) aLambdaS2S3600000_46.l8).w;
        String str = "";
        if (c1bxw2 != null) {
            String str2 = aLambdaS2S3600000_46.s1;
            if (str2 == null) {
                str2 = "";
            }
            c1bxw2.LJIILIIL(str2, (BadgeTask) aLambdaS2S3600000_46.l4);
        }
        if (verifyResult.LJ()) {
            C1BXW c1bxw3 = ((MFTopTabComponent) aLambdaS2S3600000_46.l8).w;
            if (c1bxw3 != null) {
                String str3 = aLambdaS2S3600000_46.s1;
                if (str3 == null) {
                    str3 = "";
                }
                c1bxw3.LJIIIZ(4, str3, "");
            }
            ((C853280XSp) aLambdaS2S3600000_46.l6).LJ = C1BVM.LIZ((MFTopTabComponent) aLambdaS2S3600000_46.l8, aLambdaS2S3600000_46.s1, (String) ((Ref.ObjectRef) aLambdaS2S3600000_46.l7).element, "BadgeText", aLambdaS2S3600000_46.s2, null);
            int iLLILLL = ((MFTopTabComponent) aLambdaS2S3600000_46.l8).LLILLL(aLambdaS2S3600000_46.s1, aLambdaS2S3600000_46.s2, aLambdaS2S3600000_46.s0, (String) ((Ref.ObjectRef) aLambdaS2S3600000_46.l7).element, (C853280XSp) aLambdaS2S3600000_46.l6, verifyResult, (C1758680vl1) aLambdaS2S3600000_46.l3);
            if (iLLILLL != 2 && (c1bxw = ((MFTopTabComponent) aLambdaS2S3600000_46.l8).w) != null) {
                String str4 = aLambdaS2S3600000_46.s1;
                if (str4 != null) {
                    str = str4;
                }
                c1bxw.LJIILJJIL(str, (BadgeTask) aLambdaS2S3600000_46.l4);
            }
            Function1 function1 = (Function1) aLambdaS2S3600000_46.l5;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(iLLILLL));
            }
        } else {
            Function1 function12 = (Function1) aLambdaS2S3600000_46.l5;
            if (function12 != null) {
                function12.invoke(2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S3600000_46(MPFBottomTabComponent mPFBottomTabComponent, MPFBottomTabComponent mPFBottomTabComponent2, String str, BadgeTask badgeTask, C853280XSp c853280XSp, Ref.ObjectRef<String> objectRef, String str2, Integer num, String str3, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l8 = mPFBottomTabComponent;
        this.s2 = mPFBottomTabComponent2;
        this.l3 = str;
        this.l6 = badgeTask;
        this.l7 = c853280XSp;
        this.s0 = objectRef;
        this.l5 = str2;
        this.s1 = num;
        this.l4 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S3600000_46(MFTopTabComponent mFTopTabComponent, MFTopTabComponent mFTopTabComponent2, String str, BadgeTask badgeTask, C853280XSp c853280XSp, Ref.ObjectRef<String> objectRef, String str2, String str3, C1758680vl1 c1758680vl1, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l8 = mFTopTabComponent;
        this.s1 = mFTopTabComponent2;
        this.l4 = str;
        this.l6 = badgeTask;
        this.l7 = c853280XSp;
        this.s2 = objectRef;
        this.s0 = str2;
        this.l3 = str3;
        this.l5 = c1758680vl1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S3600000_46(MPFBottomTabComponent mPFBottomTabComponent, MPFBottomTabComponent mPFBottomTabComponent2, String str, BadgeTask badgeTask, C853280XSp c853280XSp, Ref.ObjectRef<String> objectRef, String str2, String str3, C1758680vl1 c1758680vl1, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l8 = mPFBottomTabComponent;
        this.s1 = mPFBottomTabComponent2;
        this.l4 = str;
        this.l6 = badgeTask;
        this.l7 = c853280XSp;
        this.s2 = objectRef;
        this.s0 = str2;
        this.l3 = str3;
        this.l5 = c1758680vl1;
    }
}
