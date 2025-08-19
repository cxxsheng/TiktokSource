package kotlin.jvm.internal;

import X.C0BPZ;
import android.view.View;
import com.bytedance.android.livesdk.utils.AnAnimator;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;
import kotlin.jvm.internal.ALambdaS118S0110000_3;
import kotlin.jvm.internal.ALambdaS27S0102000_3;
import kotlin.jvm.internal.ALambdaS7S0100002_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ALambdaS0S0112002_3 extends Lambda implements Function1 {
    public final int $t;
    public float f4;
    public float f5;
    public int i2;
    public int i3;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0112002_3 aLambdaS0S0112002_3, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.sequence(new ALambdaS0S0112002_3((View) aLambdaS0S0112002_3.l0, aLambdaS0S0112002_3.f4, aLambdaS0S0112002_3.f5, aLambdaS0S0112002_3.i3, aLambdaS0S0112002_3.i2, aLambdaS0S0112002_3.z1, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0112002_3 aLambdaS0S0112002_3, Object obj) {
        final ManyAnimator sequence = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(sequence, "$this$sequence");
        final View view = (View) aLambdaS0S0112002_3.l0;
        final float f = aLambdaS0S0112002_3.f4;
        final float f2 = aLambdaS0S0112002_3.f5;
        final int i = aLambdaS0S0112002_3.i3;
        final int i2 = aLambdaS0S0112002_3.i2;
        sequence.together(new Function1<ManyAnimator, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.button.utils.MorePanelButtonAnimUtils$showGuideAnim$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ManyAnimator manyAnimator) {
                ManyAnimator together = manyAnimator;
                Intrinsics.checkNotNullParameter(together, "$this$together");
                together.setInterpolator(new C0BPZ(0.42f, 0.0f, 1.0f, 1.0f));
                together.setDuration(300L);
                together.play(new ALambdaS7S0100002_3(view, f, f2, 0));
                together.play(new ALambdaS27S0102000_3(view, i, i2, 1));
                return Unit.INSTANCE;
            }
        });
        sequence.play(new ALambdaS7S0100002_3((View) aLambdaS0S0112002_3.l0, aLambdaS0S0112002_3.f5, aLambdaS0S0112002_3.f4, 1));
        sequence.play(new ALambdaS7S0100002_3((View) aLambdaS0S0112002_3.l0, aLambdaS0S0112002_3.f4, aLambdaS0S0112002_3.f5, 2));
        sequence.play(new ALambdaS7S0100002_3((View) aLambdaS0S0112002_3.l0, aLambdaS0S0112002_3.f5, aLambdaS0S0112002_3.f4, 3));
        final View view2 = (View) aLambdaS0S0112002_3.l0;
        final int i3 = aLambdaS0S0112002_3.i2;
        final int i4 = aLambdaS0S0112002_3.i3;
        final boolean z = aLambdaS0S0112002_3.z1;
        sequence.play(new Function1<AnAnimator, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.button.utils.MorePanelButtonAnimUtils$showGuideAnim$1$1$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AnAnimator anAnimator) {
                AnAnimator play = anAnimator;
                Intrinsics.checkNotNullParameter(play, "$this$play");
                sequence.delay(500L);
                play.setInterpolator(new C0BPZ(0.42f, 0.0f, 1.0f, 1.0f));
                play.setTargets(CollectionsKt__CollectionsJVMKt.listOf(view2));
                play.colors(new int[]{i3, i4}, AFLambdaS414S0000000_1.get$arr$(2));
                play.setOnEnd(new ALambdaS118S0110000_3(z, view2, 3));
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0112002_3(View view, float f, float f2, int i, int i2, boolean z, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = view;
        this.f4 = f;
        this.f5 = f2;
        this.i3 = i;
        this.i2 = i2;
        this.z1 = z;
    }
}
