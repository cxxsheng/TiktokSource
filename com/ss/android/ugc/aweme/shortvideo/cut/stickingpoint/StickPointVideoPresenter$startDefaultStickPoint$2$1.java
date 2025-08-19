package com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint;

import X.C0S1H;
import X.C0S6S;
import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.vesdk.clipparam.VEAlgorithmPath;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$startDefaultStickPoint$2$1", f = "StickPointVideoPresenter.kt", i = {}, l = {325}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class StickPointVideoPresenter$startDefaultStickPoint$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isFromMusicCut;
    public final /* synthetic */ Continuation<Integer> $it;
    public final /* synthetic */ AVMusic $musicModel;
    public final /* synthetic */ int $musicStart;
    public final /* synthetic */ int $updateType;
    public final /* synthetic */ VEAlgorithmPath $veAlgorithmPath;
    public int label;
    public final /* synthetic */ StickPointVideoPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StickPointVideoPresenter$startDefaultStickPoint$2$1(StickPointVideoPresenter stickPointVideoPresenter, AVMusic aVMusic, VEAlgorithmPath vEAlgorithmPath, int i, boolean z, int i2, Continuation<? super Integer> continuation, Continuation<? super StickPointVideoPresenter$startDefaultStickPoint$2$1> continuation2) {
        super(2, continuation2);
        this.this$0 = stickPointVideoPresenter;
        this.$musicModel = aVMusic;
        this.$veAlgorithmPath = vEAlgorithmPath;
        this.$musicStart = i;
        this.$isFromMusicCut = z;
        this.$updateType = i2;
        this.$it = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickPointVideoPresenter$startDefaultStickPoint$2$1(this.this$0, this.$musicModel, this.$veAlgorithmPath, this.$musicStart, this.$isFromMusicCut, this.$updateType, this.$it, continuation);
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
            C1G59.LJIILIIL(C0S6S.LIZIZ, "call startStickPointStrategy");
            StickPointAlgorithmHandler stickPointAlgorithmHandler = this.this$0.LJI;
            AVMusic aVMusic = this.$musicModel;
            VEAlgorithmPath vEAlgorithmPath = this.$veAlgorithmPath;
            int i2 = this.$musicStart;
            boolean z = this.$isFromMusicCut;
            this.label = 1;
            obj = stickPointAlgorithmHandler.LIZLLL(aVMusic, vEAlgorithmPath, i2, z, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        int iIntValue = ((Number) obj).intValue();
        C0S6S c0s6s = C0S6S.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call startStickPointStrategy return ");
        sb.append(iIntValue);
        C1G59.LJIILIIL(c0s6s, StringBuilderCache.release(sb));
        int i3 = this.$updateType;
        if ((i3 == 2 || i3 == 4) && iIntValue >= 0) {
            C0S1H c0s1h = this.this$0.LIZ;
            Intrinsics.checkNotNull(c0s1h);
            iIntValue = c0s1h.LIZLLL();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("call startStickPointStrategy genRandomSolve return ");
            sb2.append(iIntValue);
            C1G59.LJIILIIL(c0s6s, StringBuilderCache.release(sb2));
        }
        Integer numBoxInt = Boxing.boxInt(iIntValue);
        Continuation<Integer> continuation = this.$it;
        Result.m1866constructorimpl(numBoxInt);
        continuation.resumeWith(numBoxInt);
        return Unit.INSTANCE;
    }
}
