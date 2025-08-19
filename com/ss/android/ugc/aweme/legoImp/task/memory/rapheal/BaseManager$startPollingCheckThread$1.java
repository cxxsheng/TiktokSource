package com.ss.android.ugc.aweme.legoImp.task.memory.rapheal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager$startPollingCheckThread$1", f = "BaseManager.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BaseManager$startPollingCheckThread$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $dumpInterval;
    public int label;
    public final /* synthetic */ BaseManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseManager$startPollingCheckThread$1(BaseManager baseManager, int i, Continuation<? super BaseManager$startPollingCheckThread$1> continuation) {
        super(2, continuation);
        this.this$0 = baseManager;
        this.$dumpInterval = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseManager$startPollingCheckThread$1(this.this$0, this.$dumpInterval, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        do {
            BaseManager baseManager = this.this$0;
            if (!baseManager.LIZ) {
                baseManager.LIZ = baseManager.LJ(false);
                BaseManager baseManager2 = this.this$0;
                if (baseManager2.LIZ) {
                    baseManager2.LIZJ();
                    this.this$0.LJIIL();
                }
                j = this.$dumpInterval;
                this.label = 1;
            } else {
                return Unit.INSTANCE;
            }
        } while (DelayKt.delay(j, this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
