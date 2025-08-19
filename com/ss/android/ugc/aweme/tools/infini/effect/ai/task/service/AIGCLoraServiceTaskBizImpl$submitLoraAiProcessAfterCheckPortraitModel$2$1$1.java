package com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service;

import X.C0GIK;
import X.C0GJG;
import X.C0GJK;
import X.C0GK4;
import X.C1G59;
import X.C417410GIe;
import X.C676260QXt;
import X.C677850Qbc;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitTaskStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.LoraAigcResource;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2$1$1", f = "AIGCLoraServiceTaskBizImpl.kt", i = {0}, l = {153}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0GJG $aigcSyncLoraAiProcessListener;
    public final /* synthetic */ C0GJK $bizCallback;
    public final /* synthetic */ CancellableContinuation<C0GK4> $continuation;
    public final /* synthetic */ String $deviceScore;
    public final /* synthetic */ boolean $isASync;
    public final /* synthetic */ List<LoraAigcResource> $loraPortraitList;
    public final /* synthetic */ boolean $needGenerateSticker;
    public final /* synthetic */ Function1<String, Unit> $serviceCallBack;
    public final /* synthetic */ String $stickerId;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AIGCLoraServiceTaskBizImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2$1$1(CancellableContinuation<? super C0GK4> cancellableContinuation, AIGCLoraServiceTaskBizImpl aIGCLoraServiceTaskBizImpl, List<LoraAigcResource> list, String str, boolean z, String str2, boolean z2, C0GJG c0gjg, Function1<? super String, Unit> function1, C0GJK c0gjk, Continuation<? super AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2$1$1> continuation) {
        super(2, continuation);
        this.$continuation = cancellableContinuation;
        this.this$0 = aIGCLoraServiceTaskBizImpl;
        this.$loraPortraitList = list;
        this.$deviceScore = str;
        this.$isASync = z;
        this.$stickerId = str2;
        this.$needGenerateSticker = z2;
        this.$aigcSyncLoraAiProcessListener = c0gjg;
        this.$serviceCallBack = function1;
        this.$bizCallback = c0gjk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2$1$1 aIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2$1$1 = new AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2$1$1(this.$continuation, this.this$0, this.$loraPortraitList, this.$deviceScore, this.$isASync, this.$stickerId, this.$needGenerateSticker, this.$aigcSyncLoraAiProcessListener, this.$serviceCallBack, this.$bizCallback, continuation);
        aIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2$1$1.L$0 = obj;
        return aIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2$1$1$1", f = "AIGCLoraServiceTaskBizImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CancellableContinuation<C0GK4> $continuation;
        public int label;
        public final /* synthetic */ AIGCLoraServiceTaskBizImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(AIGCLoraServiceTaskBizImpl aIGCLoraServiceTaskBizImpl, CancellableContinuation<? super C0GK4> cancellableContinuation, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = aIGCLoraServiceTaskBizImpl;
            this.$continuation = cancellableContinuation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$continuation, continuation);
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
                AIGCLoraServiceTaskBizImpl aIGCLoraServiceTaskBizImpl = this.this$0;
                if (this.$continuation.isActive()) {
                    Activity activityLIZ = aIGCLoraServiceTaskBizImpl.LIZ();
                    C677850Qbc c677850Qbc = new C677850Qbc();
                    c677850Qbc.LIZ.LIZ = aIGCLoraServiceTaskBizImpl.LIZ().getString(R.string.__res_0x7f11b4e1);
                    c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                    CreativeStyleToastFactory.LIZ(activityLIZ, c677850Qbc).show();
                } else {
                    Activity activityLIZ2 = aIGCLoraServiceTaskBizImpl.LIZ();
                    C677850Qbc c677850Qbc2 = new C677850Qbc();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(aIGCLoraServiceTaskBizImpl.LIZ().getString(R.string.__res_0x7f11b4e1));
                    sb.append(aIGCLoraServiceTaskBizImpl.LIZ().getString(R.string.__res_0x7f11b4e0));
                    c677850Qbc2.LIZ.LIZ = StringBuilderCache.release(sb);
                    c677850Qbc2.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                    CreativeStyleToastFactory.LIZ(activityLIZ2, c677850Qbc2).show();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        AICreationEditModel aICreationEditModelCopy;
        Object orThrow = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(orThrow);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(orThrow);
            coroutineScope = (CoroutineScope) this.L$0;
            C0GIK c0gik = C0GIK.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createModel ");
            sb.append(this.$continuation.isActive());
            C1G59.LJIILJJIL(c0gik, "InfiniAICreationNewComponent", StringBuilderCache.release(sb));
            AIGCLoraServiceTaskBizImpl aIGCLoraServiceTaskBizImpl = this.this$0;
            List<LoraAigcResource> list = this.$loraPortraitList;
            Intrinsics.checkNotNull(list);
            String str = this.$deviceScore;
            boolean z2 = this.$isASync;
            String str2 = this.$stickerId;
            boolean z3 = this.$needGenerateSticker;
            this.L$0 = coroutineScope;
            this.label = 1;
            aIGCLoraServiceTaskBizImpl.getClass();
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AIGCLoraServiceTaskBizImpl$createModel$2$1(aIGCLoraServiceTaskBizImpl, list, z2, str2, z3, safeContinuation, str, true, null), 3, null);
            orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AiProfileTaskResponse aiProfileTaskResponse = (AiProfileTaskResponse) orThrow;
        if (aiProfileTaskResponse == null || aiProfileTaskResponse.getStatusCodeImpl() != 0) {
            z = false;
        }
        Object c417410GIe = null;
        if (z) {
            C0GIK c0gik2 = C0GIK.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createModel success ");
            sb2.append(this.$continuation.isActive());
            C1G59.LJIILJJIL(c0gik2, "InfiniAICreationNewComponent", StringBuilderCache.release(sb2));
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass1(this.this$0, this.$continuation, null), 2, null);
            this.$aigcSyncLoraAiProcessListener.LIZ(0);
            EditPageSlideEffectMobModel editPageSlideEffectMobModelLIZJ = this.this$0.LIZJ();
            AICreationEditModel aiCreationEditModel = this.this$0.LIZJ().getAiCreationEditModel();
            if (aiCreationEditModel != null) {
                aICreationEditModelCopy = aiCreationEditModel.copy(aiCreationEditModel.suiteEffectId, aiCreationEditModel.suiteSlotModels, aiCreationEditModel.isAISuite, aiCreationEditModel.maxCount, aiCreationEditModel.preloadCount, aiCreationEditModel.aiCreationQueueInfo, aiCreationEditModel.coverPath, aiCreationEditModel.rawMediaList, aiCreationEditModel.multipleStylesSlotModels, aiCreationEditModel.lastSelectedIndex, aiCreationEditModel.isNewMultipleStyles, aiCreationEditModel.tryAgainCount, aiCreationEditModel.aigcType, aiCreationEditModel.aigcFromGroupId, aiCreationEditModel.fromScenario, aiCreationEditModel.curRecommendMobModel, aiCreationEditModel.ugcLoraData, aiCreationEditModel.newPipelineData, aiCreationEditModel.synGeneratedResult, aiCreationEditModel.effectProvider, null, aiCreationEditModel.aigcGeneratedMode, aiCreationEditModel.isSameEffectSlot, aiCreationEditModel.aigcInputResource, aiCreationEditModel.aiCreatePage, aiCreationEditModel.initInsertTopMusic, aiCreationEditModel.modelIdList, aiCreationEditModel.backupEffect, aiCreationEditModel.publishModelId, aiCreationEditModel.publishModePicPath, aiCreationEditModel.infiniAvatarList, aiCreationEditModel.staticFirstFramePath, aiCreationEditModel.postFirstFramePath, aiCreationEditModel.aigcGenerateResourceType, aiCreationEditModel.aigcGenerateLivePhotoList, aiCreationEditModel.effectExtra, aiCreationEditModel.aipOutput, aiCreationEditModel.effectMsgData, aiCreationEditModel.bottomSlideIconCover, aiCreationEditModel.retryScene, aiCreationEditModel.retryFromTaskInfo, aiCreationEditModel.unifyLoadingCover, aiCreationEditModel.fusionToolsData, aiCreationEditModel.autoOpenedSlideSlip);
            } else {
                aICreationEditModelCopy = null;
            }
            editPageSlideEffectMobModelLIZJ.setAiCreationEditModel(aICreationEditModelCopy);
            if (this.$continuation.isActive()) {
                Function1<String, Unit> function1 = this.$serviceCallBack;
                AiPortraitTaskStruct taskImpl = aiProfileTaskResponse.getTaskImpl();
                if (taskImpl != null) {
                    c417410GIe = taskImpl.getModelIdImpl();
                }
                function1.invoke(c417410GIe);
            }
        } else {
            C0GIK c0gik3 = C0GIK.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("createModel fail ");
            sb3.append(this.$continuation.isActive());
            C1G59.LJIILJJIL(c0gik3, "InfiniAICreationNewComponent", StringBuilderCache.release(sb3));
            C0GJG c0gjg = this.$aigcSyncLoraAiProcessListener;
            if (aiProfileTaskResponse != null) {
                aiProfileTaskResponse.getStatusMsgImpl();
            }
            c0gjg.LIZ(-1);
            C0GJK c0gjk = this.$bizCallback;
            if (c0gjk != null) {
                c0gjk.LIZIZ(aiProfileTaskResponse);
            }
            CancellableContinuation<C0GK4> cancellableContinuation = this.$continuation;
            if (aiProfileTaskResponse != null) {
                c417410GIe = new C417410GIe(aiProfileTaskResponse);
            }
            Result.m1866constructorimpl(c417410GIe);
            cancellableContinuation.resumeWith(c417410GIe);
        }
        return Unit.INSTANCE;
    }
}
