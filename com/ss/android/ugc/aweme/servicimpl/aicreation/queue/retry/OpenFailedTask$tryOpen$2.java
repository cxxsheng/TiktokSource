package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.OpenFailedTask$tryOpen$2", f = "OpenFailedTask.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class OpenFailedTask$tryOpen$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ OpenFailedTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenFailedTask$tryOpen$2(OpenFailedTask openFailedTask, Continuation<? super OpenFailedTask$tryOpen$2> continuation) {
        super(2, continuation);
        this.this$0 = openFailedTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OpenFailedTask$tryOpen$2(this.this$0, continuation);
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
            OpenFailedTask openFailedTask = this.this$0;
            String taskId = openFailedTask.LIZIZ.getTaskId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("status_");
            sb.append(this.this$0.LIZIZ.getTaskStatus());
            String strRelease = StringBuilderCache.release(sb);
            this.label = 1;
            if (openFailedTask.LIZLLL(taskId, strRelease, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
