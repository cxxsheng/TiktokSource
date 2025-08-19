package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry;

import X.C0GH2;
import X.InterfaceC416340GEb;
import X.InterfaceC683340QkT;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aicreation.IDTaskInflater;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.services.external.draft.IDraftQueryService;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequestKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.AIGCRetryControllerImpl$loadTaskInfoAndTryOpen$1", f = "AIGCRetryControllerImpl.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AIGCRetryControllerImpl$loadTaskInfoAndTryOpen$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aigcType;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ C0GH2 $extraInfo;
    public final /* synthetic */ String $taskId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCRetryControllerImpl$loadTaskInfoAndTryOpen$1(Context context, C0GH2 c0gh2, String str, String str2, Continuation<? super AIGCRetryControllerImpl$loadTaskInfoAndTryOpen$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$extraInfo = c0gh2;
        this.$taskId = str;
        this.$aigcType = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCRetryControllerImpl$loadTaskInfoAndTryOpen$1(this.$context, this.$extraInfo, this.$taskId, this.$aigcType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.AIGCRetryControllerImpl$loadTaskInfoAndTryOpen$1$1", f = "AIGCRetryControllerImpl.kt", i = {}, l = {137, 139}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.AIGCRetryControllerImpl$loadTaskInfoAndTryOpen$1$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $aigcType;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ C0GH2 $extraInfo;
        public final /* synthetic */ String $taskId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, C0GH2 c0gh2, Context context, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$taskId = str;
            this.$extraInfo = c0gh2;
            this.$context = context;
            this.$aigcType = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$taskId, this.$extraInfo, this.$context, this.$aigcType, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.AIGCRetryControllerImpl$loadTaskInfoAndTryOpen$1$1$1", f = "AIGCRetryControllerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.AIGCRetryControllerImpl$loadTaskInfoAndTryOpen$1$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes45.dex */
        public static final class C03661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InterfaceC683340QkT>, Object> {
            public final /* synthetic */ Context $context;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03661(Context context, Continuation<? super C03661> continuation) {
                super(2, continuation);
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03661(this.$context, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InterfaceC683340QkT> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, this.$context);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AwemeDraft awemeDraftQueryDraft;
            IAVDraftService iAVDraftServiceDraftService;
            IDraftQueryService queryService;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                final C0GH2 c0gh2 = this.$extraInfo;
                final String str = this.$aigcType;
                IDTaskInflater iDTaskInflater = new IDTaskInflater(this.$taskId, true, new InterfaceC416340GEb() { // from class: X.0GGr
                    @Override // X.InterfaceC416340GEb
                    public final AICreationTaskInfo LIZ(AICreationTaskInfo aiCreationTaskInfo) {
                        String str2;
                        Intrinsics.checkNotNullParameter(aiCreationTaskInfo, "aiCreationTaskInfo");
                        C0GH2 c0gh22 = c0gh2;
                        if (c0gh22 != null) {
                            str2 = c0gh22.LIZJ;
                        } else {
                            str2 = null;
                        }
                        if (Intrinsics.areEqual(str2, AigcMediaEnum.LivePhoto.getValue())) {
                            aiCreationTaskInfo.LJI(AiGenerationTaskMediaEnum.AiGenerationTaskMediaLivePhoto);
                        }
                        String str3 = str;
                        if (str3 == null) {
                            return aiCreationTaskInfo;
                        }
                        return AICreationTaskInfo.LIZ(aiCreationTaskInfo, null, null, 0, null, EditReportModelKt.aigcType(str3), null, null, false, 16777183);
                    }
                });
                this.label = 1;
                obj = iDTaskInflater.LIZ(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            AICreationTaskInfo aICreationTaskInfo = (AICreationTaskInfo) obj;
            if (aICreationTaskInfo == null) {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C03661 c03661 = new C03661(this.$context, null);
                this.label = 2;
                if (BuildersKt.withContext(main, c03661, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            C0GH2 c0gh22 = this.$extraInfo;
            if (c0gh22 == null || (awemeDraftQueryDraft = c0gh22.LIZIZ) == null) {
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null && (iAVDraftServiceDraftService = orNull.draftService()) != null && (queryService = iAVDraftServiceDraftService.getQueryService()) != null) {
                    awemeDraftQueryDraft = queryService.queryDraft(aICreationTaskInfo.getDraftId(), RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(312)));
                } else {
                    awemeDraftQueryDraft = null;
                }
            }
            final OpenFailedTask openFailedTask = new OpenFailedTask(this.$context, aICreationTaskInfo, this.$extraInfo, awemeDraftQueryDraft);
            if (!NetworkStateManager.getInstance().LIZ()) {
                FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0GCh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, openFailedTask.LIZ);
                    }
                });
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryOpen taskStatus=");
                sb.append(openFailedTask.LIZIZ.getTaskStatus());
                sb.append(' ');
                sb.append(openFailedTask.LIZIZ.getTaskId());
                StringBuilderCache.release(sb);
                if (openFailedTask.LIZIZ.getTaskStatus() != -1) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getTaskInfo failed ,status=");
                    sb2.append(openFailedTask.LIZIZ.getTaskStatus());
                    StringBuilderCache.release(sb2);
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new OpenFailedTask$tryOpen$2(openFailedTask, null), 3, null);
                } else {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new OpenFailedTask$tryOpen$3(openFailedTask, null), 3, null);
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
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
            Context context = this.$context;
            C0GH2 c0gh2 = this.$extraInfo;
            if (c0gh2 != null && c0gh2.LIZ) {
                z = true;
            } else {
                z = false;
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$taskId, c0gh2, context, this.$aigcType, null);
            this.label = 1;
            if (TaskUIHelper.LIZ(context, z, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
