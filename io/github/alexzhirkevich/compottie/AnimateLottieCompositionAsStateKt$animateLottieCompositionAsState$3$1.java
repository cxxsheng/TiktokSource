package io.github.alexzhirkevich.compottie;

import X.AbstractC385380Ex3;
import X.AnonymousClass0974;
import X.InterfaceC385360Ex1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1", f = "animateLottieCompositionAsState.kt", i = {}, l = {66, 71}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC385360Ex1 $animatable;
    public final /* synthetic */ LottieCancellationBehavior $cancellationBehavior;
    public final /* synthetic */ AbstractC385380Ex3 $clipSpec;
    public final /* synthetic */ LottieComposition $composition;
    public final /* synthetic */ boolean $isPlaying;
    public final /* synthetic */ int $iterations;
    public final /* synthetic */ boolean $restartOnPlay;
    public final /* synthetic */ boolean $reverseOnRepeat;
    public final /* synthetic */ float $speed;
    public final /* synthetic */ boolean $useCompositionFrameRate;
    public final /* synthetic */ AnonymousClass0974<Boolean> $wasPlaying$delegate;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1(boolean z, boolean z2, InterfaceC385360Ex1 interfaceC385360Ex1, LottieComposition lottieComposition, int i, boolean z3, float f, AbstractC385380Ex3 abstractC385380Ex3, LottieCancellationBehavior lottieCancellationBehavior, boolean z4, AnonymousClass0974<Boolean> anonymousClass0974, Continuation<? super AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1> continuation) {
        super(2, continuation);
        this.$isPlaying = z;
        this.$restartOnPlay = z2;
        this.$animatable = interfaceC385360Ex1;
        this.$composition = lottieComposition;
        this.$iterations = i;
        this.$reverseOnRepeat = z3;
        this.$speed = f;
        this.$clipSpec = abstractC385380Ex3;
        this.$cancellationBehavior = lottieCancellationBehavior;
        this.$useCompositionFrameRate = z4;
        this.$wasPlaying$delegate = anonymousClass0974;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1(this.$isPlaying, this.$restartOnPlay, this.$animatable, this.$composition, this.$iterations, this.$reverseOnRepeat, this.$speed, this.$clipSpec, this.$cancellationBehavior, this.$useCompositionFrameRate, this.$wasPlaying$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r13.label
            r1 = 2
            r11 = 1
            if (r2 == 0) goto L14
            if (r2 == r11) goto L78
            if (r2 != r1) goto Laf
            kotlin.ResultKt.throwOnFailure(r14)
        L11:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L14:
            kotlin.ResultKt.throwOnFailure(r14)
            boolean r2 = r13.$isPlaying
            if (r2 == 0) goto L7b
            X.0974<java.lang.Boolean> r2 = r13.$wasPlaying$delegate
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L7b
            boolean r2 = r13.$restartOnPlay
            if (r2 == 0) goto L7b
            X.0Ex1 r8 = r13.$animatable
            r13.label = r11
            io.github.alexzhirkevich.compottie.LottieComposition r4 = r8.getComposition()
            X.0Ex3 r3 = r8.LJIIIIZZ()
            float r2 = r8.getSpeed()
            r10 = 0
            int r2 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r2 >= 0) goto L66
            if (r4 != 0) goto L71
        L44:
            r10 = 1065353216(0x3f800000, float:1.0)
        L46:
            io.github.alexzhirkevich.compottie.LottieComposition r9 = r8.getComposition()
            float r2 = r8.getProgress()
            int r2 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r2 != 0) goto L64
            r2 = 1
        L53:
            r12 = r2 ^ 1
            java.lang.Object r3 = r8.LJIILIIL(r9, r10, r11, r12, r13)
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 == r2) goto L61
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
        L61:
            if (r3 != r0) goto L7b
            return r0
        L64:
            r2 = 0
            goto L53
        L66:
            if (r4 == 0) goto L46
            if (r2 < 0) goto L71
            if (r3 == 0) goto L46
            float r10 = r3.LIZIZ()
            goto L46
        L71:
            if (r3 == 0) goto L44
            float r10 = r3.LIZ()
            goto L46
        L78:
            kotlin.ResultKt.throwOnFailure(r14)
        L7b:
            X.0974<java.lang.Boolean> r3 = r13.$wasPlaying$delegate
            boolean r2 = r13.$isPlaying
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r3.setValue(r2)
            boolean r2 = r13.$isPlaying
            if (r2 != 0) goto L8d
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L8d:
            X.0Ex1 r2 = r13.$animatable
            io.github.alexzhirkevich.compottie.LottieComposition r3 = r13.$composition
            int r5 = r13.$iterations
            boolean r6 = r13.$reverseOnRepeat
            float r7 = r13.$speed
            X.0Ex3 r8 = r13.$clipSpec
            float r9 = r2.getProgress()
            io.github.alexzhirkevich.compottie.LottieCancellationBehavior r11 = r13.$cancellationBehavior
            boolean r12 = r13.$useCompositionFrameRate
            r13.label = r1
            int r4 = r2.LJIIL()
            r10 = 0
            java.lang.Object r1 = r2.LIZLLL(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r1 != r0) goto L11
            return r0
        Laf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
