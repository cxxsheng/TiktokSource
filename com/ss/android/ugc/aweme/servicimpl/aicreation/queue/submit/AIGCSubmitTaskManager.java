package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.submit;

import X.C0GGY;
import X.C0GHA;
import X.C0GHL;
import X.C0GIS;
import X.C0GM5;
import X.C1G59;
import X.C2268221DjV;
import X.C417050GGu;
import X.C417060GGv;
import X.C417080GGx;
import X.C418540GMn;
import X.C500380Jd3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aicreation.EnableAIVideoNoticeButtonOpt;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.model.AigcAsyncProcessResponseJson;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creative.ReportModel;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public final class AIGCSubmitTaskManager implements C0GIS {
    public static WeakReference<LifecycleOwner> LIZJ;
    public static final AIGCSubmitTaskManager LIZ = new AIGCSubmitTaskManager();
    public static final C417080GGx LIZIZ = new C417080GGx();
    public static String LIZLLL = "";
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(520));

    @Override // X.C0GIS
    public final String LIZLLL() {
        if (!EnableAIVideoNoticeButtonOpt.LIZIZ) {
            return "";
        }
        return LIZLLL;
    }

    public static void LJI(String str) {
        C1G59.LJIILJJIL(C0GGY.LIZIZ, "AIGCSubmitTask", str);
    }

    @Override // X.C0GIS
    public final void LIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (!EnableAIVideoNoticeButtonOpt.LIZIZ) {
            return;
        }
        LIZJ = new WeakReference<>(lifecycleOwner);
        String strLIZ = C500380Jd3.LIZ();
        strLIZ.toString();
        LIZLLL = strLIZ;
    }

    @Override // X.C0GIS
    public final void LJ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!EnableAIVideoNoticeButtonOpt.LIZIZ) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C417060GGv(CoroutineExceptionHandler.Key)), null, new AIGCSubmitTaskManager$submitTask$2(source, null), 2, null);
    }

    @Override // X.C0GIS
    public final void LJFF(AigcProcessRequest aigcProcessRequest) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleUploadResource, aigcProcessRequest: ");
        sb.append(aigcProcessRequest);
        LJI(StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C417050GGu(CoroutineExceptionHandler.Key))), null, null, new AIGCSubmitTaskManager$handleUploadResource$2(aigcProcessRequest, null), 3, null);
    }

    @Override // X.C0GIS
    public final void LIZJ(AigcProcessResponse aigcProcessResponse) {
        LifecycleOwner lifecycleOwner;
        boolean z;
        LifecycleOwner lifecycleOwner2;
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner3;
        Lifecycle lifecycle2;
        if (!EnableAIVideoNoticeButtonOpt.LIZIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeTask submitFromComponent: ");
        WeakReference<LifecycleOwner> weakReference = LIZJ;
        Lifecycle.State currentState = null;
        if (weakReference != null) {
            lifecycleOwner = weakReference.get();
        } else {
            lifecycleOwner = null;
        }
        if (lifecycleOwner != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", lifecycle: ");
        WeakReference<LifecycleOwner> weakReference2 = LIZJ;
        if (weakReference2 != null && (lifecycleOwner3 = weakReference2.get()) != null && (lifecycle2 = lifecycleOwner3.getLifecycle()) != null) {
            currentState = lifecycle2.getCurrentState();
        }
        sb.append(currentState);
        LJI(StringBuilderCache.release(sb));
        ALambdaS840S0100000_9 aLambdaS840S0100000_9 = new ALambdaS840S0100000_9(aigcProcessResponse, 196);
        WeakReference<LifecycleOwner> weakReference3 = LIZJ;
        if (weakReference3 != null && (lifecycleOwner2 = weakReference3.get()) != null && (lifecycle = lifecycleOwner2.getLifecycle()) != null) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED && LIZLLL.length() > 0) {
                aLambdaS840S0100000_9.invoke();
            }
        } else {
            Result.m1865boximpl(((Result) aLambdaS840S0100000_9.invoke()).m1875unboximpl());
        }
        LIZIZ.LIZJ(LIZLLL);
        LIZLLL = "";
    }

    @Override // X.C0GIS
    public final void LIZIZ(String tempTaskId, String draftId) {
        Intrinsics.checkNotNullParameter(tempTaskId, "tempTaskId");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        if (!EnableAIVideoNoticeButtonOpt.LIZIZ) {
            return;
        }
        C417080GGx c417080GGx = LIZIZ;
        c417080GGx.getClass();
        if (tempTaskId.length() != 0 && draftId.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tempTaskId: ");
            sb.append(tempTaskId);
            sb.append(", draftId: ");
            sb.append(draftId);
            C1G59.LJIILJJIL(C0GGY.LIZIZ, "AIGCSubmitTask", StringBuilderCache.release(sb));
            ((ConcurrentHashMap) c417080GGx.LIZ).put(tempTaskId, draftId);
            c417080GGx.LIZIZ.storeString(tempTaskId, draftId);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [T, com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo] */
    public static void LJII(AigcProcessResponse aigcProcessResponse, AigcAsyncProcessResponseJson aigcAsyncProcessResponseJson, AwemeDraft awemeDraft) {
        LifecycleOwner lifecycleOwner;
        boolean z;
        Lifecycle.State currentState;
        boolean z2;
        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ;
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        long waitingMinutes;
        T aICreationTaskInfo;
        String effectListString;
        Integer numValueOf;
        ReportModel report;
        String contentSource;
        String str;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        String effectListString2;
        String name;
        int iIntValue;
        String strLJIIJ;
        Effect effect;
        Integer numValueOf2;
        String strLJIIJ2;
        String strLJIIJ3;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService2;
        String aigcGenerateResourceType;
        LifecycleOwner lifecycleOwner2;
        Lifecycle lifecycle;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAIGCProcessResponse submitFromComponent: ");
        WeakReference<LifecycleOwner> weakReference = LIZJ;
        if (weakReference != null) {
            lifecycleOwner = weakReference.get();
        } else {
            lifecycleOwner = null;
        }
        if (lifecycleOwner != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", lifecycle: ");
        WeakReference<LifecycleOwner> weakReference2 = LIZJ;
        if (weakReference2 != null && (lifecycleOwner2 = weakReference2.get()) != null && (lifecycle = lifecycleOwner2.getLifecycle()) != null) {
            currentState = lifecycle.getCurrentState();
        } else {
            currentState = null;
        }
        sb.append(currentState);
        LJI(StringBuilderCache.release(sb));
        if (aigcProcessResponse == null || aigcAsyncProcessResponseJson == null) {
            return;
        }
        if (aigcProcessResponse.getStatusCodeImpl() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        String taskIdImpl = aigcProcessResponse.getTaskIdImpl();
        if (taskIdImpl == null) {
            LJI("onAIGCProcessResponse: false, taskId is null");
            return;
        }
        if (awemeDraft != null) {
            infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
        } else {
            infiniProjectDraftDataLJJLIIIIJ = null;
        }
        if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData = infiniProjectData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            Effect effect2 = editPageSlideEffectMobModel.getEffect();
            if (aigcAsyncProcessResponseJson.getWaitingMinutes() == -1 && effect2 != null) {
                AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
                if (aiCreationEditModel != null) {
                    aigcGenerateResourceType = aiCreationEditModel.getAigcGenerateResourceType();
                } else {
                    aigcGenerateResourceType = null;
                }
                waitingMinutes = C0GM5.LIZ(effect2, aigcGenerateResourceType);
            } else {
                waitingMinutes = aigcAsyncProcessResponseJson.getWaitingMinutes() * 60 * 1000;
            }
            String waitTimeTip = aigcAsyncProcessResponseJson.getWaitTimeTip();
            String str2 = "";
            if (waitTimeTip == null) {
                waitTimeTip = "";
            }
            int statusCodeImpl = aigcProcessResponse.getStatusCodeImpl();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onAIGCProcessCallback: ");
            sb2.append(z2);
            sb2.append(", ");
            sb2.append(waitingMinutes);
            sb2.append(", ");
            sb2.append(taskIdImpl);
            sb2.append(", ");
            sb2.append(statusCodeImpl);
            LJI(StringBuilderCache.release(sb2));
            if (!StringsKt__StringsKt.isBlank(taskIdImpl) && waitingMinutes >= 0) {
                if (!z2) {
                    if (AIGCRetryConfig.LIZ()) {
                        AICreationEditModel aiCreationEditModel2 = editPageSlideEffectMobModel.getAiCreationEditModel();
                        if (aiCreationEditModel2 != null) {
                            aiCreationEditModel2.setAiCreationQueueInfo(new AICreationQueueInfo(true, -1, taskIdImpl, waitingMinutes, waitTimeTip, 0L, "", null, "", "", AiGenerationTaskMediaEnum.AiGenerationTaskMediaVideo.getValue(), null));
                        }
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AIGCSubmitTaskManager$onAIGCProcessResponse$1(aigcProcessResponse, null), 3, null);
                        return;
                    }
                    return;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                IExternalService.Companion companion = IExternalService.Companion;
                IExternalService orNull = companion.getOrNull();
                if (orNull != null && (iAICreationQueueServiceAiCreationQueueService2 = orNull.aiCreationQueueService()) != null) {
                    aICreationTaskInfo = iAICreationQueueServiceAiCreationQueueService2.getAICreationTaskInfo(taskIdImpl);
                } else {
                    aICreationTaskInfo = 0;
                }
                objectRef.element = aICreationTaskInfo;
                String strLJJIII = awemeDraft.LJJIII();
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
                Effect effect3 = editPageSlideEffectMobModel.getEffect();
                if ((effect3 == null || (effectListString = effect3.getEffectId()) == null) && (effectListString = editPageSlideEffectMobModel.getEffectListString()) == null) {
                    effectListString = "";
                }
                String strLIZ = C0GHL.LIZ(strLJJIII, effectListString);
                if (objectRef.element == 0) {
                    Effect effect4 = editPageSlideEffectMobModel.getEffect();
                    Effect effect5 = editPageSlideEffectMobModel.getEffect();
                    if ((effect5 != null && (effectListString2 = effect5.getEffectId()) != null) || (effectListString2 = editPageSlideEffectMobModel.getEffectListString()) != null) {
                        str2 = effectListString2;
                    }
                    Effect effect6 = editPageSlideEffectMobModel.getEffect();
                    if (effect6 == null || (name = effect6.getName()) == null) {
                        name = "特效";
                    }
                    String strLJJIII2 = awemeDraft.LJJIII();
                    Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getCreationId(...)");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum = AiGenerationTaskMediaEnum.AiGenerationTaskMediaVideo;
                    Effect effect7 = editPageSlideEffectMobModel.getEffect();
                    if (effect7 == null || (strLJIIJ = C418540GMn.LJIIJ(effect7)) == null || Integer.valueOf(EditReportModelKt.aigcType(strLJIIJ)) == null || ((effect = editPageSlideEffectMobModel.getEffect()) != null && (strLJIIJ3 = C418540GMn.LJIIJ(effect)) != null && EditReportModelKt.aigcType(strLJIIJ3) == -1)) {
                        iIntValue = 3;
                    } else {
                        Effect effect8 = editPageSlideEffectMobModel.getEffect();
                        if (effect8 != null && (strLJIIJ2 = C418540GMn.LJIIJ(effect8)) != null) {
                            numValueOf2 = Integer.valueOf(EditReportModelKt.aigcType(strLJIIJ2));
                        } else {
                            numValueOf2 = null;
                        }
                        Intrinsics.checkNotNull(numValueOf2);
                        iIntValue = numValueOf2.intValue();
                    }
                    ?? aICreationTaskInfo2 = new AICreationTaskInfo(str2, name, taskIdImpl, 1, strLJJIII2, iIntValue, strLIZ, null, jCurrentTimeMillis, aiGenerationTaskMediaEnum, null, null, effect4, null, null, 0, 0, false, 16772224);
                    objectRef.element = aICreationTaskInfo2;
                    aICreationTaskInfo2.LJFF(1, true);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("save aicreation taskInfo : ");
                sb3.append(objectRef.element);
                LJI(StringBuilderCache.release(sb3));
                IExternalService orNull2 = companion.getOrNull();
                if (orNull2 != null && (iAICreationQueueServiceAiCreationQueueService = orNull2.aiCreationQueueService()) != null) {
                    iAICreationQueueServiceAiCreationQueueService.startTask((AICreationTaskInfo) objectRef.element);
                }
                AICreationEditModel aiCreationEditModel3 = editPageSlideEffectMobModel.getAiCreationEditModel();
                if (aiCreationEditModel3 != null) {
                    aiCreationEditModel3.setAiCreationQueueInfo(new AICreationQueueInfo(true, 1, taskIdImpl, waitingMinutes, waitTimeTip, 0L, "", null, strLIZ, "", AiGenerationTaskMediaEnum.AiGenerationTaskMediaVideo.getValue(), null));
                }
                C0GHA c0ghaLIZIZ = C2268221DjV.LIZ().LJJJI().LIZIZ();
                Effect effect9 = editPageSlideEffectMobModel.getEffect();
                AICreationEditModel aiCreationEditModel4 = editPageSlideEffectMobModel.getAiCreationEditModel();
                if (aiCreationEditModel4 != null) {
                    numValueOf = Integer.valueOf(aiCreationEditModel4.getAigcType());
                } else {
                    numValueOf = null;
                }
                UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
                c0ghaLIZIZ.LJIIL(taskIdImpl, effect9, numValueOf, unifyAIGCEffectConfig.LJIIL(editPageSlideEffectMobModel), false, editPageSlideEffectMobModel.getEffectListString(), false, null);
                AICreationEditModel aiCreationEditModel5 = editPageSlideEffectMobModel.getAiCreationEditModel();
                if (aiCreationEditModel5 != null) {
                    if (!unifyAIGCEffectConfig.LJIIL(editPageSlideEffectMobModel)) {
                        str = "choose_async";
                    } else {
                        str = "async";
                    }
                    aiCreationEditModel5.setAigcGeneratedMode(str);
                }
                ReportModel report2 = awemeDraft.LJJIJ().getReport();
                if ((report2 == null || (contentSource = report2.getContentSource()) == null || contentSource.length() == 0) && (report = awemeDraft.LJJIJ().getReport()) != null) {
                    report.setContentSource("upload");
                }
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AIGCSubmitTaskManager$onAIGCProcessResponse$2(awemeDraft, editPageSlideEffectMobModel, objectRef, null), 3, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x030e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0392  */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v40, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v21, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIIZZ(kotlinx.coroutines.CoroutineScope r29, java.lang.String r30, java.lang.String r31, kotlin.coroutines.Continuation<? super kotlin.Unit> r32) {
        /*
            Method dump skipped, instructions count: 934
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.submit.AIGCSubmitTaskManager.LJIIIIZZ(kotlinx.coroutines.CoroutineScope, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
