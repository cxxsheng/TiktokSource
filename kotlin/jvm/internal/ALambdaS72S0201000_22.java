package kotlin.jvm.internal;

import X.C913440Zlj;
import X.C947810afA;
import android.animation.Animator;
import android.view.View;
import com.bytedance.android.live.ai.impl.recognition.vision.reporter.UploadImageFeatureException;
import com.bytedance.android.live.base.model.user.User;
import com.relax.relaxframework.TapEvent;
import com.ss.android.ugc.aweme.dislike.presenter.FeedBottomDislikeUIPresenter;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget;
import com.ss.android.ugc.aweme.hotspot.ui.indicator.HotSpotVideoNumIndicatorView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class ALambdaS72S0201000_22 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS72S0201000_22 aLambdaS72S0201000_22, Object obj) {
        ((HotSpotVideoNumIndicatorView) aLambdaS72S0201000_22.l1).LIZJ(((Ref.IntRef) aLambdaS72S0201000_22.l0).element, aLambdaS72S0201000_22.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS72S0201000_22 aLambdaS72S0201000_22, Object obj) {
        Intrinsics.checkNotNullParameter((TapEvent) obj, "<unused var>");
        Function3 function3 = (Function3) aLambdaS72S0201000_22.l0;
        String strLIZ = ((C947810afA) aLambdaS72S0201000_22.l1).LIZ();
        Intrinsics.checkNotNull(strLIZ, "null cannot be cast to non-null type kotlin.String");
        String strLIZIZ = ((C947810afA) aLambdaS72S0201000_22.l1).LIZIZ();
        Intrinsics.checkNotNull(strLIZIZ, "null cannot be cast to non-null type kotlin.String");
        function3.invoke(strLIZ, strLIZIZ, Integer.valueOf(aLambdaS72S0201000_22.i2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS72S0201000_22 aLambdaS72S0201000_22, Object obj) {
        C913440Zlj c913440Zlj = (C913440Zlj) obj;
        if (c913440Zlj.LIZJ()) {
            ((Function2) aLambdaS72S0201000_22.l1).invoke(Integer.valueOf(aLambdaS72S0201000_22.i2), c913440Zlj.LIZ().LIZ());
        } else {
            ((Function2) aLambdaS72S0201000_22.l0).invoke(Integer.valueOf(aLambdaS72S0201000_22.i2), new UploadImageFeatureException("upload image failed", c913440Zlj.LIZIZ()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS72S0201000_22 aLambdaS72S0201000_22, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((FeedBottomDislikeUIPresenter) aLambdaS72S0201000_22.l1).getQuery().LJJIJLIJ(8);
        ((View) aLambdaS72S0201000_22.l0).setAlpha(1.0f);
        ((View) aLambdaS72S0201000_22.l0).getLayoutParams().height = aLambdaS72S0201000_22.i2;
        ((View) aLambdaS72S0201000_22.l0).requestLayout();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0188  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS72S0201000_22 r20, java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS72S0201000_22.invoke$3(kotlin.jvm.internal.ALambdaS72S0201000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S0201000_22(HotSpotVideoNumIndicatorView hotSpotVideoNumIndicatorView, Ref.IntRef intRef, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = hotSpotVideoNumIndicatorView;
        this.l0 = intRef;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS72S0201000_22(Function2 function2, Function2<? super Integer, ? super String, Unit> function22, int i, Function2<? super Integer, ? super Throwable, Unit> function23) {
        super(1);
        this.$t = function23;
        this.l1 = function2;
        this.i2 = function22;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S0201000_22(FeedBottomDislikeUIPresenter feedBottomDislikeUIPresenter, View view, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = feedBottomDislikeUIPresenter;
        this.l0 = view;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S0201000_22(LivePreviewGestureWidget livePreviewGestureWidget, int i, User user, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = livePreviewGestureWidget;
        this.i2 = i;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS72S0201000_22(Function3 function3, Function3<? super String, ? super String, ? super Integer, Unit> function32, C947810afA c947810afA, int i) {
        super(1);
        this.$t = i;
        this.l0 = function3;
        this.l1 = function32;
        this.i2 = c947810afA;
    }
}
