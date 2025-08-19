package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance;

import X.C0G9N;
import com.ss.android.ugc.aweme.c2page.common.c2_image.store.C2CustomDiskCacheEvent;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.CommonDiskCacheComponent$storeCacheValue$3", f = "CommonDiskCacheComponent.kt", i = {}, l = {163}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class CommonDiskCacheComponent$storeCacheValue$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Aweme> $awemeList;
    public int label;
    public final /* synthetic */ CommonDiskCacheComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CommonDiskCacheComponent$storeCacheValue$3(CommonDiskCacheComponent commonDiskCacheComponent, List<? extends Aweme> list, Continuation<? super CommonDiskCacheComponent$storeCacheValue$3> continuation) {
        super(2, continuation);
        this.this$0 = commonDiskCacheComponent;
        this.$awemeList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonDiskCacheComponent$storeCacheValue$3(this.this$0, this.$awemeList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Deferred<C2CustomDiskCacheEvent> deferredLIZIZ;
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
            C0G9N c0g9n = (C0G9N) this.this$0.e.getValue();
            if (c0g9n != null && (deferredLIZIZ = c0g9n.LIZIZ(this.this$0.LJIILIIL().getScene().getValue(), this.$awemeList)) != null) {
                this.label = 1;
                obj = deferredLIZIZ.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        C2CustomDiskCacheEvent c2CustomDiskCacheEvent = (C2CustomDiskCacheEvent) obj;
        if (c2CustomDiskCacheEvent != null) {
            this.this$0.LJIILIIL().M70(c2CustomDiskCacheEvent, IDispatcher.EventType.NONE);
        }
        return Unit.INSTANCE;
    }
}
