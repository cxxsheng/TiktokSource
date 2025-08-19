package com.ss.android.ugc.aweme.flux.utils;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: Add missing generic type declarations: [T] */
@DebugMetadata(c = "com.ss.android.ugc.aweme.flux.utils.BlockMutableSharedFlow$getState$2", f = "BlockMutableSharedFlow.kt", i = {0}, l = {67}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class BlockMutableSharedFlow$getState$2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ BlockMutableSharedFlow<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlockMutableSharedFlow$getState$2(BlockMutableSharedFlow<T> blockMutableSharedFlow, Continuation<? super BlockMutableSharedFlow$getState$2> continuation) {
        super(2, continuation);
        this.this$0 = blockMutableSharedFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BlockMutableSharedFlow$getState$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BlockMutableSharedFlow<T> blockMutableSharedFlow;
        Mutex mutex;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                blockMutableSharedFlow = (BlockMutableSharedFlow) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            blockMutableSharedFlow = this.this$0;
            mutex = blockMutableSharedFlow.LIZIZ;
            this.L$0 = mutex;
            this.L$1 = blockMutableSharedFlow;
            this.label = 1;
            if (mutex.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        try {
            return blockMutableSharedFlow.LIZJ;
        } finally {
            mutex.unlock(null);
        }
    }
}
