package kotlin.jvm.internal;

import X.InterfaceC732090Sgu;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniPackDelegateOld;
import com.ss.android.ugc.aweme.tools.infini.core.project.InfiniPack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public class ALambdaS40S2200000_18 extends Lambda implements Function0 {
    public final int $t;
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
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS40S2200000_18 aLambdaS40S2200000_18) {
        InterfaceC732090Sgu interfaceC732090SguLJJLIIJ = ((InfiniPackDelegateOld) aLambdaS40S2200000_18.l3).getEditor().LJIIJ().LJJLIIJ(aLambdaS40S2200000_18.s0);
        if (interfaceC732090SguLJJLIIJ != null) {
            interfaceC732090SguLJJLIIJ.LJJI(aLambdaS40S2200000_18.s1, (RenderBuz) aLambdaS40S2200000_18.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS40S2200000_18 aLambdaS40S2200000_18) {
        InterfaceC732090Sgu interfaceC732090SguLJJLIIJ = ((InfiniPack) aLambdaS40S2200000_18.l3).getEditor().LJIIJ().LJJLIIJ(aLambdaS40S2200000_18.s0);
        if (interfaceC732090SguLJJLIIJ != null) {
            interfaceC732090SguLJJLIIJ.LJJI(aLambdaS40S2200000_18.s1, (RenderBuz) aLambdaS40S2200000_18.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS40S2200000_18 aLambdaS40S2200000_18) {
        CreativeMonitorExperiment.LJII("image_album_quality", new ALambdaS20S2200000_18((CreationData) aLambdaS40S2200000_18.l2, (InfiniPackData) aLambdaS40S2200000_18.l3, aLambdaS40S2200000_18.s0, aLambdaS40S2200000_18.s1, 3));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S2200000_18(InfiniPack infiniPack, String str, String str2, RenderBuz renderBuz, int i) {
        super(0);
        this.$t = i;
        this.l3 = infiniPack;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = renderBuz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S2200000_18(CreationData creationData, InfiniPackData infiniPackData, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = creationData;
        this.l3 = infiniPackData;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S2200000_18(InfiniPackDelegateOld infiniPackDelegateOld, String str, String str2, RenderBuz renderBuz, int i) {
        super(0);
        this.$t = i;
        this.l3 = infiniPackDelegateOld;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = renderBuz;
    }
}
