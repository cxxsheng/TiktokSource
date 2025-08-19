package com.ss.android.ugc.aweme.tools.draftui.draftbox.utils;

import X.C425890GgC;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DraftBoxMob {
    public static final Set<String> LIZ = new LinkedHashSet();

    public static String LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == -1) {
                return "fail";
            }
            if (num.intValue() == 1) {
                return "loading";
            }
            if (num.intValue() == 3 || num.intValue() == 4) {
                return "success";
            }
            return "";
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0096 A[PHI: r7 r8
      0x0096: PHI (r7v1 com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData) = 
      (r7v0 com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData)
      (r7v3 com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData)
     binds: [B:48:0x0093, B:20:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0096: PHI (r8v2 com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel) = 
      (r8v1 com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel)
      (r8v4 com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel)
     binds: [B:48:0x0093, B:20:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft r14) {
        /*
            r4 = r14
            if (r4 != 0) goto L4
            return
        L4:
            com.ss.ugc.aweme.AwemeDraftModel r0 = r4.LJJIJ()
            r6 = 0
            if (r0 == 0) goto L98
            com.ss.ugc.aweme.creative.AIGCStickerModel r0 = r0.getAigcStickerModel()
        Lf:
            java.lang.String r2 = "click_draft_card"
            if (r0 != 0) goto L9b
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = r0.getOrNull()
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.aicreation.IAICreationQueueService r0 = r0.aiCreationQueueService()
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r8 = r0.getEditEffectModel(r4)
            if (r8 == 0) goto L92
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r8.getAiCreationEditModel()
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData r7 = r0.getUgcLoraData()
        L31:
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r8.getAiCreationEditModel()
            if (r0 == 0) goto L96
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo r12 = r0.getAiCreationQueueInfo()
        L3b:
            com.ss.ugc.aweme.AwemeDraftModel r0 = r4.LJJIJ()
            com.ss.ugc.aweme.creative.PropModel r0 = r0.getProp()
            if (r0 == 0) goto L8f
            com.ss.ugc.aweme.creative.RecordStickerModel r0 = r0.getRecordStickerModel()
            if (r0 == 0) goto L8f
            java.util.List r0 = r0.getSegmentStickerModels()
            if (r0 == 0) goto L8f
            java.lang.Object r5 = kotlin.collections.CollectionsKt.lastOrNull(r0)
            com.ss.ugc.aweme.creative.RecordSegmentStickerModel r5 = (com.ss.ugc.aweme.creative.RecordSegmentStickerModel) r5
            if (r5 == 0) goto L5d
            java.lang.String r6 = r5.getAigcType()
        L5d:
            if (r12 == 0) goto L64
            java.lang.String r0 = "draft_box"
            r12.setEnterEditMethod(r0)
        L64:
            r1 = 1
            if (r8 == 0) goto L83
            boolean r0 = r8.isAICreationProp()
            if (r0 != r1) goto L83
            if (r12 == 0) goto L83
            boolean r0 = r12.getUseQueue()
            if (r0 != r1) goto L83
            kotlin.jvm.internal.ALambdaS89S0400000_9 r9 = new kotlin.jvm.internal.ALambdaS89S0400000_9
            r14 = 20
            r10 = r4
            r11 = r8
            r13 = r7
            r9.<init>(r10, r11, r12, r13, r14)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r2, r9)
        L82:
            return
        L83:
            if (r6 == 0) goto L82
            kotlin.jvm.internal.ALambdaS16S1400000_9 r3 = new kotlin.jvm.internal.ALambdaS16S1400000_9
            r9 = 4
            r3.<init>(r4, r5, r6, r7, r8, r9)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r2, r3)
            return
        L8f:
            r5 = r6
            goto L5d
        L91:
            r8 = r6
        L92:
            r7 = r6
            if (r8 == 0) goto L96
            goto L31
        L96:
            r12 = r6
            goto L3b
        L98:
            r0 = r6
            goto Lf
        L9b:
            kotlin.jvm.internal.ALambdaS893S0100000_9 r1 = new kotlin.jvm.internal.ALambdaS893S0100000_9
            r0 = 752(0x2f0, float:1.054E-42)
            r1.<init>(r4, r0)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftBoxMob.LIZIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft):void");
    }

    public static void LIZLLL(AwemeDraft awemeDraft, boolean z) {
        AIGCStickerModel aigcStickerModel;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        EditPageSlideEffectMobModel editEffectModel;
        if (awemeDraft == null) {
            return;
        }
        Set<String> set = LIZ;
        if (set.contains(awemeDraft.LJJIII())) {
            return;
        }
        String strLJJIII = awemeDraft.LJJIII();
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
        set.add(strLJJIII);
        AwemeDraftModel awemeDraftModelLJJIJ = awemeDraft.LJJIJ();
        AICreationQueueInfo aiCreationQueueInfo = null;
        if (awemeDraftModelLJJIJ != null) {
            aigcStickerModel = awemeDraftModelLJJIJ.getAigcStickerModel();
        } else {
            aigcStickerModel = null;
        }
        if (aigcStickerModel == null) {
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null && (editEffectModel = iAICreationQueueServiceAiCreationQueueService.getEditEffectModel(awemeDraft)) != null) {
                AICreationEditModel aiCreationEditModel = editEffectModel.getAiCreationEditModel();
                if (aiCreationEditModel != null) {
                    aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo();
                }
                if (editEffectModel != null && editEffectModel.isAICreationProp() && aiCreationQueueInfo != null && aiCreationQueueInfo.getUseQueue()) {
                    CreativeMonitorExperiment.LJII("show_draft_card", new ALambdaS232S0300000_9(awemeDraft, editEffectModel, aiCreationQueueInfo, 62));
                    return;
                }
                return;
            }
            return;
        }
        CreativeMonitorExperiment.LJII("show_draft_card", new ALambdaS80S0110000_9(awemeDraft, z, 31));
    }

    public static void LIZJ(final boolean z, final CoverLoadType coverLoadType, final long j, final BriefAwemeDraft draft, final boolean z2) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(coverLoadType, "coverLoadType");
        CreativeMonitorExperiment.LJII("draft_cover_load", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftBoxMob$mobDraftCoverLoaded$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String strLJJI;
                Object objValueOf;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                Boolean boolValueOf = Boolean.valueOf(z);
                Boolean bool = Boolean.TRUE;
                creativeMobEvent.appendParam("is_success", Intrinsics.areEqual(boolValueOf, bool) ? 1 : 0);
                creativeMobEvent.appendParam("is_not_recommed_way", coverLoadType.getType());
                creativeMobEvent.appendParam("time", System.currentTimeMillis() - j);
                BriefAwemeDraft briefAwemeDraft = draft;
                String strLJJ = "";
                if (!(briefAwemeDraft instanceof AwemeDraft)) {
                    strLJJI = "";
                } else {
                    strLJJI = ((AwemeDraft) briefAwemeDraft).LJJI();
                }
                creativeMobEvent.appendParam("content_type", strLJJI);
                BriefAwemeDraft briefAwemeDraft2 = draft;
                if (briefAwemeDraft2 instanceof AwemeDraft) {
                    strLJJ = ((AwemeDraft) briefAwemeDraft2).LJJ();
                }
                creativeMobEvent.appendParam("content_source", strLJJ);
                if (draft.LIZ() != null) {
                    C425890GgC c425890GgCLIZ = draft.LIZ();
                    if (c425890GgCLIZ != null) {
                        objValueOf = c425890GgCLIZ.LIZJ();
                    } else {
                        objValueOf = null;
                    }
                } else {
                    BriefAwemeDraft briefAwemeDraft3 = draft;
                    if (briefAwemeDraft3 instanceof AwemeDraft) {
                        objValueOf = Integer.valueOf(((AwemeDraft) briefAwemeDraft3).LJJIJIL());
                    } else {
                        objValueOf = "error";
                    }
                }
                creativeMobEvent.appendParam("draft_type", objValueOf);
                creativeMobEvent.appendParam("is_in_dir", Intrinsics.areEqual(Boolean.valueOf(z2), bool) ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
    }
}
