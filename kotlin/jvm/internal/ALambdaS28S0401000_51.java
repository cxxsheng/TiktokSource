package kotlin.jvm.internal;

import X.C2342231Gfa;
import X.C2342241Gfb;
import com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes48.dex */
public class ALambdaS28S0401000_51 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS28S0401000_51 aLambdaS28S0401000_51) {
        LiveLocalLifeGoodsAdapter.LLLLLLJ((LiveLocalLifeGoodsAdapter) aLambdaS28S0401000_51.l3, aLambdaS28S0401000_51.i4, (LiveGoodsShelvesResponse) aLambdaS28S0401000_51.l1, (C2342231Gfa) aLambdaS28S0401000_51.l2, (List) aLambdaS28S0401000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS28S0401000_51 aLambdaS28S0401000_51) {
        LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapter = (LiveLocalLifeGoodsAdapter) aLambdaS28S0401000_51.l3;
        liveLocalLifeGoodsAdapter.n = true;
        LiveLocalLifeGoodsAdapter.LLLLLLJ(liveLocalLifeGoodsAdapter, aLambdaS28S0401000_51.i4, (LiveGoodsShelvesResponse) aLambdaS28S0401000_51.l1, (C2342231Gfa) aLambdaS28S0401000_51.l2, (List) aLambdaS28S0401000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS28S0401000_51 aLambdaS28S0401000_51) {
        com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter.LLLLLLJ((com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter) aLambdaS28S0401000_51.l3, aLambdaS28S0401000_51.i4, (com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse) aLambdaS28S0401000_51.l1, (C2342241Gfb) aLambdaS28S0401000_51.l2, (List) aLambdaS28S0401000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS28S0401000_51 aLambdaS28S0401000_51) {
        com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapter = (com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter) aLambdaS28S0401000_51.l3;
        liveLocalLifeGoodsAdapter.n = true;
        com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter.LLLLLLJ(liveLocalLifeGoodsAdapter, aLambdaS28S0401000_51.i4, (com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse) aLambdaS28S0401000_51.l1, (C2342241Gfb) aLambdaS28S0401000_51.l2, (List) aLambdaS28S0401000_51.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS28S0401000_51(LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapter, LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapter2, int i, LiveGoodsShelvesResponse liveGoodsShelvesResponse, C2342231Gfa c2342231Gfa, List<LiveGoodsShelvesCard> list) {
        super(0);
        this.$t = list;
        this.l3 = liveLocalLifeGoodsAdapter;
        this.i4 = liveLocalLifeGoodsAdapter2;
        this.l1 = i;
        this.l2 = liveGoodsShelvesResponse;
        this.l0 = c2342231Gfa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS28S0401000_51(com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapter, com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapter2, int i, com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse liveGoodsShelvesResponse, C2342241Gfb c2342241Gfb, List<com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard> list) {
        super(0);
        this.$t = list;
        this.l3 = liveLocalLifeGoodsAdapter;
        this.i4 = liveLocalLifeGoodsAdapter2;
        this.l1 = i;
        this.l2 = liveGoodsShelvesResponse;
        this.l0 = c2342241Gfb;
    }
}
