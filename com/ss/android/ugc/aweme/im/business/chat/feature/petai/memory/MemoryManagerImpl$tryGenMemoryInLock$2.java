package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import X.AbstractC525390KcI;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$tryGenMemoryInLock$2", f = "MemoryManagerImpl.kt", i = {}, l = {815}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MemoryManagerImpl$tryGenMemoryInLock$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ AbstractC525390KcI $scene;
    public int label;
    public final /* synthetic */ MemoryManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryManagerImpl$tryGenMemoryInLock$2(MemoryManagerImpl memoryManagerImpl, AbstractC525390KcI abstractC525390KcI, Continuation<? super MemoryManagerImpl$tryGenMemoryInLock$2> continuation) {
        super(1, continuation);
        this.this$0 = memoryManagerImpl;
        this.$scene = abstractC525390KcI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MemoryManagerImpl$tryGenMemoryInLock$2(this.this$0, this.$scene, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            MemoryManagerImpl memoryManagerImpl = this.this$0;
            AbstractC525390KcI abstractC525390KcI = this.$scene;
            this.label = 1;
            if (memoryManagerImpl.LJJIJIIJI(abstractC525390KcI, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
