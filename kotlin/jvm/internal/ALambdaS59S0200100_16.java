package kotlin.jvm.internal;

import X.C698100RJt;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.photo.jump.tasks.HDRenderFrameTask;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS59S0200100_16 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS59S0200100_16 aLambdaS59S0200100_16) {
        HDRenderFrameTask hDRenderFrameTask = (HDRenderFrameTask) aLambdaS59S0200100_16.l1;
        long j = aLambdaS59S0200100_16.j2;
        C698100RJt c698100RJt = (C698100RJt) aLambdaS59S0200100_16.l0;
        hDRenderFrameTask.getClass();
        HDRenderFrameTask.LJII(j, c698100RJt);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS59S0200100_16 aLambdaS59S0200100_16) {
        ((ImEditOutData) aLambdaS59S0200100_16.l0).setCompileCost(System.currentTimeMillis() - aLambdaS59S0200100_16.j2);
        ((Function1) aLambdaS59S0200100_16.l1).invoke((ImEditOutData) aLambdaS59S0200100_16.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S0200100_16(HDRenderFrameTask hDRenderFrameTask, long j, C698100RJt c698100RJt, int i) {
        super(0);
        this.$t = i;
        this.l1 = hDRenderFrameTask;
        this.j2 = j;
        this.l0 = c698100RJt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS59S0200100_16) (LINE:67305479) kotlin.jvm.internal.ALambdaS59S0200100_16.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS59S0200100_16(ImEditOutData imEditOutData, ImEditOutData imEditOutData2, long j, Function1<? super ImEditOutData, ? extends Object> function1) {
        Object obj;
        super(0);
        this.$t = function1;
        this.l0 = imEditOutData;
        this.j2 = imEditOutData2;
        this.l1 = obj;
    }
}
