package kotlin.jvm.internal;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListExplainBarPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class ALambdaS201S0101000_14 extends Lambda implements Function2 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS201S0101000_14(int i, LivePromotionListExplainBarPresenter livePromotionListExplainBarPresenter, int i2) {
        super(2);
        this.$t = i2;
        this.i1 = i;
        this.l0 = livePromotionListExplainBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS201S0101000_14(LivePromotionListExplainBarPresenter livePromotionListExplainBarPresenter, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = livePromotionListExplainBarPresenter;
        this.i1 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS201S0101000_14 aLambdaS201S0101000_14, Object obj, Object obj2) {
        final View view = (View) obj;
        final Function0 onAnimEnd = (Function0) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onAnimEnd, "onAnimEnd");
        ViewPropertyAnimator duration = view.animate().translationY(-aLambdaS201S0101000_14.i1).setDuration(200L);
        final LivePromotionListExplainBarPresenter livePromotionListExplainBarPresenter = (LivePromotionListExplainBarPresenter) aLambdaS201S0101000_14.l0;
        duration.setListener(new Animator.AnimatorListener() { // from class: X.0OUC
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setTranslationY(0.0f);
                livePromotionListExplainBarPresenter.getQuery().gone();
                onAnimEnd.invoke();
            }
        }).start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS201S0101000_14 aLambdaS201S0101000_14, Object obj, Object obj2) {
        View view = (View) obj;
        final Function0 onAnimEnd = (Function0) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onAnimEnd, "onAnimEnd");
        ((LivePromotionListExplainBarPresenter) aLambdaS201S0101000_14.l0).getQuery().visible();
        view.setTranslationY(-aLambdaS201S0101000_14.i1);
        view.animate().translationY(0.0f).setDuration(200L).setListener(new Animator.AnimatorListener() { // from class: X.04YK
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                onAnimEnd.invoke();
            }
        }).start();
        return Unit.INSTANCE;
    }
}
