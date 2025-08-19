package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS79S0110000_8;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource$invalid$1", f = "DanmakuSource.kt", i = {0}, l = {372}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class DanmakuSource$invalid$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isHard;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ DanmakuSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuSource$invalid$1(DanmakuSource danmakuSource, boolean z, Continuation<? super DanmakuSource$invalid$1> continuation) {
        super(2, continuation);
        this.this$0 = danmakuSource;
        this.$isHard = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuSource$invalid$1(this.this$0, this.$isHard, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DanmakuSource danmakuSource;
        Mutex mutex;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                danmakuSource = (DanmakuSource) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            danmakuSource = this.this$0;
            mutex = danmakuSource.p;
            this.L$0 = mutex;
            this.L$1 = danmakuSource;
            this.label = 1;
            if (mutex.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        try {
            ((ArrayList) danmakuSource.f9834m).clear();
            danmakuSource.l = false;
            mutex.unlock(null);
            DanmakuSource danmakuSource2 = this.this$0;
            danmakuSource2.notifyDataChanged(new ALambdaS79S0110000_8(danmakuSource2, this.$isHard, 2));
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }
}
