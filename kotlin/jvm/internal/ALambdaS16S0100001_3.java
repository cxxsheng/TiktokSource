package kotlin.jvm.internal;

import X.C1963107fm;
import com.bytedance.android.livesdk.utils.AnAnimator;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class ALambdaS16S0100001_3 extends Lambda implements Function1 {
    public final int $t;
    public float f1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS16S0100001_3 aLambdaS16S0100001_3, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.together(new ALambdaS16S0100001_3((C1963107fm) aLambdaS16S0100001_3.l0, aLambdaS16S0100001_3.f1, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS16S0100001_3 aLambdaS16S0100001_3, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.together(new ALambdaS16S0100001_3((C1963107fm) aLambdaS16S0100001_3.l0, aLambdaS16S0100001_3.f1, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S0100001_3 aLambdaS16S0100001_3, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setTargets(CollectionsKt__CollectionsJVMKt.listOf(((C1963107fm) aLambdaS16S0100001_3.l0).LJIIJJI));
        play.setDuration(240L);
        play.alpha(new float[]{aLambdaS16S0100001_3.f1, 0.0f}, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS16S0100001_3 aLambdaS16S0100001_3, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setTargets(CollectionsKt__CollectionsJVMKt.listOf(((C1963107fm) aLambdaS16S0100001_3.l0).LJIIJJI));
        play.setDuration(240L);
        play.alpha(new float[]{aLambdaS16S0100001_3.f1, 0.0f}, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S0100001_3 aLambdaS16S0100001_3, Object obj) {
        ManyAnimator together = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(together, "$this$together");
        together.play(new ALambdaS887S0100000_3((C1963107fm) aLambdaS16S0100001_3.l0, 572));
        together.play(new ALambdaS887S0100000_3((C1963107fm) aLambdaS16S0100001_3.l0, 574));
        together.play(new ALambdaS16S0100001_3((C1963107fm) aLambdaS16S0100001_3.l0, aLambdaS16S0100001_3.f1, 0));
        together.play(new ALambdaS887S0100000_3((C1963107fm) aLambdaS16S0100001_3.l0, 575));
        together.play(new ALambdaS887S0100000_3((C1963107fm) aLambdaS16S0100001_3.l0, 576));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS16S0100001_3 aLambdaS16S0100001_3, Object obj) {
        ManyAnimator together = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(together, "$this$together");
        together.play(new ALambdaS887S0100000_3((C1963107fm) aLambdaS16S0100001_3.l0, 584));
        together.play(new ALambdaS887S0100000_3((C1963107fm) aLambdaS16S0100001_3.l0, 586));
        together.play(new ALambdaS16S0100001_3((C1963107fm) aLambdaS16S0100001_3.l0, aLambdaS16S0100001_3.f1, 3));
        together.play(new ALambdaS887S0100000_3((C1963107fm) aLambdaS16S0100001_3.l0, 587));
        together.play(new ALambdaS887S0100000_3((C1963107fm) aLambdaS16S0100001_3.l0, 588));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0100001_3(C1963107fm c1963107fm, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1963107fm;
        this.f1 = f;
    }
}
