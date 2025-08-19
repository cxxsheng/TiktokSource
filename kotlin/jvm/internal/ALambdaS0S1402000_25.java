package kotlin.jvm.internal;

import com.bytedance.ies.nle.editor_jni.NLEAlgorithmPath;
import com.bytedance.ies.nle.mediapublic.nlesession.runtimeapi.NLERhythmPointRuntimeImplPublic;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes19.dex */
public class ALambdaS0S1402000_25 extends Lambda implements Function0 {
    public final int $t;
    public int i5;
    public int i6;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1402000_25 aLambdaS0S1402000_25) {
        ((Ref.IntRef) aLambdaS0S1402000_25.l3).element = ((NLERhythmPointRuntimeImplPublic) aLambdaS0S1402000_25.l4).LLIIIJ(aLambdaS0S1402000_25.s0, aLambdaS0S1402000_25.i5, aLambdaS0S1402000_25.i6, false);
        ((CountDownLatch) aLambdaS0S1402000_25.l2).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1402000_25 aLambdaS0S1402000_25) {
        ((Ref.IntRef) aLambdaS0S1402000_25.l3).element = ((NLERhythmPointRuntimeImplPublic) aLambdaS0S1402000_25.l4).LLIIIILZ(aLambdaS0S1402000_25.s0, aLambdaS0S1402000_25.i5, aLambdaS0S1402000_25.i6, (NLEAlgorithmPath) aLambdaS0S1402000_25.l1);
        ((CountDownLatch) aLambdaS0S1402000_25.l2).countDown();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1402000_25(Ref.IntRef intRef, NLERhythmPointRuntimeImplPublic nLERhythmPointRuntimeImplPublic, String str, int i, int i2, NLEAlgorithmPath nLEAlgorithmPath, CountDownLatch countDownLatch, int i3) {
        super(0);
        this.$t = i3;
        this.l3 = intRef;
        this.l4 = nLERhythmPointRuntimeImplPublic;
        this.s0 = str;
        this.i5 = i;
        this.i6 = i2;
        this.l1 = nLEAlgorithmPath;
        this.l2 = countDownLatch;
    }
}
