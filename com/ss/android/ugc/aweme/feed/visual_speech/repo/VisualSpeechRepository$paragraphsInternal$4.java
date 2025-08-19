package com.ss.android.ugc.aweme.feed.visual_speech.repo;

import X.C532140KnB;
import io.reactivex.functions.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository$paragraphsInternal$4", f = "VisualSpeechRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class VisualSpeechRepository$paragraphsInternal$4 extends SuspendLambda implements Function2<C532140KnB, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ Consumer<C532140KnB> $consumer;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualSpeechRepository$paragraphsInternal$4(Consumer<C532140KnB> consumer, Continuation<? super VisualSpeechRepository$paragraphsInternal$4> continuation) {
        super(2, continuation);
        this.$consumer = consumer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VisualSpeechRepository$paragraphsInternal$4 visualSpeechRepository$paragraphsInternal$4 = new VisualSpeechRepository$paragraphsInternal$4(this.$consumer, continuation);
        visualSpeechRepository$paragraphsInternal$4.L$0 = obj;
        return visualSpeechRepository$paragraphsInternal$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C532140KnB c532140KnB, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(c532140KnB, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$consumer.accept(this.L$0);
            return Boxing.boxBoolean(true);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
