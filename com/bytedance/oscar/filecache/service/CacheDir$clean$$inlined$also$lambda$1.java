package com.bytedance.oscar.filecache.service;

import X.AbstractC372720Ecd;
import com.bytedance.oscar.filecache.strategy.TriggerType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class CacheDir$clean$$inlined$also$lambda$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AbstractC372720Ecd $it;
    public final /* synthetic */ TriggerType $triggerType$inlined;
    public Object L$0;
    public int label;
    public CoroutineScope p$;
    public final /* synthetic */ CacheDir this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheDir$clean$$inlined$also$lambda$1(AbstractC372720Ecd abstractC372720Ecd, Continuation continuation, CacheDir cacheDir, TriggerType triggerType) {
        super(2, continuation);
        this.$it = abstractC372720Ecd;
        this.this$0 = cacheDir;
        this.$triggerType$inlined = triggerType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CacheDir$clean$$inlined$also$lambda$1 cacheDir$clean$$inlined$also$lambda$1 = new CacheDir$clean$$inlined$also$lambda$1(this.$it, continuation, this.this$0, this.$triggerType$inlined);
        cacheDir$clean$$inlined$also$lambda$1.p$ = (CoroutineScope) obj;
        return cacheDir$clean$$inlined$also$lambda$1;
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
            CoroutineScope coroutineScope = this.p$;
            AbstractC372720Ecd abstractC372720Ecd = this.$it;
            String str = this.this$0.LIZ;
            this.L$0 = coroutineScope;
            this.label = 1;
            if (abstractC372720Ecd.LIZ(str) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
