package com.ss.android.ugc.aweme.mix.recommend.component;

import Y.AUListenerS189S0100000_1;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.mix.recommend.component.GuideStatus;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import t.TimonTransmit;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mix.recommend.component.CompilationRecommendPageComponent$startTimer$1", f = "CompilationRecommendPageComponent.kt", i = {}, l = {210}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CompilationRecommendPageComponent$startTimer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ CompilationRecommendPageComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompilationRecommendPageComponent$startTimer$1(CompilationRecommendPageComponent compilationRecommendPageComponent, Continuation<? super CompilationRecommendPageComponent$startTimer$1> continuation) {
        super(2, continuation);
        this.this$0 = compilationRecommendPageComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CompilationRecommendPageComponent$startTimer$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(30000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        final CompilationRecommendPageComponent compilationRecommendPageComponent = this.this$0;
        compilationRecommendPageComponent.getClass();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(compilationRecommendPageComponent, 199));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(compilationRecommendPageComponent, 131));
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0Lk5
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                VerticalViewPager verticalViewPager = compilationRecommendPageComponent.l;
                if (verticalViewPager != null) {
                    verticalViewPager.setClipToPadding(true);
                    verticalViewPager.setPageMargin(0);
                    verticalViewPager.setPadding(0, 0, 0, 0);
                }
                compilationRecommendPageComponent.LJLIL();
                compilationRecommendPageComponent.n = GuideStatus.HIDE;
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(valueAnimatorOfInt).after(1000L).after(valueAnimatorOfFloat);
        animatorSet.start();
        return Unit.INSTANCE;
    }
}
