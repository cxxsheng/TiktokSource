package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS1S1002100_18 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
    public long j3;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1002100_18 aLambdaS1S1002100_18, Object obj) {
        InfiniComposer infini = (InfiniComposer) obj;
        Intrinsics.checkNotNullParameter(infini, "$this$infini");
        infini.pack(new ALambdaS1S1002100_18(aLambdaS1S1002100_18.s0, aLambdaS1S1002100_18.i2, aLambdaS1S1002100_18.i1, aLambdaS1S1002100_18.j3, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1002100_18 aLambdaS1S1002100_18, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS2S1002000_9(aLambdaS1S1002100_18.s0, aLambdaS1S1002100_18.i2, aLambdaS1S1002100_18.i1, 1));
        pack.videoTransNoteComposer(new ALambdaS23S0000100_18(aLambdaS1S1002100_18.j3, 7));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1002100_18(String str, int i, int i2, long j, int i3) {
        super(1);
        this.$t = i3;
        this.s0 = str;
        this.i2 = i;
        this.i1 = i2;
        this.j3 = j;
    }
}
