package com.ss.android.ugc.aweme.music;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt__SequencesKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.music.MergedOriginMusicListNewStyleFragment$lunaCountCalculator$1", f = "MergedOriginMusicListNewStyleFragment.kt", i = {0}, l = {321, 322}, m = "invokeSuspend", n = {"$this$sequence"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class MergedOriginMusicListNewStyleFragment$lunaCountCalculator$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Integer>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public MergedOriginMusicListNewStyleFragment$lunaCountCalculator$1(Continuation<? super MergedOriginMusicListNewStyleFragment$lunaCountCalculator$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MergedOriginMusicListNewStyleFragment$lunaCountCalculator$1 mergedOriginMusicListNewStyleFragment$lunaCountCalculator$1 = new MergedOriginMusicListNewStyleFragment$lunaCountCalculator$1(continuation);
        mergedOriginMusicListNewStyleFragment$lunaCountCalculator$1.L$0 = obj;
        return mergedOriginMusicListNewStyleFragment$lunaCountCalculator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope<? super Integer> sequenceScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SequenceScope sequenceScope;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sequenceScope = (SequenceScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            sequenceScope = (SequenceScope) this.L$0;
            Integer numBoxInt = Boxing.boxInt(4);
            this.L$0 = sequenceScope;
            this.label = 1;
            if (sequenceScope.yield(numBoxInt, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Sequence sequenceGenerateSequence = SequencesKt__SequencesKt.generateSequence(Boxing.boxInt(8), AFLambdaS353S0000000_1.get$arr$(348));
        this.L$0 = null;
        this.label = 2;
        if (sequenceScope.yieldAll(sequenceGenerateSequence, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
