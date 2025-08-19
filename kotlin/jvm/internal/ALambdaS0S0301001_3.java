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
public class ALambdaS0S0301001_3 extends Lambda implements Function1 {
    public final int $t;
    public float f4;
    public int i3;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0301001_3 aLambdaS0S0301001_3, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.play(new ALambdaS0S0301001_3(aLambdaS0S0301001_3.f4, (View) aLambdaS0S0301001_3.l1, (C06OO) aLambdaS0S0301001_3.l0, (LandscapeSpiltControllerWidget) aLambdaS0S0301001_3.l2, aLambdaS0S0301001_3.i3, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S0301001_3 aLambdaS0S0301001_3, Object obj) {
        ManyAnimator quickAnimate = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(quickAnimate, "$this$quickAnimate");
        quickAnimate.play(new ALambdaS0S0301001_3(aLambdaS0S0301001_3.f4, (View) aLambdaS0S0301001_3.l1, (C06OO) aLambdaS0S0301001_3.l0, (LandscapeVisibilityControllerWidget) aLambdaS0S0301001_3.l2, aLambdaS0S0301001_3.i3, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0301001_3 aLambdaS0S0301001_3, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        float f = aLambdaS0S0301001_3.f4;
        play.floatValues(new float[]{0.0f, f}, null, new ALambdaS12S0200001_3((View) aLambdaS0S0301001_3.l1, (C06OO) aLambdaS0S0301001_3.l0, f, 0));
        play.setOnStart(new ALambdaS278S0300000_3((LandscapeSpiltControllerWidget) aLambdaS0S0301001_3.l2, (View) aLambdaS0S0301001_3.l1, (C06OO) aLambdaS0S0301001_3.l0, 6));
        play.setOnEnd(new ALambdaS56S0301000_3((LandscapeSpiltControllerWidget) aLambdaS0S0301001_3.l2, (View) aLambdaS0S0301001_3.l1, aLambdaS0S0301001_3.i3, (C06OO) aLambdaS0S0301001_3.l0, 0));
        play.setDuration(500L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0301001_3 aLambdaS0S0301001_3, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        float f = aLambdaS0S0301001_3.f4;
        play.floatValues(new float[]{0.0f, f}, null, new ALambdaS12S0200001_3((View) aLambdaS0S0301001_3.l1, (C06OO) aLambdaS0S0301001_3.l0, f, 1));
        play.setOnStart(new ALambdaS278S0300000_3((LandscapeVisibilityControllerWidget) aLambdaS0S0301001_3.l2, (View) aLambdaS0S0301001_3.l1, (C06OO) aLambdaS0S0301001_3.l0, 7));
        play.setOnEnd(new ALambdaS56S0301000_3((LandscapeVisibilityControllerWidget) aLambdaS0S0301001_3.l2, (View) aLambdaS0S0301001_3.l1, aLambdaS0S0301001_3.i3, (C06OO) aLambdaS0S0301001_3.l0, 1));
        play.setDuration(500L);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0301001_3(float f, View view, C06OO c06oo, LandscapeSpiltControllerWidget landscapeSpiltControllerWidget, int i, int i2) {
        super(1);
        this.$t = i2;
        this.f4 = f;
        this.l1 = view;
        this.l0 = c06oo;
        this.l2 = landscapeSpiltControllerWidget;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0301001_3(float f, View view, C06OO c06oo, LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget, int i, int i2) {
        super(1);
        this.$t = i2;
        this.f4 = f;
        this.l1 = view;
        this.l0 = c06oo;
        this.l2 = landscapeVisibilityControllerWidget;
        this.i3 = i;
    }
}
