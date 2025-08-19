package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import X.C0KQO;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$listenUserOnlineSync$callback$1$onUserActiveStatusUpdate$2$1", f = "MemoryManagerImpl.kt", i = {}, l = {282}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MemoryManagerImpl$listenUserOnlineSync$callback$1$onUserActiveStatusUpdate$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Pair<Long, Boolean> $pair;
    public int label;
    public final /* synthetic */ MemoryManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryManagerImpl$listenUserOnlineSync$callback$1$onUserActiveStatusUpdate$2$1(MemoryManagerImpl memoryManagerImpl, Pair<Long, Boolean> pair, Continuation<? super MemoryManagerImpl$listenUserOnlineSync$callback$1$onUserActiveStatusUpdate$2$1> continuation) {
        super(2, continuation);
        this.this$0 = memoryManagerImpl;
        this.$pair = pair;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoryManagerImpl$listenUserOnlineSync$callback$1$onUserActiveStatusUpdate$2$1(this.this$0, this.$pair, continuation);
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
            MemoryManagerImpl memoryManagerImpl = this.this$0;
            C0KQO c0kqo = new C0KQO(this.$pair.getFirst().longValue());
            this.label = 1;
            if (memoryManagerImpl.LIZJ(c0kqo, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
