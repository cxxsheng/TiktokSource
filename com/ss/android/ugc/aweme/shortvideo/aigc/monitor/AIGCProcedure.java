package com.ss.android.ugc.aweme.shortvideo.aigc.monitor;

import X.C0GHU;
import X.C0GNG;
import X.C0GNP;
import X.C0GNQ;
import X.C0GNZ;
import X.C417680GJf;
import X.C418540GMn;
import android.os.Handler;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;

/* loaded from: classes2.dex */
public final class AIGCProcedure implements C0GNG {
    public boolean LIZ;
    public final AIGCMobParams LIZIZ;
    public final C417680GJf LIZJ;
    public Function1<? super C0GNP, ? extends List<C0GNQ>> LIZLLL;
    public final Map<String, List<C0GNZ>> LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Map<String, List<C0GNZ>> LJIIIIZZ;

    @Override // X.C0GNG
    public final void LJ() {
        this.LIZLLL = null;
    }

    @Override // X.C0GNG
    public final C417680GJf LIZJ() {
        return this.LIZJ;
    }

    @Override // X.C0GNG
    public final Map<String, List<C0GNZ>> LJIIIIZZ() {
        return this.LJ;
    }

    @Override // X.C0GNG
    public final Function1<C0GNP, List<C0GNQ>> LJIIJ() {
        return this.LIZLLL;
    }

    @Override // X.C0GNG
    public final Map<String, List<C0GNZ>> LJIIJJI() {
        return this.LJIIIIZZ;
    }

    @Override // X.C0GNG
    public final boolean LJIILIIL() {
        return this.LIZ;
    }

    @Override // X.C0GNG
    public final AIGCMobParams getMobParams() {
        return this.LIZIZ;
    }

    @Override // X.C0GNG
    public final Map<String, List<C0GNQ>> LIZIZ() {
        return (Map) this.LJFF.getValue();
    }

    @Override // X.C0GNG
    public final void LJFF() {
        this.LIZLLL = new ALambdaS893S0100000_9(this, 476);
    }

    @Override // X.C0GNG
    public final Map<String, List<C0GNQ>> LJIIIZ() {
        return (Map) this.LJII.getValue();
    }

    @Override // X.C0GNG
    public final Map<String, Map<String, Integer>> LJIILJJIL() {
        return (Map) this.LJI.getValue();
    }

    @Override // X.C0GNG
    public final void LIZ(final int i) {
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        ((Handler) AIGCPerfMonitor.LJ.getValue()).post(new Runnable() { // from class: X.0GNK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AIGCBusinessMobParams businessMobParams = this.a.LIZIZ.getBusinessMobParams();
                businessMobParams.setPicCnt(businessMobParams.getPicCnt() + i);
            }
        });
    }

    @Override // X.C0GNG
    public final void LIZLLL(final String str) {
        if (str != null && str.length() != 0) {
            AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
            ((Handler) AIGCPerfMonitor.LJ.getValue()).post(new Runnable() { // from class: X.0GNM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ.LIZ += FileUtils.LJIIJ(str);
                }
            });
        }
    }

    @Override // X.C0GNG
    public final void LJI(final int i) {
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        ((Handler) AIGCPerfMonitor.LJ.getValue()).post(new Runnable() { // from class: X.0GNL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AIGCBusinessMobParams businessMobParams = this.a.LIZIZ.getBusinessMobParams();
                businessMobParams.setVideoCnt(businessMobParams.getVideoCnt() + i);
            }
        });
    }

    @Override // X.C0GNG
    public final void LJIIL(AICreationTaskInfo aICreationTaskInfo) {
        boolean zLJIILL;
        if (aICreationTaskInfo == null) {
            return;
        }
        this.LIZIZ.getCoreMobParams().setStickerId(aICreationTaskInfo.getEffectId());
        this.LIZIZ.getCoreMobParams().setStickerName(aICreationTaskInfo.getEffectName());
        AIGCBusinessMobParams businessMobParams = this.LIZIZ.getBusinessMobParams();
        AiGenerationTaskMediaEnum mediaType = aICreationTaskInfo.getMediaType();
        Effect effect = aICreationTaskInfo.LJIIL;
        if (effect != null) {
            zLJIILL = C418540GMn.LJIILL(effect);
        } else {
            zLJIILL = false;
        }
        businessMobParams.setAigcMediaEnum(C0GHU.LIZIZ(mediaType, zLJIILL));
    }

    public AIGCProcedure(AIGCMobParams aIGCMobParams) {
        AIGCMobParams aIGCMobParams2 = aIGCMobParams;
        Object obj = null;
        if (aIGCMobParams2 == null) {
            obj = null;
            aIGCMobParams2 = new AIGCMobParams(new AIGCCoreMobParams("", "", null, null, null, null, null, null), new AIGCBusinessMobParams("", 0, 0, -1, "", 0, null, false, null, 0, false, 0, false, 0, 0L));
        }
        this.LIZIZ = aIGCMobParams2;
        this.LIZJ = new C417680GJf(obj);
        this.LJ = new LinkedHashMap();
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(562));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(856));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(561));
        this.LJIIIIZZ = new LinkedHashMap();
    }

    @Override // X.C0GNG
    public final void LJII(AwemeDraft awemeDraft) {
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        AigcInfoModel aigcInfoModel;
        AIGCMobParams aigcMobParams;
        this.LIZ = true;
        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = null;
        if (awemeDraft != null) {
            infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
        }
        if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData = infiniProjectData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (aigcInfoModel = editPageEffectData.getAigcInfoModel()) != null && (aigcMobParams = aigcInfoModel.getAigcMobParams()) != null) {
            AIGCCoreMobParams coreMobParams = this.LIZIZ.getCoreMobParams();
            if (coreMobParams.getStickerId().length() == 0) {
                coreMobParams.setStickerId(aigcMobParams.getCoreMobParams().getStickerId());
            }
            if (coreMobParams.getStickerName().length() == 0) {
                coreMobParams.setStickerName(aigcMobParams.getCoreMobParams().getStickerName());
            }
            coreMobParams.setAigcSource(aigcMobParams.getCoreMobParams().getAigcSource());
            coreMobParams.setAigcType(aigcMobParams.getCoreMobParams().getAigcType());
            coreMobParams.setAigcScene(aigcMobParams.getCoreMobParams().getAigcScene());
            coreMobParams.setLokiBizParam(aigcMobParams.getCoreMobParams().getLokiBizParam());
            AIGCBusinessMobParams businessMobParams = this.LIZIZ.getBusinessMobParams();
            if (businessMobParams.getTaskId().length() == 0) {
                businessMobParams.setTaskId(aigcMobParams.getBusinessMobParams().getTaskId());
            }
            businessMobParams.setStatus(aigcMobParams.getBusinessMobParams().getStatus());
            businessMobParams.setErrorCode(aigcMobParams.getBusinessMobParams().getErrorCode());
            businessMobParams.setAsync(aigcMobParams.getBusinessMobParams().isAsync());
            businessMobParams.setExitMethod(aigcMobParams.getBusinessMobParams().getExitMethod());
            businessMobParams.setUploadMediaCnt(aigcMobParams.getBusinessMobParams().getUploadMediaCnt());
            businessMobParams.setDraft(aigcMobParams.getBusinessMobParams().isDraft());
            businessMobParams.setRefImageCnt(aigcMobParams.getBusinessMobParams().getRefImageCnt());
            businessMobParams.setMultiLora(aigcMobParams.getBusinessMobParams().isMultiLora());
            businessMobParams.setMultiLoraJoinedNum(aigcMobParams.getBusinessMobParams().getMultiLoraJoinedNum());
            businessMobParams.setClientStartTime(aigcMobParams.getBusinessMobParams().getClientStartTime());
        }
    }
}
