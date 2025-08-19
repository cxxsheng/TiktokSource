package com.ss.android.ugc.aweme.feed.visual_speech.repo;

import X.C19VI;
import X.C532140KnB;
import Y.AConsumerS273S0200000_12;
import io.reactivex.functions.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository$paragraphs$1", f = "VisualSpeechRepository.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class VisualSpeechRepository$paragraphs$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Consumer<C532140KnB> $consumer;
    public final /* synthetic */ C19VI $params;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualSpeechRepository$paragraphs$1(C19VI c19vi, Consumer<C532140KnB> consumer, Continuation<? super VisualSpeechRepository$paragraphs$1> continuation) {
        super(2, continuation);
        this.$params = c19vi;
        this.$consumer = consumer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VisualSpeechRepository$paragraphs$1(this.$params, this.$consumer, continuation);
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
            VisualSpeechRepository visualSpeechRepository = VisualSpeechRepository.LIZ;
            C19VI c19vi = this.$params;
            AConsumerS273S0200000_12 aConsumerS273S0200000_12 = new AConsumerS273S0200000_12(this.$consumer, c19vi, 1);
            this.label = 1;
            if (visualSpeechRepository.LIZJ(c19vi, aConsumerS273S0200000_12, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
