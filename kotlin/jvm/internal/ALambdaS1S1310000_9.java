package kotlin.jvm.internal;

import X.C0GDR;
import X.C2122308Da;
import X.C418540GMn;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS1S1310000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1310000_9 aLambdaS1S1310000_9, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C0GDR) aLambdaS1S1310000_9.l3).LJJJIL((IFetchEffectChannelListener) aLambdaS1S1310000_9.l1, aLambdaS1S1310000_9.s0, false, aLambdaS1S1310000_9.z4);
        } else {
            ((IFetchEffectChannelListener) aLambdaS1S1310000_9.l1).onSuccess((EffectChannelResponse) aLambdaS1S1310000_9.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1310000_9 aLambdaS1S1310000_9, Object obj) {
        GenericTemplate genericTemplate;
        boolean z;
        boolean z2;
        Effect effect = (Effect) obj;
        boolean z3 = false;
        if (aLambdaS1S1310000_9.z4) {
            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
            boolean zLJ = UnifyAIGCEffectConfig.LJ(((InfiniAICreationComponent2) aLambdaS1S1310000_9.l3).getCreationData());
            if (effect instanceof GenericTemplate) {
                genericTemplate = (GenericTemplate) effect;
            } else {
                genericTemplate = null;
            }
            if (C2122308Da.LIZ(genericTemplate)) {
                z = true;
            } else {
                z = false;
            }
            if (effect != null && C418540GMn.LJJJJIZL(effect)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (zLJ && (z || z2)) {
                z3 = true;
            }
        }
        ((InfiniAICreationComponent2) aLambdaS1S1310000_9.l3).a1(aLambdaS1S1310000_9.s0, !z3, (List) aLambdaS1S1310000_9.l2, (List) aLambdaS1S1310000_9.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1310000_9(C0GDR c0gdr, String str, boolean z, IFetchEffectChannelListener iFetchEffectChannelListener, EffectChannelResponse effectChannelResponse, int i) {
        super(1);
        this.$t = i;
        this.l3 = c0gdr;
        this.s0 = str;
        this.z4 = z;
        this.l1 = iFetchEffectChannelListener;
        this.l2 = effectChannelResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S1310000_9(boolean z, boolean z2, InfiniAICreationComponent2 infiniAICreationComponent2, List<AigcMedia> list, List<String> list2, String str) {
        super(1);
        this.$t = str;
        this.z4 = z;
        this.l3 = z2;
        this.l2 = infiniAICreationComponent2;
        this.l1 = list;
        this.s0 = list2;
    }
}
