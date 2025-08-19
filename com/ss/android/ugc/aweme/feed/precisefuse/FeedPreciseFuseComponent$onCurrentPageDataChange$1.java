package com.ss.android.ugc.aweme.feed.precisefuse;

import X.C1259590im2;
import java.util.Map;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.precisefuse.FeedPreciseFuseComponent$onCurrentPageDataChange$1", f = "FeedPreciseFuseComponent.kt", i = {0}, l = {266}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class FeedPreciseFuseComponent$onCurrentPageDataChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, String> $tags;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ FeedPreciseFuseComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPreciseFuseComponent$onCurrentPageDataChange$1(FeedPreciseFuseComponent feedPreciseFuseComponent, Map<String, String> map, Continuation<? super FeedPreciseFuseComponent$onCurrentPageDataChange$1> continuation) {
        super(2, continuation);
        this.this$0 = feedPreciseFuseComponent;
        this.$tags = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedPreciseFuseComponent$onCurrentPageDataChange$1(this.this$0, this.$tags, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        Map<String, String> map;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                map = (Map) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            mutex = this.this$0.j;
            map = this.$tags;
            this.L$0 = mutex;
            this.L$1 = map;
            this.label = 1;
            if (mutex.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    C1259590im2.LIZIZ(str, map.get(str));
                }
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
        mutex.unlock(null);
        return Unit.INSTANCE;
    }
}
