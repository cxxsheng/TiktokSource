package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C084C;
import X.C1G59;
import X.C416320GDz;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AIReportRecordViewedRequest;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$reportAIRecordViewed$1", f = "AICreationQueueServiceImpl.kt", i = {}, l = {5740}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationQueueServiceImpl$reportAIRecordViewed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $taskId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueServiceImpl$reportAIRecordViewed$1(String str, Continuation<? super AICreationQueueServiceImpl$reportAIRecordViewed$1> continuation) {
        super(2, continuation);
        this.$taskId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueServiceImpl$reportAIRecordViewed$1(this.$taskId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZIZ;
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
            String str = this.$taskId;
            this.label = 1;
            obj = AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi.LIZ.LJIIIZ(new AIReportRecordViewedRequest(str), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C084C c084c = (C084C) obj;
        if (c084c == null || c084c.LIZ() != 0) {
            C416320GDz c416320GDz = C416320GDz.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[aigc_ugc_fusion] tag:AICreationQueueServiceImpl msg:report failed, taskId:");
            sb.append(this.$taskId);
            sb.append(' ');
            if (c084c != null) {
                strLIZIZ = c084c.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            sb.append(strLIZIZ);
            C1G59.LJI(c416320GDz, StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }
}
