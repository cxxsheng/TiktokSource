package com.ss.android.ugc.aweme.album.api.impl;

import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl$startGoNext$5", f = "InfiniChosenResultImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniChosenResultImpl$startGoNext$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<String, Unit> $error;
    public int label;
    public final /* synthetic */ InfiniChosenResultImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniChosenResultImpl$startGoNext$5(InfiniChosenResultImpl infiniChosenResultImpl, Function1<? super String, Unit> function1, Continuation<? super InfiniChosenResultImpl$startGoNext$5> continuation) {
        super(2, continuation);
        this.this$0 = infiniChosenResultImpl;
        this.$error = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniChosenResultImpl$startGoNext$5(this.this$0, this.$error, continuation);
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
            CreativeStyleToastFactory.LIZJ(this.this$0.LJIIL(), "网络错误，请稍后重试");
            Function1<String, Unit> function1 = this.$error;
            if (function1 != null) {
                function1.invoke("");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
