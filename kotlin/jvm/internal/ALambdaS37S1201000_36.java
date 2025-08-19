package kotlin.jvm.internal;

import X.C1859830yOA;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.FoldGroupBox;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.FoldGroupBoxSessionInteract;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public class ALambdaS37S1201000_36 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S1201000_36 aLambdaS37S1201000_36) {
        C1859830yOA c1859830yOALJIIIIZZ = C1859830yOA.LJIIIIZZ();
        Conversation conversation = (Conversation) aLambdaS37S1201000_36.l1;
        int i = aLambdaS37S1201000_36.i3;
        FoldGroupBoxSessionInteract foldGroupBoxSessionInteract = new FoldGroupBoxSessionInteract((FoldGroupBox) aLambdaS37S1201000_36.l2, aLambdaS37S1201000_36.s0);
        c1859830yOALJIIIIZZ.getClass();
        C1859830yOA.LJIIJJI(conversation, i, foldGroupBoxSessionInteract);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS37S1201000_36 aLambdaS37S1201000_36) {
        C1859830yOA c1859830yOALJIIIIZZ = C1859830yOA.LJIIIIZZ();
        Conversation conversation = (Conversation) aLambdaS37S1201000_36.l1;
        int i = aLambdaS37S1201000_36.i3;
        FoldGroupBoxSessionInteract foldGroupBoxSessionInteract = new FoldGroupBoxSessionInteract((FoldGroupBox) aLambdaS37S1201000_36.l2, aLambdaS37S1201000_36.s0);
        c1859830yOALJIIIIZZ.getClass();
        C1859830yOA.LJIIJJI(conversation, i, foldGroupBoxSessionInteract);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S1201000_36(Conversation conversation, int i, FoldGroupBox foldGroupBox, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = conversation;
        this.i3 = i;
        this.l2 = foldGroupBox;
        this.s0 = str;
    }
}
