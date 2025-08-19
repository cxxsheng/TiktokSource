package com.ss.android.ugc.aweme.ml.video.channel.card.guide;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.card.guide.CardClickGuideTask$showPopView$2", f = "CardClickGuideManager.kt", i = {}, l = {107, 113}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CardClickGuideTask$showPopView$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ View $guideRoot;
    public final /* synthetic */ DuxGuestureGuideLottieAnimationView $lottie;
    public final /* synthetic */ ViewGroup $rootView;
    public final /* synthetic */ View $tv;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardClickGuideTask$showPopView$2(View view, DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView, View view2, ViewGroup viewGroup, Aweme aweme, Continuation<? super CardClickGuideTask$showPopView$2> continuation) {
        super(2, continuation);
        this.$guideRoot = view;
        this.$lottie = duxGuestureGuideLottieAnimationView;
        this.$tv = view2;
        this.$rootView = viewGroup;
        this.$aweme = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CardClickGuideTask$showPopView$2(this.$guideRoot, this.$lottie, this.$tv, this.$rootView, this.$aweme, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0058  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r2 = 150(0x96, double:7.4E-322)
            r4 = 100
            r7 = 9
            java.lang.String r8 = "alpha"
            r6 = 1
            r9 = 2
            if (r0 == 0) goto L6e
            if (r0 == r6) goto L7a
            if (r0 != r9) goto L9f
            kotlin.ResultKt.throwOnFailure(r12)
        L19:
            android.animation.AnimatorSet r4 = new android.animation.AnimatorSet
            r4.<init>()
            com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView r1 = r11.$lottie
            android.view.View r5 = r11.$tv
            r4.setDuration(r2)
            android.animation.Animator[] r2 = new android.animation.Animator[r9]
            float[] r0 = new float[r9]
            r0 = {x00a8: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r1, r8, r0)
            X.0Wld r0 = new X.0Wld
            r0.<init>(r7)
            r1.setInterpolator(r0)
            r0 = 0
            r2[r0] = r1
            float[] r0 = new float[r9]
            r0 = {x00b0: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r5, r8, r0)
            X.0Wld r0 = new X.0Wld
            r0.<init>(r7)
            r1.setInterpolator(r0)
            r2[r6] = r1
            r4.playTogether(r2)
            r4.start()
            com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView r3 = r11.$lottie
            if (r3 == 0) goto L64
            X.08ze r2 = new X.08ze
            android.view.ViewGroup r1 = r11.$rootView
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.$aweme
            r2.<init>()
            r3.addAnimatorListener(r2)
        L64:
            com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView r0 = r11.$lottie
            if (r0 == 0) goto L6b
            r0.playAnimation()
        L6b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6e:
            kotlin.ResultKt.throwOnFailure(r12)
            r11.label = r6
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r4, r11)
            if (r0 != r10) goto L7d
            return r10
        L7a:
            kotlin.ResultKt.throwOnFailure(r12)
        L7d:
            android.view.View r1 = r11.$guideRoot
            float[] r0 = new float[r9]
            r0 = {x00b8: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r1, r8, r0)
            r1.setDuration(r2)
            X.0Wld r0 = new X.0Wld
            r0.<init>(r7)
            r1.setInterpolator(r0)
            r1.start()
            r11.label = r9
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r4, r11)
            if (r0 != r10) goto L19
            return r10
        L9f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.card.guide.CardClickGuideTask$showPopView$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
