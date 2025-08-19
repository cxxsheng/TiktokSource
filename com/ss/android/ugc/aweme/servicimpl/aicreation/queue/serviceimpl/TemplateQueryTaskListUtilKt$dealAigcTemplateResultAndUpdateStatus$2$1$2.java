package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl;

import X.C0GNG;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcTaskCodeInfo;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.template.AsyncTemplateUtilKt;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolsUtilKt;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2$1$2", f = "TemplateQueryTaskListUtil.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ C0GNG $procedure;
    public final /* synthetic */ AICreationTaskInfo $taskInfo;
    public final /* synthetic */ AigcProcessTaskInfoResponse $taskInfoResponse;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2$1$2(AICreationTaskInfo aICreationTaskInfo, AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse, C0GNG c0gng, Continuation<? super TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2$1$2> continuation) {
        super(2, continuation);
        this.$taskInfo = aICreationTaskInfo;
        this.$taskInfoResponse = aigcProcessTaskInfoResponse;
        this.$procedure = c0gng;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateQueryTaskListUtilKt$dealAigcTemplateResultAndUpdateStatus$2$1$2(this.$taskInfo, this.$taskInfoResponse, this.$procedure, continuation);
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
            AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = this.$taskInfoResponse;
            C0GNG c0gng = this.$procedure;
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[process_query_list] downloadAigcResultAndUpdateStatus start. taskInfo=");
            sb.append(aICreationTaskInfo);
            ToolsUtilKt.LJI(StringBuilderCache.release(sb));
            AsyncTemplateUtilKt.LIZ(aICreationTaskInfo, new AigcProcessResponse(0, (String) null, aigcProcessTaskInfoResponse.getTaskIdImpl(), (String) null, aigcProcessTaskInfoResponse.getResourceMapImpl(), (Map<String, Double>) null, (AigcRetryDetail) null, (AigcTaskCodeInfo) null), null, c0gng, new ALambdaS893S0100000_9((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<? super NearbySettingResponse>) 459), new ALambdaS893S0100000_9((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<? super NearbySettingResponse>) 460), "query");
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
