package com.ss.android.ugc.aweme.playable.feed.view;

import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playable.feed.view.PlayableLoadingMaskView$startLoadingAnimation$1", f = "PlayableLoadingMaskView.kt", i = {}, l = {77, 80, BalanceExecutionNormalHighType0.ID}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class PlayableLoadingMaskView$startLoadingAnimation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PlayableLoadingMaskView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayableLoadingMaskView$startLoadingAnimation$1(PlayableLoadingMaskView playableLoadingMaskView, Continuation<? super PlayableLoadingMaskView$startLoadingAnimation$1> continuation) {
        super(2, continuation);
        this.this$0 = playableLoadingMaskView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayableLoadingMaskView$startLoadingAnimation$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00d8 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r6 = 3
            r7 = 2
            r5 = 1
            if (r0 == 0) goto L1c
            if (r0 == r5) goto L73
            if (r0 == r7) goto L8a
            if (r0 != r6) goto Ld9
            kotlin.ResultKt.throwOnFailure(r10)
        L14:
            com.ss.android.ugc.aweme.playable.feed.view.PlayableLoadingMaskView r0 = r9.this$0
            r0.T1()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1c:
            kotlin.ResultKt.throwOnFailure(r10)
            android.animation.AnimatorSet r1 = new android.animation.AnimatorSet
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.ss.android.ugc.aweme.playable.feed.view.PlayableLoadingMaskView r3 = r9.this$0
            android.view.View r0 = r3.getLoadingTopMaskView()
            android.animation.ObjectAnimator r0 = com.ss.android.ugc.aweme.playable.feed.view.PlayableLoadingMaskView.H1(r0)
            r2.add(r0)
            android.view.View r0 = r3.getLoadingBottomMaskView()
            android.animation.ObjectAnimator r0 = com.ss.android.ugc.aweme.playable.feed.view.PlayableLoadingMaskView.H1(r0)
            r2.add(r0)
            android.widget.TextView r0 = r3.getLoadingContentTitle()
            android.animation.ObjectAnimator r0 = com.ss.android.ugc.aweme.playable.feed.view.PlayableLoadingMaskView.H1(r0)
            r2.add(r0)
            android.widget.TextView r0 = r3.getLoadingContentSubtitle()
            android.animation.ObjectAnimator r0 = com.ss.android.ugc.aweme.playable.feed.view.PlayableLoadingMaskView.H1(r0)
            r2.add(r0)
            java.util.List r0 = r3.L1()
            r2.addAll(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r2)
            r1.playTogether(r0)
            r1.start()
            r9.label = r5
            r0 = 250(0xfa, double:1.235E-321)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r9)
            if (r0 != r4) goto L76
            return r4
        L73:
            kotlin.ResultKt.throwOnFailure(r10)
        L76:
            com.ss.android.ugc.aweme.playable.feed.view.PlayableLoadingMaskView r0 = r9.this$0
            android.animation.ObjectAnimator r0 = r0.E1()
            r0.start()
            r9.label = r7
            r0 = 100
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r9)
            if (r0 != r4) goto L8d
            return r4
        L8a:
            kotlin.ResultKt.throwOnFailure(r10)
        L8d:
            android.animation.AnimatorSet r8 = new android.animation.AnimatorSet
            r8.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.ss.android.ugc.aweme.playable.feed.view.PlayableLoadingMaskView r1 = r9.this$0
            android.animation.ObjectAnimator r0 = r1.P1()
            r2.add(r0)
            android.animation.ObjectAnimator r0 = r1.D1()
            r2.add(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r2)
            r8.playTogether(r0)
            android.animation.AnimatorSet r3 = new android.animation.AnimatorSet
            r3.<init>()
            com.ss.android.ugc.aweme.playable.feed.view.PlayableLoadingMaskView r0 = r9.this$0
            java.util.List r0 = r0.I1()
            r3.playTogether(r0)
            android.animation.AnimatorSet r2 = new android.animation.AnimatorSet
            r2.<init>()
            android.animation.Animator[] r1 = new android.animation.Animator[r7]
            r0 = 0
            r1[r0] = r8
            r1[r5] = r3
            r2.playSequentially(r1)
            r2.start()
            r9.label = r6
            r0 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r9)
            if (r0 != r4) goto L14
            return r4
        Ld9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playable.feed.view.PlayableLoadingMaskView$startLoadingAnimation$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
