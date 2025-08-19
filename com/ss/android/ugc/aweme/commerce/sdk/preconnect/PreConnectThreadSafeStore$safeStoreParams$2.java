package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import X.C0GBZ;
import java.util.HashMap;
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
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectThreadSafeStore$safeStoreParams$2", f = "PreConnectService.kt", i = {0}, l = {454}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class PreConnectThreadSafeStore$safeStoreParams$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {
    public final /* synthetic */ Function1<HashMap<String, C0GBZ>, Object> $block;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ PreConnectThreadSafeStore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PreConnectThreadSafeStore$safeStoreParams$2(PreConnectThreadSafeStore preConnectThreadSafeStore, Function1<? super HashMap<String, C0GBZ>, Object> function1, Continuation<? super PreConnectThreadSafeStore$safeStoreParams$2> continuation) {
        super(2, continuation);
        this.this$0 = preConnectThreadSafeStore;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreConnectThreadSafeStore$safeStoreParams$2(this.this$0, this.$block, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<Object> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PreConnectThreadSafeStore preConnectThreadSafeStore;
        Mutex mutex;
        Function1<HashMap<String, C0GBZ>, Object> function1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                preConnectThreadSafeStore = (PreConnectThreadSafeStore) this.L$2;
                function1 = (Function1) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            preConnectThreadSafeStore = this.this$0;
            mutex = preConnectThreadSafeStore.a;
            function1 = this.$block;
            this.L$0 = mutex;
            this.L$1 = function1;
            this.L$2 = preConnectThreadSafeStore;
            this.label = 1;
            if (mutex.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        try {
            return function1.invoke(preConnectThreadSafeStore.b);
        } finally {
            mutex.unlock(null);
        }
    }
}
