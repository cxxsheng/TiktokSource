package com.ss.android.ugc.aweme.tools.infini.debugtool;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent$saveInvisibleDraftAsync$1$1$invokeSuspend$$inlined$onError$1", f = "InfiniSaveDraftComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class InfiniSaveDraftComponent$saveInvisibleDraftAsync$1$1$invokeSuspend$$inlined$onError$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Throwable $it;
    public final /* synthetic */ Function2 $onFail$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSaveDraftComponent$saveInvisibleDraftAsync$1$1$invokeSuspend$$inlined$onError$1(Throwable th, Continuation continuation, Function2 function2) {
        super(2, continuation);
        this.$it = th;
        this.$onFail$inlined = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniSaveDraftComponent$saveInvisibleDraftAsync$1$1$invokeSuspend$$inlined$onError$1(this.$it, continuation, this.$onFail$inlined);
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
            this.$onFail$inlined.invoke(null, this.$it.getMessage());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
