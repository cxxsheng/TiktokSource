package kotlin.jvm.internal;

import X.C1640740sgn;
import X.C1641900sif;
import X.C1642720sjz;
import X.C2511309m0;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RefreshMostlyUsedTabPinTopStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS1S0002100_32 extends Lambda implements Function1 {
    public final int $t;
    public int i0;
    public int i1;
    public long j2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0002100_32 aLambdaS1S0002100_32, Object obj) {
        ExtraResponse extraResponse = (ExtraResponse) obj;
        C1642720sjz c1642720sjzLJ = C1641900sif.LJ();
        if (c1642720sjzLJ != null) {
            c1642720sjzLJ.LIZ(new RefreshMostlyUsedTabPinTopStatus(((C2511309m0) extraResponse.LIZJ).b, aLambdaS1S0002100_32.i0));
        }
        C1640740sgn.LIZ.LJIJI(aLambdaS1S0002100_32.i1, aLambdaS1S0002100_32.j2, Integer.valueOf(((C2511309m0) extraResponse.LIZJ).b), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0002100_32 aLambdaS1S0002100_32, Object obj) {
        Throwable th = (Throwable) obj;
        int i = 1;
        if (aLambdaS1S0002100_32.i1 == 1) {
            i = 2;
        }
        C1642720sjz c1642720sjzLJ = C1641900sif.LJ();
        if (c1642720sjzLJ != null) {
            c1642720sjzLJ.LIZ(new RefreshMostlyUsedTabPinTopStatus(i, aLambdaS1S0002100_32.i0));
        }
        C1640740sgn.LIZ.LJIJI(aLambdaS1S0002100_32.i1, aLambdaS1S0002100_32.j2, null, th);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS1S0002100_32(int r3, int r4, long r5, int r7) {
        /*
            r2 = this;
            r2.$t = r7
            if (r7 == 0) goto L10
            r1 = r2
            r1.i1 = r3
            r1.i0 = r4
            r1.j2 = r5
            r0 = 1
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.i0 = r3
            r1.i1 = r4
            r1.j2 = r5
            r0 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S0002100_32.<init>(int, int, long, int):void");
    }
}
