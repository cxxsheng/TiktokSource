package com.ss.android.ugc.aweme.feed.visual_speech.repo;

import X.C532140KnB;
import com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository;
import io.reactivex.functions.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository$UncaughtCoroutineExceptionHandler$handleException$1", f = "VisualSpeechRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class VisualSpeechRepository$UncaughtCoroutineExceptionHandler$handleException$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Throwable $exception;
    public int label;
    public final /* synthetic */ VisualSpeechRepository.UncaughtCoroutineExceptionHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualSpeechRepository$UncaughtCoroutineExceptionHandler$handleException$1(VisualSpeechRepository.UncaughtCoroutineExceptionHandler uncaughtCoroutineExceptionHandler, Throwable th, Continuation<? super VisualSpeechRepository$UncaughtCoroutineExceptionHandler$handleException$1> continuation) {
        super(2, continuation);
        this.this$0 = uncaughtCoroutineExceptionHandler;
        this.$exception = th;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VisualSpeechRepository$UncaughtCoroutineExceptionHandler$handleException$1(this.this$0, this.$exception, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Consumer<C532140KnB> consumer = this.this$0.a;
            if (consumer != null) {
                Throwable e = this.$exception;
                Intrinsics.checkNotNullParameter(e, "e");
                C532140KnB c532140KnB = new C532140KnB();
                c532140KnB.LIZLLL();
                c532140KnB.LJ(e.getMessage());
                c532140KnB.LIZLLL = e;
                consumer.accept(c532140KnB);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
