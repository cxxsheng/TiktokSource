package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GKB;
import X.C0GKO;
import X.C1G59;
import X.C418540GMn;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.AICreationUgcLoraSyncPostProcess;
import com.ss.android.ugc.aweme.property.AICreationUgcLoraSyncPostProcessFallbackEnabled;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$updateResultsForNew$2", f = "InfiniAICreationNewComponent.kt", i = {0}, l = {1488}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class InfiniAICreationNewComponent$updateResultsForNew$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $aigcType;
    public final /* synthetic */ String $coverPath;
    public final /* synthetic */ List<String> $downloadImages;
    public final /* synthetic */ String $effectExtra;
    public final /* synthetic */ AiGenerationTaskMediaEnum $mediaType;
    public final /* synthetic */ List<AigcMedia> $resourceList;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ InfiniAICreationNewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationNewComponent$updateResultsForNew$2(InfiniAICreationNewComponent infiniAICreationNewComponent, List<AigcMedia> list, int i, AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum, List<String> list2, String str, String str2, Continuation<? super InfiniAICreationNewComponent$updateResultsForNew$2> continuation) {
        super(2, continuation);
        this.this$0 = infiniAICreationNewComponent;
        this.$resourceList = list;
        this.$aigcType = i;
        this.$mediaType = aiGenerationTaskMediaEnum;
        this.$downloadImages = list2;
        this.$coverPath = str;
        this.$effectExtra = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InfiniAICreationNewComponent$updateResultsForNew$2 infiniAICreationNewComponent$updateResultsForNew$2 = new InfiniAICreationNewComponent$updateResultsForNew$2(this.this$0, this.$resourceList, this.$aigcType, this.$mediaType, this.$downloadImages, this.$coverPath, this.$effectExtra, continuation);
        infiniAICreationNewComponent$updateResultsForNew$2.L$0 = obj;
        return infiniAICreationNewComponent$updateResultsForNew$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$updateResultsForNew$2$1", f = "InfiniAICreationNewComponent.kt", i = {}, l = {1520, 1521}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$updateResultsForNew$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $aigcType;
        public final /* synthetic */ String $coverPath;
        public final /* synthetic */ List<String> $downloadImages;
        public final /* synthetic */ String $effectExtra;
        public final /* synthetic */ AiGenerationTaskMediaEnum $mediaType;
        public final /* synthetic */ Deferred<Effect> $postProcessEffectBlock;
        public final /* synthetic */ List<AigcMedia> $resourceList;
        public int label;
        public final /* synthetic */ InfiniAICreationNewComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Deferred<? extends Effect> deferred, List<AigcMedia> list, InfiniAICreationNewComponent infiniAICreationNewComponent, String str, int i, AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum, List<String> list2, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$postProcessEffectBlock = deferred;
            this.$resourceList = list;
            this.this$0 = infiniAICreationNewComponent;
            this.$effectExtra = str;
            this.$aigcType = i;
            this.$mediaType = aiGenerationTaskMediaEnum;
            this.$downloadImages = list2;
            this.$coverPath = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$postProcessEffectBlock, this.$resourceList, this.this$0, this.$effectExtra, this.$aigcType, this.$mediaType, this.$downloadImages, this.$coverPath, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objAwait = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(objAwait);
                        return objAwait;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAwait);
            } else {
                ResultKt.throwOnFailure(objAwait);
                Deferred<Effect> deferred = this.$postProcessEffectBlock;
                this.label = 1;
                objAwait = deferred.await(this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            C03871 c03871 = new C03871((Effect) objAwait, this.$resourceList, this.this$0, this.$effectExtra, this.$aigcType, this.$mediaType, this.$downloadImages, this.$coverPath, null);
            this.label = 2;
            objAwait = BuildersKt.withContext(main, c03871, this);
            if (objAwait != coroutine_suspended) {
                return objAwait;
            }
            return coroutine_suspended;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$updateResultsForNew$2$1$1", f = "InfiniAICreationNewComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$updateResultsForNew$2$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ int $aigcType;
            public final /* synthetic */ String $coverPath;
            public final /* synthetic */ List<String> $downloadImages;
            public final /* synthetic */ String $effectExtra;
            public final /* synthetic */ AiGenerationTaskMediaEnum $mediaType;
            public final /* synthetic */ Effect $postProcessEffect;
            public final /* synthetic */ List<AigcMedia> $resourceList;
            public int label;
            public final /* synthetic */ InfiniAICreationNewComponent this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03871(Effect effect, List<AigcMedia> list, InfiniAICreationNewComponent infiniAICreationNewComponent, String str, int i, AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum, List<String> list2, String str2, Continuation<? super C03871> continuation) {
                super(2, continuation);
                this.$postProcessEffect = effect;
                this.$resourceList = list;
                this.this$0 = infiniAICreationNewComponent;
                this.$effectExtra = str;
                this.$aigcType = i;
                this.$mediaType = aiGenerationTaskMediaEnum;
                this.$downloadImages = list2;
                this.$coverPath = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03871(this.$postProcessEffect, this.$resourceList, this.this$0, this.$effectExtra, this.$aigcType, this.$mediaType, this.$downloadImages, this.$coverPath, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                AICreationQueueInfo aiCreationQueueInfo;
                AICreationQueueInfo aiCreationQueueInfo2;
                String originalImagePath;
                AIGCUGCLORAData ugcLoraData;
                AIGCUGCLORAData ugcLoraData2;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    int modelUserType = -1;
                    if (this.$postProcessEffect != null) {
                        List<AigcMedia> list = this.$resourceList;
                        if (list != null && !list.isEmpty()) {
                            C0GKB c0gkbX0 = this.this$0.x0();
                            if (c0gkbX0 != null) {
                                AICreationEditModel aiCreationEditModel = this.this$0.b.LIZ.getAiCreationEditModel();
                                String str = "";
                                if (aiCreationEditModel == null || (ugcLoraData2 = aiCreationEditModel.getUgcLoraData()) == null || (originalImagePath = ugcLoraData2.getOriginalImagePath()) == null) {
                                    originalImagePath = "";
                                }
                                String path = this.$resourceList.get(0).getPath();
                                String str2 = this.$effectExtra;
                                if (str2 != null) {
                                    str = str2;
                                }
                                AICreationEditModel aiCreationEditModel2 = this.this$0.b.LIZ.getAiCreationEditModel();
                                if (aiCreationEditModel2 != null && (ugcLoraData = aiCreationEditModel2.getUgcLoraData()) != null) {
                                    modelUserType = ugcLoraData.getModelUserType();
                                }
                                c0gkbX0.BA0(new C0GKO(originalImagePath, path, str, modelUserType));
                            }
                            AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
                            AIGCPerfMonitor.LIZ.stepStartAndReport("tools_aigc_core_ai_process_all", "post_process", null, null);
                            C0GKB c0gkbX02 = this.this$0.x0();
                            if (c0gkbX02 == null) {
                                return null;
                            }
                            c0gkbX02.Uo0(this.$postProcessEffect);
                            return Unit.INSTANCE;
                        }
                        AICreationEditModel aiCreationEditModel3 = this.this$0.b.LIZ.getAiCreationEditModel();
                        if (aiCreationEditModel3 != null && (aiCreationQueueInfo2 = aiCreationEditModel3.getAiCreationQueueInfo()) != null) {
                            aiCreationQueueInfo2.setStatus(-1);
                        }
                        InfiniAICreationNewComponent.n1(this.this$0, SynRequestStatus.FAILURE);
                        return Unit.INSTANCE;
                    }
                    if (!this.$resourceList.isEmpty()) {
                        this.this$0.i1(this.$aigcType, this.$mediaType, this.$resourceList, this.$downloadImages, this.$coverPath);
                        InfiniAICreationNewComponent.n1(this.this$0, SynRequestStatus.SUCCESS);
                    } else {
                        AICreationEditModel aiCreationEditModel4 = this.this$0.b.LIZ.getAiCreationEditModel();
                        if (aiCreationEditModel4 != null && (aiCreationQueueInfo = aiCreationEditModel4.getAiCreationQueueInfo()) != null) {
                            aiCreationQueueInfo.setStatus(-1);
                        }
                        InfiniAICreationNewComponent.n1(this.this$0, SynRequestStatus.FAILURE);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        AICreationQueueInfo aiCreationQueueInfo;
        String strLJJI;
        Deferred deferredAsync$default;
        Object objQ0 = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(objQ0);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objQ0);
            coroutineScope = (CoroutineScope) this.L$0;
            InfiniAICreationNewComponent infiniAICreationNewComponent = this.this$0;
            this.L$0 = coroutineScope;
            this.label = 1;
            objQ0 = infiniAICreationNewComponent.Q0(this);
            if (objQ0 == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Effect effect = (Effect) objQ0;
        if (AICreationUgcLoraSyncPostProcess.LIZ() && this.this$0.O0()) {
            ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
            C1G59.LJIILJJIL(aIGCSyncEffect, "aigc_sync", "post process enabled");
            if (effect != null) {
                strLJJI = C418540GMn.LJJI(effect);
            } else {
                strLJJI = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("postProcessEffectId = ");
            sb.append(strLJJI);
            C1G59.LJIILJJIL(aIGCSyncEffect, "aigc_sync", StringBuilderCache.release(sb));
            if (strLJJI == null) {
                if (((Boolean) AICreationUgcLoraSyncPostProcessFallbackEnabled.LIZ.getValue()).booleanValue()) {
                    deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new InfiniAICreationNewComponent$updateResultsForNew$2$postProcessEffectBlock$2(this.this$0, null), 3, null);
                }
            } else {
                deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new InfiniAICreationNewComponent$updateResultsForNew$2$postProcessEffectBlock$1(this.this$0, strLJJI, null), 3, null);
            }
            if (deferredAsync$default != null) {
                BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AnonymousClass1(deferredAsync$default, this.$resourceList, this.this$0, this.$effectExtra, this.$aigcType, this.$mediaType, this.$downloadImages, this.$coverPath, null), 3, null);
            }
            return Unit.INSTANCE;
        }
        C1G59.LJIILJJIL(ToolsLogBusiness.AIGCSyncEffect.INSTANCE, "aigc_sync", "post process disabled");
        if (this.$resourceList.isEmpty()) {
            AICreationEditModel aiCreationEditModel = this.this$0.b.LIZ.getAiCreationEditModel();
            if (aiCreationEditModel != null && (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) != null) {
                aiCreationQueueInfo.setStatus(-1);
            }
            InfiniAICreationNewComponent.n1(this.this$0, SynRequestStatus.FAILURE);
        } else {
            this.this$0.i1(this.$aigcType, this.$mediaType, this.$resourceList, this.$downloadImages, this.$coverPath);
            InfiniAICreationNewComponent.n1(this.this$0, SynRequestStatus.SUCCESS);
        }
        return Unit.INSTANCE;
    }
}
