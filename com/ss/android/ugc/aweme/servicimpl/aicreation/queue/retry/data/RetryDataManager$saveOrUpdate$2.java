package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.data;

import X.C0GH0;
import X.C416920GGh;
import com.GlobalProxyLancet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.data.RetryDataManager$saveOrUpdate$2", f = "RetryDataManager.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class RetryDataManager$saveOrUpdate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C416920GGh $saveInstance;
    public final /* synthetic */ String $taskId;
    public int label;
    public final /* synthetic */ C0GH0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RetryDataManager$saveOrUpdate$2(C0GH0 c0gh0, String str, C416920GGh c416920GGh, Continuation<? super RetryDataManager$saveOrUpdate$2> continuation) {
        super(2, continuation);
        this.this$0 = c0gh0;
        this.$taskId = str;
        this.$saveInstance = c416920GGh;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RetryDataManager$saveOrUpdate$2(this.this$0, this.$taskId, this.$saveInstance, continuation);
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
            DiskDataSource diskDataSource = this.this$0.LIZIZ;
            String str = this.$taskId;
            C416920GGh c416920GGh = this.$saveInstance;
            this.label = 1;
            diskDataSource.getClass();
            if (BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), new DiskDataSource$put$2(diskDataSource, str, c416920GGh, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
