package kotlin.jvm.internal;

import X.C1911490zjU;
import X.C1911500zjV;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* loaded from: classes32.dex */
public class ALambdaS71S0301000_37 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS71S0301000_37 aLambdaS71S0301000_37) {
        ((Function4) aLambdaS71S0301000_37.l2).invoke((RecyclerView) aLambdaS71S0301000_37.l0, (C1911490zjU) aLambdaS71S0301000_37.l1, Integer.valueOf(aLambdaS71S0301000_37.i3), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS71S0301000_37 aLambdaS71S0301000_37) {
        ((Function4) aLambdaS71S0301000_37.l2).invoke((RecyclerView) aLambdaS71S0301000_37.l0, (C1911500zjV) aLambdaS71S0301000_37.l1, Integer.valueOf(aLambdaS71S0301000_37.i3), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS71S0301000_37 aLambdaS71S0301000_37) {
        ((DitoFragment) aLambdaS71S0301000_37.l2).JV().LLLLIL((CopyOnWriteArrayList) aLambdaS71S0301000_37.l0);
        ((DitoFragment) aLambdaS71S0301000_37.l2).JV().notifyItemRangeChanged(aLambdaS71S0301000_37.i3, ((List) aLambdaS71S0301000_37.l1).size());
        ((DitoFragment) aLambdaS71S0301000_37.l2).OV().LJLJLLL().setValue((CopyOnWriteArrayList) aLambdaS71S0301000_37.l0);
        ((DitoFragment) aLambdaS71S0301000_37.l2).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS71S0301000_37 aLambdaS71S0301000_37) {
        ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS71S0301000_37.l2).KV().LLLLIL((CopyOnWriteArrayList) aLambdaS71S0301000_37.l0);
        ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS71S0301000_37.l2).KV().notifyItemRangeChanged(aLambdaS71S0301000_37.i3, ((List) aLambdaS71S0301000_37.l1).size());
        ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS71S0301000_37.l2).PV().LJLL().setValue((CopyOnWriteArrayList) aLambdaS71S0301000_37.l0);
        ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS71S0301000_37.l2).getClass();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS71S0301000_37(com.bytedance.locallife.dito.core.DitoFragment ditoFragment, com.bytedance.locallife.dito.core.DitoFragment ditoFragment2, CopyOnWriteArrayList<BaseDitoModel<?>> copyOnWriteArrayList, int i, List<? extends BaseDitoModel<?>> list) {
        super(0);
        this.$t = list;
        this.l2 = ditoFragment;
        this.l0 = ditoFragment2;
        this.i3 = copyOnWriteArrayList;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS71S0301000_37(Function4 function4, Function4<? super RecyclerView, ? super C1911490zjU, ? super Integer, ? super Function1<? super Long, Unit>, Unit> function42, RecyclerView recyclerView, C1911490zjU c1911490zjU, int i) {
        super(0);
        this.$t = i;
        this.l2 = function4;
        this.l0 = function42;
        this.l1 = recyclerView;
        this.i3 = c1911490zjU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS71S0301000_37(DitoFragment ditoFragment, DitoFragment ditoFragment2, CopyOnWriteArrayList<com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel<?>> copyOnWriteArrayList, int i, List<? extends com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel<?>> list) {
        super(0);
        this.$t = list;
        this.l2 = ditoFragment;
        this.l0 = ditoFragment2;
        this.i3 = copyOnWriteArrayList;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS71S0301000_37(Function4 function4, Function4<? super RecyclerView, ? super C1911500zjV, ? super Integer, ? super Function1<? super Long, Unit>, Unit> function42, RecyclerView recyclerView, C1911500zjV c1911500zjV, int i) {
        super(0);
        this.$t = i;
        this.l2 = function4;
        this.l0 = function42;
        this.l1 = recyclerView;
        this.i3 = c1911500zjV;
    }
}
