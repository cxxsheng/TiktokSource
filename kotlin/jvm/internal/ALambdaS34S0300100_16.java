package kotlin.jvm.internal;

import X.C1339120kqJ;
import X.C683860QlJ;
import X.C695470R9q;
import X.C695510R9u;
import X.C698970RNc;
import android.widget.ImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.ratio.ratiofunction.RecordRatioImpl;
import com.ss.android.ugc.aweme.shortvideo.record.AnimType;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public class ALambdaS34S0300100_16 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS34S0300100_16 aLambdaS34S0300100_16) {
        ((C683860QlJ) aLambdaS34S0300100_16.l2).LIZ((C698970RNc) aLambdaS34S0300100_16.l0, System.currentTimeMillis() - aLambdaS34S0300100_16.j3, System.currentTimeMillis() - ((Ref.LongRef) aLambdaS34S0300100_16.l1).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS34S0300100_16 aLambdaS34S0300100_16) {
        int i = C695470R9q.LIZ[((AnimType) aLambdaS34S0300100_16.l1).ordinal()];
        if (i != 1) {
            if (i == 2) {
                RecordRatioImpl recordRatioImpl = (RecordRatioImpl) aLambdaS34S0300100_16.l2;
                if (recordRatioImpl.g == 2) {
                    recordRatioImpl.g = 0;
                }
            }
        } else {
            RecordRatioImpl recordRatioImpl2 = (RecordRatioImpl) aLambdaS34S0300100_16.l2;
            if (recordRatioImpl2.f == 2) {
                recordRatioImpl2.f = 0;
            }
        }
        RecordRatioImpl recordRatioImpl3 = (RecordRatioImpl) aLambdaS34S0300100_16.l2;
        if (recordRatioImpl3.g == 0 && recordRatioImpl3.f == 0) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hide blur ");
            sb.append(((AnimType) aLambdaS34S0300100_16.l1).name());
            sb.append(" delay: ");
            sb.append(aLambdaS34S0300100_16.j3);
            ToolsLogUtil.i(c1339120kqJ, "Photo 3:4", StringBuilderCache.release(sb));
            Function0 function0 = (Function0) aLambdaS34S0300100_16.l0;
            if (function0 != null) {
                function0.invoke();
            }
            if (((Function0) aLambdaS34S0300100_16.l0) == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onAnimationEnd, delay: ");
                sb2.append(aLambdaS34S0300100_16.j3);
                sb2.append(" ms ");
                C695510R9u.LIZ(StringBuilderCache.release(sb2));
            }
            ImageView imageView = ((RecordRatioImpl) aLambdaS34S0300100_16.l2).i;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            Function0<Unit> function02 = ((RecordRatioImpl) aLambdaS34S0300100_16.l2).r;
            if (function02 != null) {
                function02.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS34S0300100_16) (LINE:84017161) kotlin.jvm.internal.ALambdaS34S0300100_16.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS34S0300100_16(AnimType animType, AnimType animType2, RecordRatioImpl recordRatioImpl, long j, Function0<Unit> function0) {
        Object obj;
        super(0);
        this.$t = function0;
        this.l1 = animType;
        this.l2 = animType2;
        this.j3 = recordRatioImpl;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0300100_16(C683860QlJ c683860QlJ, C698970RNc c698970RNc, long j, Ref.LongRef longRef, int i) {
        super(0);
        this.$t = i;
        this.l2 = c683860QlJ;
        this.l0 = c698970RNc;
        this.j3 = j;
        this.l1 = longRef;
    }
}
