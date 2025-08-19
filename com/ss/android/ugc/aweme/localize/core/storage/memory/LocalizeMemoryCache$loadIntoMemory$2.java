package com.ss.android.ugc.aweme.localize.core.storage.memory;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.storage.memory.LocalizeMemoryCache$loadIntoMemory$2", f = "LocalizeMemoryCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeMemoryCache$loadIntoMemory$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $scene;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LocalizeMemoryCache<V> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeMemoryCache$loadIntoMemory$2(LocalizeMemoryCache<V> localizeMemoryCache, String str, Continuation<? super LocalizeMemoryCache$loadIntoMemory$2> continuation) {
        super(2, continuation);
        this.this$0 = localizeMemoryCache;
        this.$scene = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LocalizeMemoryCache$loadIntoMemory$2 localizeMemoryCache$loadIntoMemory$2 = new LocalizeMemoryCache$loadIntoMemory$2(this.this$0, this.$scene, continuation);
        localizeMemoryCache$loadIntoMemory$2.L$0 = obj;
        return localizeMemoryCache$loadIntoMemory$2;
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
            Object obj2 = this.L$0;
            LocalizeMemoryCache<V> localizeMemoryCache = this.this$0;
            String str = this.$scene;
            synchronized (obj2) {
                if (localizeMemoryCache.LIZIZ().getState() != MemoryCacheState.Ready) {
                    localizeMemoryCache.LIZLLL(str);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
