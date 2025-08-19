package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import X.C0GBZ;
import androidx.core.view.MotionEventCompat;
import java.util.HashMap;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectThreadSafeStore$withStore$2", f = "PreConnectService.kt", i = {0, 1}, l = {454, MotionEventCompat.AXIS_GENERIC_3}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class PreConnectThreadSafeStore$withStore$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<HashMap<String, C0GBZ>, Continuation<? super Unit>, Object> $block;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ PreConnectThreadSafeStore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PreConnectThreadSafeStore$withStore$2(PreConnectThreadSafeStore preConnectThreadSafeStore, Function2<? super HashMap<String, C0GBZ>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super PreConnectThreadSafeStore$withStore$2> continuation) {
        super(2, continuation);
        this.this$0 = preConnectThreadSafeStore;
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreConnectThreadSafeStore$withStore$2(this.this$0, this.$block, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        PreConnectThreadSafeStore preConnectThreadSafeStore;
        Mutex mutex;
        Function2<HashMap<String, C0GBZ>, Continuation<? super Unit>, Object> function2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        mutex = (Mutex) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            mutex.unlock(null);
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            mutex.unlock(null);
                            throw th;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                preConnectThreadSafeStore = (PreConnectThreadSafeStore) this.L$2;
                function2 = (Function2) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                preConnectThreadSafeStore = this.this$0;
                mutex = preConnectThreadSafeStore.a;
                function2 = this.$block;
                this.L$0 = mutex;
                this.L$1 = function2;
                this.L$2 = preConnectThreadSafeStore;
                this.label = 1;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            HashMap<String, C0GBZ> map = preConnectThreadSafeStore.b;
            this.L$0 = mutex;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
            if (function2.invoke(map, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            mutex.unlock(null);
            throw th;
        }
    }
}
