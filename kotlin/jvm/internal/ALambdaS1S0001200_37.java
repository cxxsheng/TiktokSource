package kotlin.jvm.internal;

import X.C0UVE;
import X.C1898250zO8;
import X.C1898260zO9;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class ALambdaS1S0001200_37 extends Lambda implements Function1 {
    public final int $t;
    public int i0;
    public long j1;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0001200_37 aLambdaS1S0001200_37, Object obj) {
        C1898260zO9 postState = (C1898260zO9) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        C0UVE c0uve = postState.LIZIZ;
        long j = aLambdaS1S0001200_37.j1;
        int i = aLambdaS1S0001200_37.i0;
        float f = (j / aLambdaS1S0001200_37.j2) * 100;
        c0uve.getClass();
        return C1898260zO9.LIZ(postState, false, new C0UVE(f, i, j), null, null, null, false, null, 253);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0001200_37 aLambdaS1S0001200_37, Object obj) {
        C1898250zO8 postState = (C1898250zO8) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        C0UVE c0uve = postState.LJ;
        long j = aLambdaS1S0001200_37.j1;
        int i = aLambdaS1S0001200_37.i0;
        float f = (j / aLambdaS1S0001200_37.j2) * 100;
        c0uve.getClass();
        return C1898250zO8.LIZ(postState, false, null, new C0UVE(f, i, j), null, null, null, false, null, 4079);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0001200_37(long j, int i, long j2, int i2) {
        super(1);
        this.$t = i2;
        this.j1 = j;
        this.i0 = i;
        this.j2 = j2;
    }
}
