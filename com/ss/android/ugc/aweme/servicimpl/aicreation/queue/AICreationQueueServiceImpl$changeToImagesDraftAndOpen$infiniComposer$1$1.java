package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$changeToImagesDraftAndOpen$infiniComposer$1$1", f = "AICreationQueueServiceImpl.kt", i = {}, l = {4805}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationQueueServiceImpl$changeToImagesDraftAndOpen$infiniComposer$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $coverPath;
    public final /* synthetic */ AICreationTaskInfo $taskInfo;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueServiceImpl$changeToImagesDraftAndOpen$infiniComposer$1$1(AICreationTaskInfo aICreationTaskInfo, String str, Continuation<? super AICreationQueueServiceImpl$changeToImagesDraftAndOpen$infiniComposer$1$1> continuation) {
        super(2, continuation);
        this.$taskInfo = aICreationTaskInfo;
        this.$coverPath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueServiceImpl$changeToImagesDraftAndOpen$infiniComposer$1$1(this.$taskInfo, this.$coverPath, continuation);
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
            AICreationQueueServiceImpl aICreationQueueServiceImpl = AICreationQueueServiceImpl.LIZ;
            String taskId = this.$taskInfo.getTaskId();
            String effectId = this.$taskInfo.getEffectId();
            Long lBoxLong = Boxing.boxLong(this.$taskInfo.getCreateTime());
            String str = this.$coverPath;
            if (str == null) {
                str = "";
            }
            List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(str);
            String savePath = this.$taskInfo.getSavePath();
            this.label = 1;
            if (aICreationQueueServiceImpl.downloadImage(taskId, 1, effectId, 3, lBoxLong, listListOf, savePath, "image_0.png", null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
