package kotlin.jvm.internal;

import X.C1609270rs2;
import X.C1609280rs3;
import X.C1609330rs8;
import X.C1609360rsB;
import X.C1609400rsF;
import X.C1609410rsG;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.android.livesdk.utils.AnAnimator;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS1S01100000_32 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l10;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public Object l9;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S01100000_32 aLambdaS1S01100000_32, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.play(new ALambdaS1S01100000_32((C1609360rsB) aLambdaS1S01100000_32.l9, (C1609280rs3) aLambdaS1S01100000_32.l10, (C1609400rsF) aLambdaS1S01100000_32.l5, (AccelerateDecelerateInterpolator) aLambdaS1S01100000_32.l0, (C1609400rsF) aLambdaS1S01100000_32.l6, (C1609400rsF) aLambdaS1S01100000_32.l7, (C1609400rsF) aLambdaS1S01100000_32.l8, (C1609400rsF) aLambdaS1S01100000_32.l2, (C1609400rsF) aLambdaS1S01100000_32.l3, (C1609400rsF) aLambdaS1S01100000_32.l4, (C1609400rsF) aLambdaS1S01100000_32.l1, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1S01100000_32 aLambdaS1S01100000_32, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.play(new ALambdaS1S01100000_32((C1609330rs8) aLambdaS1S01100000_32.l9, (C1609270rs2) aLambdaS1S01100000_32.l10, (C1609410rsG) aLambdaS1S01100000_32.l5, (AccelerateDecelerateInterpolator) aLambdaS1S01100000_32.l0, (C1609410rsG) aLambdaS1S01100000_32.l6, (C1609410rsG) aLambdaS1S01100000_32.l7, (C1609410rsG) aLambdaS1S01100000_32.l8, (C1609410rsG) aLambdaS1S01100000_32.l2, (C1609410rsG) aLambdaS1S01100000_32.l3, (C1609410rsG) aLambdaS1S01100000_32.l4, (C1609410rsG) aLambdaS1S01100000_32.l1, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S01100000_32 aLambdaS1S01100000_32, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setDuration(650L);
        play.setInterpolator(new LinearInterpolator());
        play.setOnStart(new ALambdaS863S0100000_32((C1609360rsB) aLambdaS1S01100000_32.l9, 279));
        play.setOnEnd(new ALambdaS557S0200000_32((C1609360rsB) aLambdaS1S01100000_32.l9, (C1609280rs3) aLambdaS1S01100000_32.l10, 52));
        play.floatValues(new float[]{0.0f, 1.0f}, null, new ALambdaS3S01000000_32((C1609400rsF) aLambdaS1S01100000_32.l5, (AccelerateDecelerateInterpolator) aLambdaS1S01100000_32.l0, (C1609400rsF) aLambdaS1S01100000_32.l6, (C1609400rsF) aLambdaS1S01100000_32.l7, (C1609400rsF) aLambdaS1S01100000_32.l8, (C1609360rsB) aLambdaS1S01100000_32.l9, (C1609400rsF) aLambdaS1S01100000_32.l2, (C1609400rsF) aLambdaS1S01100000_32.l3, (C1609400rsF) aLambdaS1S01100000_32.l4, (C1609400rsF) aLambdaS1S01100000_32.l1, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S01100000_32 aLambdaS1S01100000_32, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setDuration(650L);
        play.setInterpolator(new LinearInterpolator());
        play.setOnStart(new ALambdaS863S0100000_32((C1609330rs8) aLambdaS1S01100000_32.l9, 288));
        play.setOnEnd(new ALambdaS557S0200000_32((C1609330rs8) aLambdaS1S01100000_32.l9, (C1609270rs2) aLambdaS1S01100000_32.l10, 53));
        play.floatValues(new float[]{0.0f, 1.0f}, null, new ALambdaS3S01000000_32((C1609330rs8) aLambdaS1S01100000_32.l9, (C1609410rsG) aLambdaS1S01100000_32.l5, (AccelerateDecelerateInterpolator) aLambdaS1S01100000_32.l0, (C1609410rsG) aLambdaS1S01100000_32.l6, (C1609410rsG) aLambdaS1S01100000_32.l7, (C1609410rsG) aLambdaS1S01100000_32.l8, (C1609410rsG) aLambdaS1S01100000_32.l2, (C1609410rsG) aLambdaS1S01100000_32.l3, (C1609410rsG) aLambdaS1S01100000_32.l4, (C1609410rsG) aLambdaS1S01100000_32.l1, 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S01100000_32(C1609330rs8 c1609330rs8, C1609270rs2 c1609270rs2, C1609410rsG c1609410rsG, AccelerateDecelerateInterpolator accelerateDecelerateInterpolator, C1609410rsG c1609410rsG2, C1609410rsG c1609410rsG3, C1609410rsG c1609410rsG4, C1609410rsG c1609410rsG5, C1609410rsG c1609410rsG6, C1609410rsG c1609410rsG7, C1609410rsG c1609410rsG8, int i) {
        super(1);
        this.$t = i;
        this.l9 = c1609330rs8;
        this.l10 = c1609270rs2;
        this.l5 = c1609410rsG;
        this.l0 = accelerateDecelerateInterpolator;
        this.l6 = c1609410rsG2;
        this.l7 = c1609410rsG3;
        this.l8 = c1609410rsG4;
        this.l2 = c1609410rsG5;
        this.l3 = c1609410rsG6;
        this.l4 = c1609410rsG7;
        this.l1 = c1609410rsG8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S01100000_32(C1609360rsB c1609360rsB, C1609280rs3 c1609280rs3, C1609400rsF c1609400rsF, AccelerateDecelerateInterpolator accelerateDecelerateInterpolator, C1609400rsF c1609400rsF2, C1609400rsF c1609400rsF3, C1609400rsF c1609400rsF4, C1609400rsF c1609400rsF5, C1609400rsF c1609400rsF6, C1609400rsF c1609400rsF7, C1609400rsF c1609400rsF8, int i) {
        super(1);
        this.$t = i;
        this.l9 = c1609360rsB;
        this.l10 = c1609280rs3;
        this.l5 = c1609400rsF;
        this.l0 = accelerateDecelerateInterpolator;
        this.l6 = c1609400rsF2;
        this.l7 = c1609400rsF3;
        this.l8 = c1609400rsF4;
        this.l2 = c1609400rsF5;
        this.l3 = c1609400rsF6;
        this.l4 = c1609400rsF7;
        this.l1 = c1609400rsF8;
    }
}
