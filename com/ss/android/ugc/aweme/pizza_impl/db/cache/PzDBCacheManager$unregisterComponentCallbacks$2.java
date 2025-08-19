package com.ss.android.ugc.aweme.pizza_impl.db.cache;

import X.ComponentCallbacks2C1790280wZz;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheManager$unregisterComponentCallbacks$2", f = "PzDBCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class PzDBCacheManager$unregisterComponentCallbacks$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public PzDBCacheManager$unregisterComponentCallbacks$2(Continuation<? super PzDBCacheManager$unregisterComponentCallbacks$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PzDBCacheManager$unregisterComponentCallbacks$2(continuation);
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
            if (PzDBCacheManager.LIZJ.compareAndSet(true, false)) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                PzDBCacheManager pzDBCacheManager = PzDBCacheManager.LIZ;
                applicationContext.unregisterComponentCallbacks((ComponentCallbacks2C1790280wZz) PzDBCacheManager.LJIIL.getValue());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
