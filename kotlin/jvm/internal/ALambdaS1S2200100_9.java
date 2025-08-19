package kotlin.jvm.internal;

import X.C418180GLd;
import X.C418190GLe;
import X.InterfaceC418200GLf;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueStateHandlerKt;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.QueueState;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public class ALambdaS1S2200100_9 extends Lambda implements Function0 {
    public final int $t;
    public long j4;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S2200100_9 aLambdaS1S2200100_9) {
        String effectId;
        Long lKY;
        String effectId2;
        AICreationQueueInfo aiCreationQueueInfo;
        AICreationEditModel aiCreationEditModel = ((C418190GLe) aLambdaS1S2200100_9.l3).LIZJ.getAiCreationEditModel();
        Integer numValueOf = null;
        if (aiCreationEditModel != null) {
            aiCreationEditModel.setAiCreationQueueInfo(null);
        }
        InterfaceC418200GLf interfaceC418200GLf = ((C418190GLe) aLambdaS1S2200100_9.l3).LIZ;
        if (interfaceC418200GLf != null) {
            QueueState queueState = QueueState.Failed;
            queueState.setCode(aLambdaS1S2200100_9.s0);
            interfaceC418200GLf.ib1(queueState, null);
        }
        String str = aLambdaS1S2200100_9.s1;
        Effect effect = ((C418190GLe) aLambdaS1S2200100_9.l3).LIZJ.getEffect();
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        InterfaceC418200GLf interfaceC418200GLf2 = ((C418190GLe) aLambdaS1S2200100_9.l3).LIZ;
        if (interfaceC418200GLf2 != null) {
            lKY = interfaceC418200GLf2.kY();
        } else {
            lKY = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload task save draft failed: ");
        sb.append(((Throwable) aLambdaS1S2200100_9.l2).getMessage());
        AICreationQueueStateHandlerKt.LJFF(false, lKY, str, effectId, 1, -100021, StringBuilderCache.release(sb), null);
        C418190GLe c418190GLe = (C418190GLe) aLambdaS1S2200100_9.l3;
        CreationData creationData = c418190GLe.LIZIZ;
        String str2 = aLambdaS1S2200100_9.s1;
        Effect effect2 = c418190GLe.LIZJ.getEffect();
        if (effect2 != null) {
            effectId2 = effect2.getEffectId();
        } else {
            effectId2 = null;
        }
        long j = aLambdaS1S2200100_9.j4;
        AICreationEditModel aiCreationEditModel2 = ((C418190GLe) aLambdaS1S2200100_9.l3).LIZJ.getAiCreationEditModel();
        if (aiCreationEditModel2 != null && (aiCreationQueueInfo = aiCreationEditModel2.getAiCreationQueueInfo()) != null) {
            numValueOf = Integer.valueOf(aiCreationQueueInfo.getMediaType());
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("save draft error: ");
        sb2.append(((Throwable) aLambdaS1S2200100_9.l2).getMessage());
        AICreationQueueStateHandlerKt.LIZIZ(creationData, false, str2, 1, effectId2, j, numValueOf, -100008, StringBuilderCache.release(sb2), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S2200100_9 aLambdaS1S2200100_9) {
        String effectId;
        Long lKY;
        String effectId2;
        AICreationQueueInfo aiCreationQueueInfo;
        AICreationEditModel aiCreationEditModel = ((C418180GLd) aLambdaS1S2200100_9.l3).LIZJ.getAiCreationEditModel();
        Integer numValueOf = null;
        if (aiCreationEditModel != null) {
            aiCreationEditModel.setAiCreationQueueInfo(null);
        }
        InterfaceC418200GLf interfaceC418200GLf = ((C418180GLd) aLambdaS1S2200100_9.l3).LIZ;
        if (interfaceC418200GLf != null) {
            QueueState queueState = QueueState.Failed;
            queueState.setCode(aLambdaS1S2200100_9.s0);
            interfaceC418200GLf.ib1(queueState, null);
        }
        String str = aLambdaS1S2200100_9.s1;
        Effect effect = ((C418180GLd) aLambdaS1S2200100_9.l3).LIZJ.getEffect();
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        InterfaceC418200GLf interfaceC418200GLf2 = ((C418180GLd) aLambdaS1S2200100_9.l3).LIZ;
        if (interfaceC418200GLf2 != null) {
            lKY = interfaceC418200GLf2.kY();
        } else {
            lKY = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload task save draft failed: ");
        sb.append(((Throwable) aLambdaS1S2200100_9.l2).getMessage());
        AICreationQueueStateHandlerKt.LJFF(false, lKY, str, effectId, 2, -100021, StringBuilderCache.release(sb), null);
        C418180GLd c418180GLd = (C418180GLd) aLambdaS1S2200100_9.l3;
        CreationData creationData = c418180GLd.LIZIZ;
        String str2 = aLambdaS1S2200100_9.s1;
        Effect effect2 = c418180GLd.LIZJ.getEffect();
        if (effect2 != null) {
            effectId2 = effect2.getEffectId();
        } else {
            effectId2 = null;
        }
        long j = aLambdaS1S2200100_9.j4;
        AICreationEditModel aiCreationEditModel2 = ((C418180GLd) aLambdaS1S2200100_9.l3).LIZJ.getAiCreationEditModel();
        if (aiCreationEditModel2 != null && (aiCreationQueueInfo = aiCreationEditModel2.getAiCreationQueueInfo()) != null) {
            numValueOf = Integer.valueOf(aiCreationQueueInfo.getMediaType());
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("save draft error: ");
        sb2.append(((Throwable) aLambdaS1S2200100_9.l2).getMessage());
        sb2.append(", ");
        sb2.append(((C418180GLd) aLambdaS1S2200100_9.l3).LIZIZ.getEditReportModel().getContentSource());
        AICreationQueueStateHandlerKt.LIZIZ(creationData, false, str2, 2, effectId2, j, numValueOf, -100008, StringBuilderCache.release(sb2), null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2200100_9(C418180GLd c418180GLd, String str, Throwable th, long j, String str2, int i) {
        super(0);
        this.$t = i;
        this.l3 = c418180GLd;
        this.s1 = str;
        this.l2 = th;
        this.j4 = j;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2200100_9(C418190GLe c418190GLe, String str, Throwable th, long j, String str2, int i) {
        super(0);
        this.$t = i;
        this.l3 = c418190GLe;
        this.s1 = str;
        this.l2 = th;
        this.j4 = j;
        this.s0 = str2;
    }
}
