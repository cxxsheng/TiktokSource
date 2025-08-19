package io.github.alexzhirkevich.compottie;

import X.AbstractC385380Ex3;
import X.C385350Ex0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.NonCancellable;

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.LottieAnimatableImpl$animate$2", f = "LottieAnimatable.kt", i = {}, l = {271}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LottieAnimatableImpl$animate$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ LottieCancellationBehavior $cancellationBehavior;
    public final /* synthetic */ AbstractC385380Ex3 $clipSpec;
    public final /* synthetic */ LottieComposition $composition;
    public final /* synthetic */ boolean $continueFromPreviousAnimate;
    public final /* synthetic */ float $initialProgress;
    public final /* synthetic */ int $iteration;
    public final /* synthetic */ int $iterations;
    public final /* synthetic */ boolean $reverseOnRepeat;
    public final /* synthetic */ float $speed;
    public final /* synthetic */ boolean $useCompositionFrameRate;
    public int label;
    public final /* synthetic */ LottieAnimatableImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieAnimatableImpl$animate$2(LottieAnimatableImpl lottieAnimatableImpl, int i, int i2, boolean z, float f, AbstractC385380Ex3 abstractC385380Ex3, LottieComposition lottieComposition, float f2, boolean z2, boolean z3, LottieCancellationBehavior lottieCancellationBehavior, Continuation<? super LottieAnimatableImpl$animate$2> continuation) {
        super(1, continuation);
        this.this$0 = lottieAnimatableImpl;
        this.$iteration = i;
        this.$iterations = i2;
        this.$reverseOnRepeat = z;
        this.$speed = f;
        this.$clipSpec = abstractC385380Ex3;
        this.$composition = lottieComposition;
        this.$initialProgress = f2;
        this.$useCompositionFrameRate = z2;
        this.$continueFromPreviousAnimate = z3;
        this.$cancellationBehavior = lottieCancellationBehavior;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new LottieAnimatableImpl$animate$2(this.this$0, this.$iteration, this.$iterations, this.$reverseOnRepeat, this.$speed, this.$clipSpec, this.$composition, this.$initialProgress, this.$useCompositionFrameRate, this.$continueFromPreviousAnimate, this.$cancellationBehavior, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "io.github.alexzhirkevich.compottie.LottieAnimatableImpl$animate$2$1", f = "LottieAnimatable.kt", i = {}, l = {279}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: io.github.alexzhirkevich.compottie.LottieAnimatableImpl$animate$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ LottieCancellationBehavior $cancellationBehavior;
        public final /* synthetic */ int $iteration;
        public final /* synthetic */ int $iterations;
        public final /* synthetic */ Job $parentJob;
        public int label;
        public final /* synthetic */ LottieAnimatableImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LottieCancellationBehavior lottieCancellationBehavior, Job job, int i, int i2, LottieAnimatableImpl lottieAnimatableImpl, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$cancellationBehavior = lottieCancellationBehavior;
            this.$parentJob = job;
            this.$iterations = i;
            this.$iteration = i2;
            this.this$0 = lottieAnimatableImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$cancellationBehavior, this.$parentJob, this.$iterations, this.$iteration, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0059 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r6.label
                r4 = 1
                if (r0 == 0) goto L19
                if (r0 != r4) goto L5c
                kotlin.ResultKt.throwOnFailure(r7)
            Le:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r0 = r7.booleanValue()
                if (r0 != 0) goto L1c
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L19:
                kotlin.ResultKt.throwOnFailure(r7)
            L1c:
                io.github.alexzhirkevich.compottie.LottieCancellationBehavior r0 = r6.$cancellationBehavior
                int[] r1 = X.C385340Ewz.LIZ
                int r0 = r0.ordinal()
                r0 = r1[r0]
                if (r0 != r4) goto L59
                kotlinx.coroutines.Job r0 = r6.$parentJob
                boolean r0 = r0.isActive()
                if (r0 == 0) goto L56
                int r3 = r6.$iterations
            L32:
                io.github.alexzhirkevich.compottie.LottieAnimatableImpl r2 = r6.this$0
                r6.label = r4
                r2.getClass()
                r0 = 2147483647(0x7fffffff, float:NaN)
                if (r3 != r0) goto L4b
                Y.AObjectS77S0101000_8 r1 = new Y.AObjectS77S0101000_8
                r0 = 0
                r1.<init>(r2, r3, r0)
                java.lang.Object r7 = X.C372990Ed4.LIZ(r6, r1)
            L48:
                if (r7 != r5) goto Le
                return r5
            L4b:
                Y.AObjectS77S0101000_8 r1 = new Y.AObjectS77S0101000_8
                r0 = 1
                r1.<init>(r2, r3, r0)
                java.lang.Object r7 = X.C0FO3.LIZ(r6, r1)
                goto L48
            L56:
                int r3 = r6.$iteration
                goto L32
            L59:
                int r3 = r6.$iterations
                goto L32
            L5c:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.LottieAnimatableImpl$animate$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineContext coroutineContext;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                this.this$0.LJIILJJIL(this.$iteration);
                this.this$0.c.setValue(Integer.valueOf(this.$iterations));
                this.this$0.d.setValue(Boolean.valueOf(this.$reverseOnRepeat));
                this.this$0.f.setValue(Float.valueOf(this.$speed));
                LottieAnimatableImpl lottieAnimatableImpl = this.this$0;
                lottieAnimatableImpl.e.setValue(this.$clipSpec);
                LottieAnimatableImpl lottieAnimatableImpl2 = this.this$0;
                lottieAnimatableImpl2.i.setValue(this.$composition);
                this.this$0.LJIILLIIL(this.$initialProgress);
                this.this$0.g.setValue(Boolean.valueOf(this.$useCompositionFrameRate));
                if (!this.$continueFromPreviousAnimate) {
                    this.this$0.l.setValue(Long.MIN_VALUE);
                }
                if (this.$composition == null) {
                    this.this$0.LJIILL(false);
                    return Unit.INSTANCE;
                }
                if (Float.isInfinite(this.$speed)) {
                    LottieAnimatableImpl lottieAnimatableImpl3 = this.this$0;
                    lottieAnimatableImpl3.LJIILLIIL(((Number) lottieAnimatableImpl3.f14261m.getValue()).floatValue());
                    this.this$0.LJIILL(false);
                    this.this$0.LJIILJJIL(this.$iterations);
                    return Unit.INSTANCE;
                }
                this.this$0.LJIILL(true);
                int i2 = C385350Ex0.LIZ[this.$cancellationBehavior.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        coroutineContext = EmptyCoroutineContext.INSTANCE;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    coroutineContext = NonCancellable.INSTANCE;
                }
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$cancellationBehavior, JobKt.getJob(getContext()), this.$iterations, this.$iteration, this.this$0, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineContext, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            JobKt.ensureActive(getContext());
            this.this$0.LJIILL(false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.this$0.LJIILL(false);
            throw th;
        }
    }
}
