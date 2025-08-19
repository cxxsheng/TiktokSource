package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.template;

import X.C0GHA;
import X.C0GJ4;
import X.C0GNG;
import X.C0GQE;
import X.C1748690vUu;
import X.C416790GFu;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcTaskCodeInfo;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.pixelplastic.aigc.extension.AigcTemplateCommonExtensionKt;
import com.ss.android.ugc.aweme.pixelplastic.aigc.extension.AigcTemplateDownloadExtensionKt;
import com.ss.android.ugc.aweme.port.in.common.AigcQuerySource;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequestKt;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.MobExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolsUtilKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS16S1400000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS585S0200000_9;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AsyncTemplateUtilKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(519));

    public static final void LJ(Context context) {
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112672, context);
    }

    public static final void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[async_ai_temp_to_edit]: ");
        sb.append(str);
        ToolsUtilKt.LJI(StringBuilderCache.release(sb));
    }

    public static final boolean LIZLLL(Context context, Uri noticeScheme, C0GNG c0gng) {
        AIGCMobParams mobParams;
        AIGCBusinessMobParams businessMobParams;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(noticeScheme, "noticeScheme");
        String queryParameter = noticeScheme.getQueryParameter("task_id");
        if (queryParameter != null && queryParameter.length() != 0) {
            if (c0gng != null && (mobParams = c0gng.getMobParams()) != null && (businessMobParams = mobParams.getBusinessMobParams()) != null) {
                businessMobParams.setTaskId(queryParameter);
            }
            AIGCPerfMonitor.LIZ.stepConcurrentStartAndReport("tools_aigc_core_ai_post_process_all", "query_task", c0gng, null, null);
            C416790GFu.LIZ.LJ(AigcQuerySource.NOTICE.getValue(), queryParameter, 7, new ALambdaS585S0200000_9(c0gng, context, 11), new ALambdaS482S0200000_9(c0gng, context, 88));
            return true;
        }
        LIZJ("scheme fail 1 taskId is null");
        MobExtensionKt.LIZJ(0, null, "1 taskId is null");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009d A[PHI: r2
      0x009d: PHI (r2v5 java.lang.String) = (r2v2 java.lang.String), (r2v6 java.lang.String) binds: [B:25:0x009b, B:23:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00af A[PHI: r2
      0x00af: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v5 java.lang.String), (r2v5 java.lang.String), (r2v5 java.lang.String) binds: [B:25:0x009b, B:27:0x00a1, B:29:0x00a7, B:31:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(android.content.Context r8, com.ss.android.ugc.aweme.draft.model.AwemeDraft r9, java.lang.String r10, X.C0GNG r11, boolean r12) {
        /*
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0GIx r0 = r0.LJIIIIZZ()
            X.0GIv r1 = r0.LIZJ()
            java.lang.String r0 = "notice"
            X.0GIw r2 = r1.LIZ(r9, r10, r0)
            boolean r0 = r2.LIZ
            r7 = 0
            r6 = r11
            if (r0 != 0) goto L4c
            if (r12 == 0) goto L4c
            java.lang.String r0 = "enterEditPageForAigcTemplate checkAigcTemplateCacheReady fail"
            LIZJ(r0)
            r0 = 2131830386(0x7f112672, float:1.9293768E38)
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZIZ(r0, r8)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "8 msg="
            r1.append(r0)
            java.lang.String r0 = r2.LIZIZ
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            com.ss.android.ugc.aweme.tools.infini.applytemplate.async.MobExtensionKt.LIZJ(r0, r7, r1)
            com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor r3 = com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor.LIZ
            kotlin.jvm.internal.ALambdaS893S0100000_9 r8 = new kotlin.jvm.internal.ALambdaS893S0100000_9
            r0 = 462(0x1ce, float:6.47E-43)
            r8.<init>(r2, r0)
            java.lang.String r4 = "tools_aigc_core_ai_post_process_all"
            java.lang.String r5 = "resource_fetch"
            r3.endConcurrentReportableProcedure(r4, r5, r6, r7, r8)
            return
        L4c:
            java.lang.String r0 = "enterEditPageForAigcTemplate success"
            LIZJ(r0)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0TZo r2 = r0.LJJIIJ()
            com.ss.android.ugc.aweme.draft.model.DraftLoadFrom r1 = new com.ss.android.ugc.aweme.draft.model.DraftLoadFrom
            r0 = 18
            r4 = 1
            r1.<init>(r0, r4)
            java.lang.String r0 = "aigc_async_template"
            r2.LJJIII(r8, r9, r1, r0)
            com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData r1 = r9.LJJLIIIIJ()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r1 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData) r1
            if (r1 == 0) goto L8a
            java.util.List r0 = r1.getPackData()
            if (r0 == 0) goto L8a
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r0.getEditPageEffectData()
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel r7 = r0.getAigcInfoModel()
        L8a:
            java.lang.String r3 = "default"
            if (r7 == 0) goto L9a
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateInfo r0 = r7.getAigcAsyncTemplateInfo()
            if (r0 == 0) goto L9a
            java.lang.String r2 = r0.getTemplateId()
            if (r2 != 0) goto L9d
        L9a:
            r2 = r3
            if (r7 == 0) goto Laf
        L9d:
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateInfo r0 = r7.getAigcAsyncTemplateInfo()
            if (r0 == 0) goto Laf
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateMobInfo r0 = r0.getMobInfo()
            if (r0 == 0) goto Laf
            java.lang.String r1 = r0.getAigcGeneratedMode()
            if (r1 != 0) goto Lb0
        Laf:
            r1 = r3
        Lb0:
            java.lang.String r0 = "notification"
            X.C0GJD.LIZ(r0, r2, r1)
            if (r7 == 0) goto Lc4
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateInfo r0 = r7.getAigcAsyncTemplateInfo()
            if (r0 == 0) goto Lc4
            java.lang.String r0 = r0.getTemplateId()
            if (r0 == 0) goto Lc4
            r3 = r0
        Lc4:
            java.lang.String r0 = "success"
            com.ss.android.ugc.aweme.tools.infini.applytemplate.async.MobExtensionKt.LIZJ(r4, r3, r0)
            com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor r3 = com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor.LIZ
            r0 = 318(0x13e, float:4.46E-43)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r8 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r8 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r8
            java.lang.String r4 = "tools_aigc_core_ai_post_process_all"
            java.lang.String r5 = "resource_fetch"
            r7 = 0
            r3.endConcurrentReportableProcedure(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.template.AsyncTemplateUtilKt.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.draft.model.AwemeDraft, java.lang.String, X.0GNG, boolean):void");
    }

    public static final boolean LIZ(AICreationTaskInfo taskInfo, AigcProcessResponse aiProcessResponse, AwemeDraft awemeDraft, C0GNG c0gng, Function1<? super C0GQE, Unit> onSuccess, Function1<? super String, Unit> onFail, String logScene) {
        boolean z;
        String aigcRequestParams;
        Object obj;
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        AigcInfoModel aigcInfoModel;
        AigcAsyncTemplateInfo aigcAsyncTemplateInfo;
        AwemeDraft awemeDraftQueryDraft = awemeDraft;
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        Intrinsics.checkNotNullParameter(aiProcessResponse, "aiProcessResponse");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        Intrinsics.checkNotNullParameter(logScene, "logScene");
        String taskId = taskInfo.getTaskId();
        if (taskId != null && taskId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && Intrinsics.areEqual(taskInfo.getTaskId(), aiProcessResponse.getTaskIdImpl())) {
            Object obj2 = null;
            if (awemeDraftQueryDraft == null && (awemeDraftQueryDraft = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).draftService().getQueryService().queryDraft(taskInfo.getDraftId(), RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(317)))) == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scene:");
                sb.append(logScene);
                sb.append(" downloadAigcTemplateResource tempDraft=null");
                LIZJ(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("scene:");
                sb2.append(logScene);
                sb2.append(" downloadAigcTemplateResource tempDraft=null");
                onFail.invoke(StringBuilderCache.release(sb2));
                MobExtensionKt.LIZ(0, logScene, taskInfo.getEffectId(), "tempDraft=null");
                return false;
            }
            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraftQueryDraft.LJJLIIIIJ();
            if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData = infiniProjectData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (aigcInfoModel = editPageEffectData.getAigcInfoModel()) != null && (aigcAsyncTemplateInfo = aigcInfoModel.getAigcAsyncTemplateInfo()) != null) {
                aigcRequestParams = aigcAsyncTemplateInfo.getAigcRequestParams();
            } else {
                aigcRequestParams = null;
            }
            try {
                C0GQE c0gqe = (C0GQE) GsonUtil.fromJson(aigcRequestParams, C0GQE.class);
                boolean zLIZIZ = C1748690vUu.LIZIZ(c0gqe.LIZIZ());
                Object obj3 = c0gqe;
                if (!zLIZIZ) {
                    obj3 = null;
                }
                Result.m1866constructorimpl(obj3);
                obj = obj3;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser1.aic.qu.ser3.tem.AsyncTemplateUtilKt", "downloadAigcTemplateResource", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(obj)) {
                obj2 = obj;
            }
            C0GQE c0gqe2 = (C0GQE) obj2;
            if (c0gqe2 == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("scene:");
                sb3.append(logScene);
                sb3.append(" downloadAigcTemplateResource templateAigcRequestModel=null aigcRequestParamsJson:");
                sb3.append(aigcRequestParams);
                LIZJ(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("scene:");
                sb4.append(logScene);
                sb4.append(" downloadAigcTemplateResource templateAigcRequestModel=null aigcRequestParamsJson:");
                sb4.append(aigcRequestParams);
                onFail.invoke(StringBuilderCache.release(sb4));
                String effectId = taskInfo.getEffectId();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("templateAigcRequestModel=null aigcRequestParamsJson:");
                sb5.append(aigcRequestParams);
                MobExtensionKt.LIZ(0, logScene, effectId, StringBuilderCache.release(sb5));
                return false;
            }
            List<C0GJ4> listLIZJ = AigcTemplateCommonExtensionKt.LIZJ(new AigcProcessResponse(0, (String) null, (String) null, (String) null, aiProcessResponse.getResourceMapImpl(), (Map<String, Double>) null, (AigcRetryDetail) null, (AigcTaskCodeInfo) null), c0gqe2.LIZIZ());
            if (((ArrayList) listLIZJ).isEmpty()) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("scene:");
                sb6.append(logScene);
                sb6.append(" downloadAigcTemplateResource parseResult=null");
                onFail.invoke(StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("scene:");
                sb7.append(logScene);
                sb7.append(" downloadAigcTemplateResource parseResult=null");
                LIZJ(StringBuilderCache.release(sb7));
                MobExtensionKt.LIZ(0, logScene, taskInfo.getEffectId(), "parseResult=null");
                return false;
            }
            AigcTemplateDownloadExtensionKt.LIZ(c0gqe2.LIZ(), listLIZJ, (C0GHA) LIZ.getValue(), new LinkedHashMap(), c0gng, new ALambdaS16S1400000_9(logScene, (String) taskInfo, (AICreationTaskInfo) onSuccess, (Function1<? super C0GQE, Unit>) c0gqe2, (C0GQE) awemeDraftQueryDraft, (AwemeDraft) 2), new ALambdaS91S1200000_9(logScene, (String) taskInfo, (AICreationTaskInfo) onFail, (Function1<? super String, Unit>) 20));
            return true;
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("scene:");
        sb8.append(logScene);
        sb8.append(" downloadAigcTemplateResource taskInfo.taskId:");
        sb8.append(taskInfo.getTaskId());
        sb8.append(" aiProcessResponse.taskId:");
        sb8.append(aiProcessResponse.getTaskIdImpl());
        LIZJ(StringBuilderCache.release(sb8));
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("scene:");
        sb9.append(logScene);
        sb9.append(" downloadAigcTemplateResource taskInfo.taskId:");
        sb9.append(taskInfo.getTaskId());
        sb9.append(" aiProcessResponse.taskId:");
        sb9.append(aiProcessResponse.getTaskIdImpl());
        onFail.invoke(StringBuilderCache.release(sb9));
        String effectId2 = taskInfo.getEffectId();
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("taskInfo.taskId:");
        sb10.append(taskInfo.getTaskId());
        sb10.append(" aiProcessResponse.taskId:");
        sb10.append(aiProcessResponse.getTaskIdImpl());
        MobExtensionKt.LIZ(0, logScene, effectId2, StringBuilderCache.release(sb10));
        return false;
    }
}
