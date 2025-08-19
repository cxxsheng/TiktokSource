package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.services.external.draft.FunExtKt;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolsUtilKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2$1$1", f = "TemplateQueryTaskListUtil.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ AICreationTaskInfo $taskInfo;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2$1$1(AICreationTaskInfo aICreationTaskInfo, Continuation<? super TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2$1$1> continuation) {
        super(2, continuation);
        this.$taskInfo = aICreationTaskInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2$1$1(this.$taskInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object result = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(result);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(result);
            AICreationTaskInfo aICreationTaskInfo = this.$taskInfo;
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            FunExtKt.syncGet(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new TemplateQueryTaskListUtilKt$dealTemplateQueryFail$2$1(aICreationTaskInfo, null));
            AICreationQueueServiceImpl.LIZ.updateTaskInfoStatus(CollectionsKt__CollectionsKt.mutableListOf(AICreationTaskInfo.LIZ(aICreationTaskInfo, null, null, -1, null, 0, null, null, false, 16777207)));
            ToolsUtilKt.LJI("[process_query_list] dealTemplateQueryFail onFail:");
            Boolean boolBoxBoolean = Boxing.boxBoolean(true);
            Result.m1866constructorimpl(boolBoxBoolean);
            cancellableContinuationImpl.resumeWith(boolBoxBoolean);
            result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return result;
    }
}
