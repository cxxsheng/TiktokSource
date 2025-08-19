package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import android.content.Context;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import java.util.List;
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
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCPushManagerImpl$showInnerPushFromPopView$1", f = "AIGCPushManagerImpl.kt", i = {}, l = {146, 150}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCPushManagerImpl$showInnerPushFromPopView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $actionType;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ AwemeDraft $draft;
    public final /* synthetic */ AICreationTaskInfo $firstFinishedTask;
    public final /* synthetic */ String $pushText;
    public final /* synthetic */ String $secondLineText;
    public final /* synthetic */ List<AICreationTaskInfo> $taskList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCPushManagerImpl$showInnerPushFromPopView$1(Context context, AwemeDraft awemeDraft, AICreationTaskInfo aICreationTaskInfo, String str, String str2, List<AICreationTaskInfo> list, int i, Continuation<? super AIGCPushManagerImpl$showInnerPushFromPopView$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$draft = awemeDraft;
        this.$firstFinishedTask = aICreationTaskInfo;
        this.$pushText = str;
        this.$secondLineText = str2;
        this.$taskList = list;
        this.$actionType = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCPushManagerImpl$showInnerPushFromPopView$1(this.$context, this.$draft, this.$firstFinishedTask, this.$pushText, this.$secondLineText, this.$taskList, this.$actionType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCPushManagerImpl$showInnerPushFromPopView$1$1", f = "AIGCPushManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AIGCPushManagerImpl$showInnerPushFromPopView$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $actionType;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ AwemeDraft $draft;
        public final /* synthetic */ String $failedCover;
        public final /* synthetic */ AICreationTaskInfo $firstFinishedTask;
        public final /* synthetic */ String $pushText;
        public final /* synthetic */ String $secondLineText;
        public final /* synthetic */ List<AICreationTaskInfo> $taskList;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AwemeDraft awemeDraft, AICreationTaskInfo aICreationTaskInfo, String str, String str2, String str3, Context context, List<AICreationTaskInfo> list, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$draft = awemeDraft;
            this.$firstFinishedTask = aICreationTaskInfo;
            this.$failedCover = str;
            this.$pushText = str2;
            this.$secondLineText = str3;
            this.$context = context;
            this.$taskList = list;
            this.$actionType = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$draft, this.$firstFinishedTask, this.$failedCover, this.$pushText, this.$secondLineText, this.$context, this.$taskList, this.$actionType, continuation);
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
                AwemeDraft awemeDraft = this.$draft;
                AICreationTaskInfo aICreationTaskInfo = this.$firstFinishedTask;
                AIGCPushManagerImpl.LIZLLL(awemeDraft, aICreationTaskInfo, this.$failedCover, this.$pushText, this.$secondLineText, this.$context, this.$taskList, aICreationTaskInfo, this.$actionType);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLIZLLL = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objLIZLLL);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLIZLLL);
        } else {
            ResultKt.throwOnFailure(objLIZLLL);
            AICreationQueueServiceImpl.LIZ.getClass();
            AIGCCoverOverLayManager aIGCCoverOverLayManager = AIGCCoverOverLayManager.LIZ;
            Context context = this.$context;
            AwemeDraft awemeDraft = this.$draft;
            this.label = 1;
            objLIZLLL = aIGCCoverOverLayManager.LIZLLL(context, awemeDraft, this);
            if (objLIZLLL == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = (String) objLIZLLL;
        if (str == null) {
            return Unit.INSTANCE;
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$draft, this.$firstFinishedTask, str, this.$pushText, this.$secondLineText, this.$context, this.$taskList, this.$actionType, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
