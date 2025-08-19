package kotlin.jvm.internal;

import X.C0OL1;
import X.C583450Mnk;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public class ALambdaS0S0000200_14 extends Lambda implements Function1 {
    public final int $t;
    public long j0;
    public long j1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0000200_14 aLambdaS0S0000200_14, Object obj) {
        C0OL1 putImageFinalSetParam = (C0OL1) obj;
        Intrinsics.checkNotNullParameter(putImageFinalSetParam, "$this$putImageFinalSetParam");
        putImageFinalSetParam.LIZ = Long.valueOf(aLambdaS0S0000200_14.j0 + aLambdaS0S0000200_14.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0000200_14 aLambdaS0S0000200_14, Object obj) {
        C583450Mnk it = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJIILJJIL() == null) {
            return C583450Mnk.LIZ(it, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(aLambdaS0S0000200_14.j1), Long.valueOf(aLambdaS0S0000200_14.j0), null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -1, -1, 1073738751);
        }
        return it;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS0S0000200_14(long r3, long r5, int r7) {
        /*
            r2 = this;
            r2.$t = r7
            if (r7 == 0) goto Le
            r1 = r2
            r1.j1 = r3
            r1.j0 = r5
            r0 = 1
        La:
            r1.<init>(r0)
            return
        Le:
            r1 = r2
            r1.j0 = r3
            r1.j1 = r5
            r0 = 1
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S0000200_14.<init>(long, long, int):void");
    }
}
