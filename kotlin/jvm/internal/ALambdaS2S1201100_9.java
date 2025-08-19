package kotlin.jvm.internal;

import X.C0A26;
import X.C0GKC;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS2S1201100_9 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public long j4;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S1201100_9 aLambdaS2S1201100_9, Object obj) {
        Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        ((InfiniAICreationNewComponent) aLambdaS2S1201100_9.l2).a1(effect);
        InfiniAICreationNewComponent infiniAICreationNewComponent = (InfiniAICreationNewComponent) aLambdaS2S1201100_9.l2;
        MapModeKtxKt.runOnUiThread(infiniAICreationNewComponent, 0L, new ALambdaS283S0300000_9(infiniAICreationNewComponent, (InfiniAICreationNewComponent) effect, (Effect) aLambdaS2S1201100_9.l1, (Function1<? super Effect, Unit>) 21));
        C0GKC.LIZJ(aLambdaS2S1201100_9.i3, aLambdaS2S1201100_9.j4, aLambdaS2S1201100_9.s0, null, null, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S1201100_9 aLambdaS2S1201100_9, Object obj) {
        String msg;
        ExceptionResult exceptionResult = (ExceptionResult) obj;
        Integer numValueOf = null;
        MapModeKtxKt.runOnUiThread((InfiniAICreationNewComponent) aLambdaS2S1201100_9.l2, 0L, new ALambdaS840S0100000_9((Function0) aLambdaS2S1201100_9.l1, (Function0<? extends ArrayList<C0A26>>) 356));
        String str = aLambdaS2S1201100_9.s0;
        int i = aLambdaS2S1201100_9.i3;
        long j = aLambdaS2S1201100_9.j4;
        if (exceptionResult != null) {
            numValueOf = Integer.valueOf(exceptionResult.getErrorCode());
            msg = exceptionResult.getMsg();
        } else {
            msg = null;
        }
        C0GKC.LIZJ(i, j, str, numValueOf, msg, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x000b: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS2S1201100_9) (LINE:100859915) kotlin.jvm.internal.ALambdaS2S1201100_9.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS2S1201100_9(InfiniAICreationNewComponent infiniAICreationNewComponent, InfiniAICreationNewComponent infiniAICreationNewComponent2, String str, int i, long j, Function1<? super Effect, Unit> function1) {
        Object obj;
        super(1);
        this.$t = function1;
        this.l2 = infiniAICreationNewComponent;
        this.s0 = infiniAICreationNewComponent2;
        this.i3 = str;
        this.j4 = i;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x000b: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS2S1201100_9) (LINE:100925451) kotlin.jvm.internal.ALambdaS2S1201100_9.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS2S1201100_9(InfiniAICreationNewComponent infiniAICreationNewComponent, InfiniAICreationNewComponent infiniAICreationNewComponent2, String str, int i, long j, Function0<Unit> function0) {
        Object obj;
        super(1);
        this.$t = function0;
        this.l2 = infiniAICreationNewComponent;
        this.s0 = infiniAICreationNewComponent2;
        this.i3 = str;
        this.j4 = i;
        this.l1 = obj;
    }
}
