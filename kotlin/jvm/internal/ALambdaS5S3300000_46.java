package kotlin.jvm.internal;

import X.C1791600wc7;
import X.C1BVM;
import X.C1BVN;
import X.C1BVS;
import X.C1BVT;
import X.C2210191BVm;
import X.C2210231BVq;
import X.C2210601BXb;
import X.C972920bJf;
import X.InterfaceC1790950wb4;
import X.InterfaceC2210491BWq;
import com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes42.dex */
public class ALambdaS5S3300000_46 extends Lambda implements Function2 {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S3300000_46 aLambdaS5S3300000_46, Object obj, Object obj2) {
        int i;
        int iLJIILIIL;
        C1791600wc7 verifyResult = (C1791600wc7) obj;
        InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) obj2;
        Intrinsics.checkNotNullParameter(verifyResult, "verifyResult");
        if (verifyResult.LJ()) {
            MFTopTabComponent mFTopTabComponent = (MFTopTabComponent) aLambdaS5S3300000_46.l5;
            String str = aLambdaS5S3300000_46.s2;
            Integer num = (Integer) aLambdaS5S3300000_46.l4;
            String str2 = aLambdaS5S3300000_46.s1;
            String str3 = aLambdaS5S3300000_46.s0;
            if (mFTopTabComponent.LLIILZL(str) != null) {
                C1BVN c1bvn = mFTopTabComponent.l;
                i = 0;
                if (c1bvn != null) {
                    iLJIILIIL = c1bvn.LJIILIIL(str, str2, str3, verifyResult, true);
                } else {
                    iLJIILIIL = 0;
                }
                if (num != null && num.intValue() > 0 && iLJIILIIL != 0) {
                    i = iLJIILIIL != 1 ? iLJIILIIL != 4 ? 5 : 4 : 3;
                }
            } else {
                i = 7;
            }
            C2210231BVq.LIZIZ((Function1) aLambdaS5S3300000_46.l3, i, interfaceC1790950wb4, null, 4);
        } else {
            C2210231BVq.LIZ((Function1) aLambdaS5S3300000_46.l3, C2210231BVq.LIZJ(verifyResult, interfaceC1790950wb4), interfaceC1790950wb4, null, null, null, 28);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S3300000_46 aLambdaS5S3300000_46, Object obj, Object obj2) {
        Pair<Integer, Runnable> pairLIZLLL;
        int i;
        C2210601BXb pzResult = (C2210601BXb) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(pzResult, "pzResult");
        C1791600wc7 c1791600wc7 = pzResult.LIZ;
        Function3<? super C2210601BXb, ? super Boolean, ? super BadgeTask, Unit> function3 = ((C1BVS) aLambdaS5S3300000_46.l5).LJIIIZ;
        if (function3 != null) {
            function3.invoke(pzResult, Boolean.valueOf(zBooleanValue), (BadgeTask) aLambdaS5S3300000_46.l4);
        }
        if (c1791600wc7.LJ()) {
            C1BVT c1bvt = (C1BVT) aLambdaS5S3300000_46.l3;
            int i2 = 0;
            if (c1bvt != null) {
                pairLIZLLL = c1bvt.LIZLLL(aLambdaS5S3300000_46.s2, aLambdaS5S3300000_46.s1, aLambdaS5S3300000_46.s0, c1791600wc7);
            } else if (c1791600wc7.LIZ()) {
                pairLIZLLL = TuplesKt.to(1, null);
            } else {
                pairLIZLLL = TuplesKt.to(0, null);
            }
            int iIntValue = pairLIZLLL.getFirst().intValue();
            Runnable second = pairLIZLLL.getSecond();
            Function2<? super Integer, ? super Runnable, Unit> function2 = ((C1BVS) aLambdaS5S3300000_46.l5).LJIIJ;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(iIntValue), second);
            }
            if (!Intrinsics.areEqual(aLambdaS5S3300000_46.s0, "RedDot") && iIntValue != 0) {
                i = 1;
            } else {
                i = 0;
            }
            InterfaceC2210491BWq interfaceC2210491BWq = ((C1BVS) aLambdaS5S3300000_46.l5).LJII;
            if (interfaceC2210491BWq != null) {
                C2210191BVm c2210191BVm = new C2210191BVm((BadgeTask) aLambdaS5S3300000_46.l4, pzResult, iIntValue);
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        i2 = 4;
                        if (iIntValue != 4) {
                            i2 = 5;
                        }
                    } else {
                        i2 = 3;
                    }
                }
                interfaceC2210491BWq.LIZ(i, c2210191BVm, new C972920bJf(i2, null, null));
            }
        } else {
            InterfaceC2210491BWq interfaceC2210491BWq2 = ((C1BVS) aLambdaS5S3300000_46.l5).LJII;
            if (interfaceC2210491BWq2 != null) {
                C1BVM.LIZIZ(interfaceC2210491BWq2, C2210231BVq.LIZJ(c1791600wc7, pzResult.LIZIZ), pzResult.LIZIZ, null, 28);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S3300000_46(MFTopTabComponent mFTopTabComponent, MFTopTabComponent mFTopTabComponent2, String str, Integer num, String str2, String str3, Function1<? super C972920bJf, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l5 = mFTopTabComponent;
        this.s2 = mFTopTabComponent2;
        this.l4 = str;
        this.s1 = num;
        this.s0 = str2;
        this.l3 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S3300000_46(C1BVS c1bvs, BadgeTask badgeTask, C1BVT c1bvt, String str, String str2, String str3, int i) {
        super(2);
        this.$t = i;
        this.l5 = c1bvs;
        this.l4 = badgeTask;
        this.l3 = c1bvt;
        this.s2 = str;
        this.s1 = str2;
        this.s0 = str3;
    }
}
