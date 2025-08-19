package kotlin.jvm.internal;

import X.C271280AdP;
import com.bytedance.android.live.ktv.common.karaokestation.viewmodel.CommonOrderSongViewModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes51.dex */
public class ALambdaS1S0301100_5 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0301100_5 aLambdaS1S0301100_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CommonOrderSongViewModel) aLambdaS1S0301100_5.l2).a.LJFF(false, it, (C271280AdP) aLambdaS1S0301100_5.l0, aLambdaS1S0301100_5.j4);
        Map<Integer, Boolean> map = ((CommonOrderSongViewModel) aLambdaS1S0301100_5.l2).b;
        Integer numValueOf = Integer.valueOf(aLambdaS1S0301100_5.i3);
        Boolean bool = Boolean.FALSE;
        map.put(numValueOf, bool);
        Function1 function1 = (Function1) aLambdaS1S0301100_5.l1;
        if (function1 != null) {
            function1.invoke(bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0301100_5 aLambdaS1S0301100_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CommonOrderSongViewModel) aLambdaS1S0301100_5.l2).a.LJFF(false, it, (C271280AdP) aLambdaS1S0301100_5.l0, aLambdaS1S0301100_5.j4);
        Map<Integer, Boolean> map = ((CommonOrderSongViewModel) aLambdaS1S0301100_5.l2).b;
        Integer numValueOf = Integer.valueOf(aLambdaS1S0301100_5.i3);
        Boolean bool = Boolean.FALSE;
        map.put(numValueOf, bool);
        Function1 function1 = (Function1) aLambdaS1S0301100_5.l1;
        if (function1 != null) {
            function1.invoke(bool);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:int), (r1 I:kotlin.jvm.internal.ALambdaS1S0301100_5) (LINE:100859913) kotlin.jvm.internal.ALambdaS1S0301100_5.i3 int, block:B:2:0x0000 */
    public ALambdaS1S0301100_5(CommonOrderSongViewModel commonOrderSongViewModel, CommonOrderSongViewModel commonOrderSongViewModel2, C271280AdP c271280AdP, long j, int i, Function1<? super Boolean, Unit> function1) {
        int i2;
        super(1);
        this.$t = function1;
        this.l2 = commonOrderSongViewModel;
        this.l0 = commonOrderSongViewModel2;
        this.j4 = c271280AdP;
        this.i3 = i2;
        this.l1 = i;
    }
}
