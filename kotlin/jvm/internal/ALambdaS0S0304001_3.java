package kotlin.jvm.internal;

import X.C06OO;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeSpiltControllerWidget;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget;
import com.bytedance.android.livesdk.utils.AnAnimator;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class ALambdaS0S0304001_3 extends Lambda implements Function1 {
    public final int $t;
    public float f7;
    public int i3;
    public int i4;
    public int i5;
    public int i6;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0304001_3 aLambdaS0S0304001_3, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.play(new ALambdaS0S0304001_3((View) aLambdaS0S0304001_3.l1, aLambdaS0S0304001_3.f7, (C06OO) aLambdaS0S0304001_3.l0, aLambdaS0S0304001_3.i3, aLambdaS0S0304001_3.i4, aLambdaS0S0304001_3.i5, (LandscapeSpiltControllerWidget) aLambdaS0S0304001_3.l2, aLambdaS0S0304001_3.i6, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S0304001_3 aLambdaS0S0304001_3, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.play(new ALambdaS0S0304001_3((View) aLambdaS0S0304001_3.l1, aLambdaS0S0304001_3.f7, (C06OO) aLambdaS0S0304001_3.l0, aLambdaS0S0304001_3.i3, aLambdaS0S0304001_3.i4, aLambdaS0S0304001_3.i5, (LandscapeVisibilityControllerWidget) aLambdaS0S0304001_3.l2, aLambdaS0S0304001_3.i6, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0304001_3 aLambdaS0S0304001_3, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.floatValues(new float[]{0.0f, 1.0f}, null, new ALambdaS0S0203001_3((View) aLambdaS0S0304001_3.l1, aLambdaS0S0304001_3.f7, (C06OO) aLambdaS0S0304001_3.l0, aLambdaS0S0304001_3.i3, aLambdaS0S0304001_3.i4, aLambdaS0S0304001_3.i5, 0));
        play.setOnStart(new ALambdaS1S0301001_3((LandscapeSpiltControllerWidget) aLambdaS0S0304001_3.l2, (View) aLambdaS0S0304001_3.l1, aLambdaS0S0304001_3.f7, aLambdaS0S0304001_3.i6, (C06OO) aLambdaS0S0304001_3.l0, 0));
        play.setOnEnd(new ALambdaS14S0202000_3((LandscapeSpiltControllerWidget) aLambdaS0S0304001_3.l2, (C06OO) aLambdaS0S0304001_3.l0, aLambdaS0S0304001_3.i4, aLambdaS0S0304001_3.i5, 0));
        play.setDuration(500L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0304001_3 aLambdaS0S0304001_3, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.floatValues(new float[]{0.0f, 1.0f}, null, new ALambdaS0S0203001_3((View) aLambdaS0S0304001_3.l1, aLambdaS0S0304001_3.f7, (C06OO) aLambdaS0S0304001_3.l0, aLambdaS0S0304001_3.i3, aLambdaS0S0304001_3.i4, aLambdaS0S0304001_3.i5, 1));
        play.setOnStart(new ALambdaS1S0301001_3((LandscapeVisibilityControllerWidget) aLambdaS0S0304001_3.l2, (View) aLambdaS0S0304001_3.l1, aLambdaS0S0304001_3.f7, aLambdaS0S0304001_3.i6, (C06OO) aLambdaS0S0304001_3.l0, 1));
        play.setOnEnd(new ALambdaS14S0202000_3((LandscapeVisibilityControllerWidget) aLambdaS0S0304001_3.l2, (C06OO) aLambdaS0S0304001_3.l0, aLambdaS0S0304001_3.i4, aLambdaS0S0304001_3.i5, 1));
        play.setDuration(500L);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0304001_3(View view, float f, C06OO c06oo, int i, int i2, int i3, LandscapeSpiltControllerWidget landscapeSpiltControllerWidget, int i4, int i5) {
        super(1);
        this.$t = i5;
        this.l1 = view;
        this.f7 = f;
        this.l0 = c06oo;
        this.i3 = i;
        this.i4 = i2;
        this.i5 = i3;
        this.l2 = landscapeSpiltControllerWidget;
        this.i6 = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0304001_3(View view, float f, C06OO c06oo, int i, int i2, int i3, LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget, int i4, int i5) {
        super(1);
        this.$t = i5;
        this.l1 = view;
        this.f7 = f;
        this.l0 = c06oo;
        this.i3 = i;
        this.i4 = i2;
        this.i5 = i3;
        this.l2 = landscapeVisibilityControllerWidget;
        this.i6 = i4;
    }
}
