package kotlin.jvm.internal;

import X.C0GUF;
import X.C418180GLd;
import X.C418190GLe;
import X.InterfaceC418200GLf;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueCreateEmptyReI;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueStateHandlerKt;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.QueueState;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public class ALambdaS0S3200200_9 extends Lambda implements Function0 {
    public final int $t;
    public long j5;
    public long j6;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3200200_9 aLambdaS0S3200200_9) {
        String effectId;
        Long lKY;
        String effectId2;
        AICreationQueueInfo aiCreationQueueInfo;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
            Effect effect = ((C418180GLd) aLambdaS0S3200200_9.l4).LIZJ.getEffect();
            Intrinsics.checkNotNull(effect);
            String effectId3 = effect.getEffectId();
            Effect effect2 = ((C418180GLd) aLambdaS0S3200200_9.l4).LIZJ.getEffect();
            Intrinsics.checkNotNull(effect2);
            String name = effect2.getName();
            String strLJJIJIIJI = ((AwemeDraft) aLambdaS0S3200200_9.l3).LJJIJIIJI();
            Intrinsics.checkNotNullExpressionValue(strLJJIJIIJI, "getDraftPrimaryKey(...)");
            iAICreationQueueServiceAiCreationQueueService.startTask(new AICreationTaskInfo(effectId3, name, aLambdaS0S3200200_9.s1, 1, strLJJIJIIJI, 3, aLambdaS0S3200200_9.s0, null, System.currentTimeMillis(), AiGenerationTaskMediaEnum.AiGenerationTaskMediaVideo, null, null, null, null, null, 0, 0, false, 16776320));
        }
        InterfaceC418200GLf interfaceC418200GLf = ((C418180GLd) aLambdaS0S3200200_9.l4).LIZ;
        if (interfaceC418200GLf != null) {
            QueueState queueState = QueueState.Success;
            queueState.setDescription(aLambdaS0S3200200_9.s2);
            interfaceC418200GLf.ib1(queueState, Long.valueOf(aLambdaS0S3200200_9.j6));
        }
        AICreationQueueStateHandlerKt.LIZ(((C418180GLd) aLambdaS0S3200200_9.l4).LIZIZ);
        String str = aLambdaS0S3200200_9.s1;
        Effect effect3 = ((C418180GLd) aLambdaS0S3200200_9.l4).LIZJ.getEffect();
        Integer numValueOf = null;
        if (effect3 != null) {
            effectId = effect3.getEffectId();
        } else {
            effectId = null;
        }
        InterfaceC418200GLf interfaceC418200GLf2 = ((C418180GLd) aLambdaS0S3200200_9.l4).LIZ;
        if (interfaceC418200GLf2 != null) {
            lKY = interfaceC418200GLf2.kY();
        } else {
            lKY = null;
        }
        AICreationQueueStateHandlerKt.LJFF(true, lKY, str, effectId, 2, null, null, null);
        C418180GLd c418180GLd = (C418180GLd) aLambdaS0S3200200_9.l4;
        CreationData creationData = c418180GLd.LIZIZ;
        String str2 = aLambdaS0S3200200_9.s1;
        Effect effect4 = c418180GLd.LIZJ.getEffect();
        if (effect4 != null) {
            effectId2 = effect4.getEffectId();
        } else {
            effectId2 = null;
        }
        long j = aLambdaS0S3200200_9.j5;
        AICreationEditModel aiCreationEditModel = ((C418180GLd) aLambdaS0S3200200_9.l4).LIZJ.getAiCreationEditModel();
        if (aiCreationEditModel != null && (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) != null) {
            numValueOf = Integer.valueOf(aiCreationQueueInfo.getMediaType());
        }
        AICreationQueueStateHandlerKt.LIZIZ(creationData, true, str2, 2, effectId2, j, numValueOf, null, null, ((C418180GLd) aLambdaS0S3200200_9.l4).LIZIZ.getEditReportModel().getContentSource());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3200200_9 aLambdaS0S3200200_9) {
        String effectId;
        Long lKY;
        String effectId2;
        AICreationQueueInfo aiCreationQueueInfo;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
            Effect effect = ((C418190GLe) aLambdaS0S3200200_9.l4).LIZJ.getEffect();
            Intrinsics.checkNotNull(effect);
            String effectId3 = effect.getEffectId();
            Effect effect2 = ((C418190GLe) aLambdaS0S3200200_9.l4).LIZJ.getEffect();
            Intrinsics.checkNotNull(effect2);
            String name = effect2.getName();
            String strLJJIJIIJI = ((AwemeDraft) aLambdaS0S3200200_9.l3).LJJIJIIJI();
            Intrinsics.checkNotNullExpressionValue(strLJJIJIIJI, "getDraftPrimaryKey(...)");
            iAICreationQueueServiceAiCreationQueueService.startTask(new AICreationTaskInfo(effectId3, name, aLambdaS0S3200200_9.s1, 1, strLJJIJIIJI, 2, aLambdaS0S3200200_9.s0, null, System.currentTimeMillis(), AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage, null, null, null, null, null, 0, 0, false, 16776320));
        }
        if (((Boolean) AICreationQueueCreateEmptyReI.LIZ.getValue()).booleanValue()) {
            String str = aLambdaS0S3200200_9.s0;
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("reI.png");
                File file = new File(StringBuilderCache.release(sb));
                if (!file.exists()) {
                    file.createNewFile();
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ef.ai.AICreationQueueStateHandler$handle$4$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        InterfaceC418200GLf interfaceC418200GLf = ((C418190GLe) aLambdaS0S3200200_9.l4).LIZ;
        if (interfaceC418200GLf != null) {
            QueueState queueState = QueueState.Success;
            queueState.setDescription(aLambdaS0S3200200_9.s2);
            interfaceC418200GLf.ib1(queueState, Long.valueOf(aLambdaS0S3200200_9.j6));
        }
        C0GUF c0guf = C0GUF.LIZJ;
        int i = ((Keva) c0guf.LIZIZ.getValue()).getInt("queue_count", 0);
        if (i == 0) {
            ((Keva) c0guf.LIZIZ.getValue()).storeLong("queue_timestamp_first", System.currentTimeMillis());
        }
        ((Keva) c0guf.LIZIZ.getValue()).storeInt("queue_count", i + 1);
        AICreationQueueStateHandlerKt.LIZ(((C418190GLe) aLambdaS0S3200200_9.l4).LIZIZ);
        String str2 = aLambdaS0S3200200_9.s1;
        Effect effect3 = ((C418190GLe) aLambdaS0S3200200_9.l4).LIZJ.getEffect();
        Integer numValueOf = null;
        if (effect3 != null) {
            effectId = effect3.getEffectId();
        } else {
            effectId = null;
        }
        InterfaceC418200GLf interfaceC418200GLf2 = ((C418190GLe) aLambdaS0S3200200_9.l4).LIZ;
        if (interfaceC418200GLf2 != null) {
            lKY = interfaceC418200GLf2.kY();
        } else {
            lKY = null;
        }
        AICreationQueueStateHandlerKt.LJFF(true, lKY, str2, effectId, 1, null, null, null);
        C418190GLe c418190GLe = (C418190GLe) aLambdaS0S3200200_9.l4;
        CreationData creationData = c418190GLe.LIZIZ;
        String str3 = aLambdaS0S3200200_9.s1;
        Effect effect4 = c418190GLe.LIZJ.getEffect();
        if (effect4 != null) {
            effectId2 = effect4.getEffectId();
        } else {
            effectId2 = null;
        }
        long j = aLambdaS0S3200200_9.j5;
        AICreationEditModel aiCreationEditModel = ((C418190GLe) aLambdaS0S3200200_9.l4).LIZJ.getAiCreationEditModel();
        if (aiCreationEditModel != null && (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) != null) {
            numValueOf = Integer.valueOf(aiCreationQueueInfo.getMediaType());
        }
        AICreationQueueStateHandlerKt.LIZIZ(creationData, true, str3, 1, effectId2, j, numValueOf, null, null, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3200200_9(C418180GLd c418180GLd, AwemeDraft awemeDraft, String str, String str2, long j, long j2, String str3, int i) {
        super(0);
        this.$t = i;
        this.l4 = c418180GLd;
        this.l3 = awemeDraft;
        this.s1 = str;
        this.s0 = str2;
        this.j6 = j;
        this.j5 = j2;
        this.s2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3200200_9(C418190GLe c418190GLe, AwemeDraft awemeDraft, String str, String str2, long j, long j2, String str3, int i) {
        super(0);
        this.$t = i;
        this.l4 = c418190GLe;
        this.l3 = awemeDraft;
        this.s1 = str;
        this.s0 = str2;
        this.j6 = j;
        this.j5 = j2;
        this.s2 = str3;
    }
}
