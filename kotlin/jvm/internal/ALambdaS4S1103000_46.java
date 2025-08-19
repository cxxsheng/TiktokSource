package kotlin.jvm.internal;

import X.C1BVU;
import X.C2210161BVj;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes42.dex */
public class ALambdaS4S1103000_46 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public int i3;
    public int i4;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S1103000_46 aLambdaS4S1103000_46) {
        C2210161BVj c2210161BVj = ((MFTopTabComponent) aLambdaS4S1103000_46.l1).f10379m;
        if (c2210161BVj != null) {
            c2210161BVj.LIZ(aLambdaS4S1103000_46.s0, aLambdaS4S1103000_46.i4, aLambdaS4S1103000_46.i2, aLambdaS4S1103000_46.i3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S1103000_46 aLambdaS4S1103000_46) {
        C1BVU c1bvuLLIILZL = ((MFTopTabComponent) aLambdaS4S1103000_46.l1).LLIILZL(aLambdaS4S1103000_46.s0);
        if (c1bvuLLIILZL != null) {
            c1bvuLLIILZL.v4(aLambdaS4S1103000_46.i2, aLambdaS4S1103000_46.i3, aLambdaS4S1103000_46.i4);
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS4S1103000_46(com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent r3, java.lang.String r4, int r5, int r6, int r7, int r8) {
        /*
            r2 = this;
            r2.$t = r8
            if (r8 == 0) goto L14
            r1 = r2
            r1.l1 = r3
            r1.s0 = r4
            r1.i2 = r5
            r1.i3 = r6
            r1.i4 = r7
            r0 = 0
        L10:
            r1.<init>(r0)
            return
        L14:
            r1 = r2
            r1.l1 = r3
            r1.s0 = r4
            r1.i4 = r5
            r1.i2 = r6
            r1.i3 = r7
            r0 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS4S1103000_46.<init>(com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent, java.lang.String, int, int, int, int):void");
    }
}
