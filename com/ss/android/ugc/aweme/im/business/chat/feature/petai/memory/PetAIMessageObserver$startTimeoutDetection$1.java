package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import X.C529970Kjg;
import android.os.SystemClock;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.exp.PetAIMemorySetting;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.PetAIMessageObserver$startTimeoutDetection$1", f = "MemoryManagerImpl.kt", i = {}, l = {1433}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PetAIMessageObserver$startTimeoutDetection$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Message $message;
    public int label;
    public final /* synthetic */ C529970Kjg this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PetAIMessageObserver$startTimeoutDetection$1(C529970Kjg c529970Kjg, Message message, Continuation<? super PetAIMessageObserver$startTimeoutDetection$1> continuation) {
        super(2, continuation);
        this.this$0 = c529970Kjg;
        this.$message = message;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PetAIMessageObserver$startTimeoutDetection$1(this.this$0, this.$message, continuation);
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
            long jLJIIL = PetAIMemorySetting.LIZ().LJIIL();
            this.label = 1;
            if (DelayKt.delay(jLJIIL, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Pair pair = (Pair) ((ConcurrentHashMap) this.this$0.f.getValue()).remove(Boxing.boxLong(this.$message.getMsgId()));
        if (pair == null) {
            return Unit.INSTANCE;
        }
        long jLongValue = ((Number) pair.getFirst()).longValue();
        C529970Kjg c529970Kjg = this.this$0;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long msgId = this.$message.getMsgId();
        c529970Kjg.getClass();
        C529970Kjg.LIZ(true, jLongValue, jElapsedRealtime, null, msgId);
        return Unit.INSTANCE;
    }
}
