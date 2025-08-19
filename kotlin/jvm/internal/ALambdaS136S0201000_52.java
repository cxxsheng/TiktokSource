package kotlin.jvm.internal;

import X.C1ICT;
import X.C1ICV;
import X.C1ICX;
import X.C1ICZ;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.plugin.VirtualRefreshPageTask;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes49.dex */
public class ALambdaS136S0201000_52 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS136S0201000_52 aLambdaS136S0201000_52) {
        if (!((VirtualRefreshPageTask) aLambdaS136S0201000_52.l1).h.get()) {
            ((C1ICX) ((VirtualRefreshPageTask) aLambdaS136S0201000_52.l1).o.getValue()).LIZLLL(((VirtualRefreshPageTask) aLambdaS136S0201000_52.l1).a, (DitoFragment) aLambdaS136S0201000_52.l0);
            C1ICT c1ict = ((VirtualRefreshPageTask) aLambdaS136S0201000_52.l1).c;
            if (c1ict != null) {
                c1ict.hk((DitoFragment) aLambdaS136S0201000_52.l0, aLambdaS136S0201000_52.i2);
            }
            if (((VirtualRefreshPageTask) aLambdaS136S0201000_52.l1).h.compareAndSet(false, true)) {
                ((VirtualRefreshPageTask) aLambdaS136S0201000_52.l1).LJ(true, aLambdaS136S0201000_52.i2, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS136S0201000_52 aLambdaS136S0201000_52) {
        if (!((com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask) aLambdaS136S0201000_52.l1).h.get()) {
            ((C1ICZ) ((com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask) aLambdaS136S0201000_52.l1).p.getValue()).LJFF(((com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask) aLambdaS136S0201000_52.l1).a, (com.bytedance.locallife.dito.core.DitoFragment) aLambdaS136S0201000_52.l0);
            C1ICV c1icv = ((com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask) aLambdaS136S0201000_52.l1).c;
            if (c1icv != null) {
                c1icv.et((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS136S0201000_52.l0, aLambdaS136S0201000_52.i2);
            }
            if (((com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask) aLambdaS136S0201000_52.l1).h.compareAndSet(false, true)) {
                ((com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask) aLambdaS136S0201000_52.l1).LJ(true, aLambdaS136S0201000_52.i2, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0201000_52(com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask virtualRefreshPageTask, com.bytedance.locallife.dito.core.DitoFragment ditoFragment, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = virtualRefreshPageTask;
        this.l0 = ditoFragment;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S0201000_52(VirtualRefreshPageTask virtualRefreshPageTask, DitoFragment ditoFragment, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = virtualRefreshPageTask;
        this.l0 = ditoFragment;
        this.i2 = i;
    }
}
