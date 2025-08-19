package kotlin.jvm.internal;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState;
import kotlin.jvm.functions.Function0;

/* loaded from: classes54.dex */
public class ALambdaS15S0002000_8 extends Lambda implements Function0 {
    public final int $t;
    public int i0;
    public int i1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S0002000_8 aLambdaS15S0002000_8) {
        return new LazyListState(aLambdaS15S0002000_8.i0, aLambdaS15S0002000_8.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S0002000_8 aLambdaS15S0002000_8) {
        return new LazyGridState(aLambdaS15S0002000_8.i0, aLambdaS15S0002000_8.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS15S0002000_8 aLambdaS15S0002000_8) {
        return new LazyStaggeredGridState(aLambdaS15S0002000_8.i0, aLambdaS15S0002000_8.i1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S0002000_8(int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.i0 = i;
        this.i1 = i2;
    }
}
