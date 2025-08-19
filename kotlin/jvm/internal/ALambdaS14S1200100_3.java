package kotlin.jvm.internal;

import X.C1623080sEJ;
import X.C1888507Lc;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class ALambdaS14S1200100_3 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S1200100_3 aLambdaS14S1200100_3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start action ");
        sb.append(aLambdaS14S1200100_3.s0);
        sb.append(' ');
        sb.append((C1888507Lc) aLambdaS14S1200100_3.l2);
        sb.append(" - ");
        sb.append(aLambdaS14S1200100_3.j3);
        ALogger.i("NewToolbarLog", StringBuilderCache.release(sb));
        ((Function1) aLambdaS14S1200100_3.l1).invoke((C1888507Lc) aLambdaS14S1200100_3.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S1200100_3 aLambdaS14S1200100_3) {
        String strLLIZ = C1623080sEJ.LIZIZ.LLIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start action ");
        sb.append(aLambdaS14S1200100_3.s0);
        sb.append(' ');
        sb.append((C1888507Lc) aLambdaS14S1200100_3.l2);
        sb.append(" - ");
        sb.append(aLambdaS14S1200100_3.j3);
        ALogger.i(strLLIZ, StringBuilderCache.release(sb));
        ((Function1) aLambdaS14S1200100_3.l1).invoke((C1888507Lc) aLambdaS14S1200100_3.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS14S1200100_3) (LINE:84017161) kotlin.jvm.internal.ALambdaS14S1200100_3.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS14S1200100_3(String str, String str2, C1888507Lc c1888507Lc, long j, Function1<? super C1888507Lc, Unit> function1) {
        Object obj;
        super(0);
        this.$t = function1;
        this.s0 = str;
        this.l2 = str2;
        this.j3 = c1888507Lc;
        this.l1 = obj;
    }
}
