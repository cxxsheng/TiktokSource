package com.bytedance.ies.argus.api;

import com.bytedance.ies.argus.aspect.ArgusWebDefaultDelegateKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.argus.api.ArgusWebDelegate$innerVerifyLoadUrl$finalResult$1$1$deferredTask$1$invokeSuspend$lambda$3$lambda$2$$inlined$setAsyncReportAwaitTask$1", f = "ArgusWebDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ArgusWebDelegate$innerVerifyLoadUrl$finalResult$1$1$deferredTask$1$invokeSuspend$lambda$3$lambda$2$$inlined$setAsyncReportAwaitTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0 $asyncBlock$inlined;
    public int label;
    public final /* synthetic */ ArgusWebDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArgusWebDelegate$innerVerifyLoadUrl$finalResult$1$1$deferredTask$1$invokeSuspend$lambda$3$lambda$2$$inlined$setAsyncReportAwaitTask$1(Continuation continuation, Function0 function0, ArgusWebDelegate argusWebDelegate) {
        super(2, continuation);
        this.$asyncBlock$inlined = function0;
        this.this$0 = argusWebDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArgusWebDelegate$innerVerifyLoadUrl$finalResult$1$1$deferredTask$1$invokeSuspend$lambda$3$lambda$2$$inlined$setAsyncReportAwaitTask$1(continuation, this.$asyncBlock$inlined, this.this$0);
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
            String str = (String) this.$asyncBlock$inlined.invoke();
            if (str != null) {
                ArgusWebDefaultDelegateKt.LIZ(this.this$0, str);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
