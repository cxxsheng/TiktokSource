package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.C416330GEa;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aicreation.IDTaskInflater;
import com.ss.android.ugc.aweme.aigc.mob.FailedTaskMob;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationTaskInvalidActivity$onCreate$2$1", f = "AICreationTaskInvalidActivity.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationTaskInvalidActivity$onCreate$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IAICreationQueueService $aiQueueService;
    public final /* synthetic */ String $aigcType;
    public final /* synthetic */ Ref.ObjectRef<String> $effectId;
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ int $isCreateRole;
    public final /* synthetic */ String $taskId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationTaskInvalidActivity$onCreate$2$1(Ref.ObjectRef<String> objectRef, int i, IAICreationQueueService iAICreationQueueService, String str, String str2, String str3, Continuation<? super AICreationTaskInvalidActivity$onCreate$2$1> continuation) {
        super(2, continuation);
        this.$effectId = objectRef;
        this.$isCreateRole = i;
        this.$aiQueueService = iAICreationQueueService;
        this.$taskId = str;
        this.$enterFrom = str2;
        this.$aigcType = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationTaskInvalidActivity$onCreate$2$1(this.$effectId, this.$isCreateRole, this.$aiQueueService, this.$taskId, this.$enterFrom, this.$aigcType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        T effectId;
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
            if (this.$effectId.element == null && this.$isCreateRole != 1) {
                AICreationTaskInfo aICreationTaskInfo = this.$aiQueueService.getAICreationTaskInfo(this.$taskId);
                String str = this.$taskId;
                if (str != null && aICreationTaskInfo == null) {
                    IDTaskInflater iDTaskInflaterLIZ = C416330GEa.LIZ(str, false, 6);
                    this.label = 1;
                    obj = iDTaskInflaterLIZ.LIZ(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            FailedTaskMob.LJ(this.$isCreateRole, this.$enterFrom, this.$effectId.element, this.$aigcType);
            return Unit.INSTANCE;
        }
        AICreationTaskInfo aICreationTaskInfo2 = (AICreationTaskInfo) obj;
        Ref.ObjectRef<String> objectRef = this.$effectId;
        if (aICreationTaskInfo2 != null) {
            effectId = aICreationTaskInfo2.getEffectId();
        } else {
            effectId = 0;
        }
        objectRef.element = effectId;
        this.$aiQueueService.clearTaskInfo(CollectionsKt__CollectionsJVMKt.listOf(this.$taskId));
        FailedTaskMob.LJ(this.$isCreateRole, this.$enterFrom, this.$effectId.element, this.$aigcType);
        return Unit.INSTANCE;
    }
}
