package kotlin.jvm.internal;

import X.C1025110cfq;
import X.C986250bfA;
import X.C986370bfM;
import X.InterfaceC1024630cf4;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.backtop.backtopbutton.Direction;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedScrollForPrerenderListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FTFeedModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes17.dex */
public class ALambdaS115S0201000_23 extends Lambda implements Function0 {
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
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS115S0201000_23 aLambdaS115S0201000_23) {
        String str;
        InterfaceC1024630cf4 interfaceC1024630cf4LIZLLL = C1025110cfq.LIZLLL();
        if (interfaceC1024630cf4LIZLLL != null) {
            interfaceC1024630cf4LIZLLL.H81(aLambdaS115S0201000_23.i2, false);
        }
        FTFeedModel fTFeedModel = (FTFeedModel) aLambdaS115S0201000_23.l1;
        Aweme aweme = (Aweme) aLambdaS115S0201000_23.l0;
        if (aweme != null) {
            str = aweme.aid;
        } else {
            str = null;
        }
        fTFeedModel.LJLL(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS115S0201000_23 aLambdaS115S0201000_23) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前策略为");
        sb.append(((NearbyC2FeedScrollForPrerenderListener) aLambdaS115S0201000_23.l1).d);
        sb.append(",RecyclerView滚动方向为");
        sb.append((Direction) aLambdaS115S0201000_23.l0);
        sb.append(",RecyclerView状态为");
        sb.append(aLambdaS115S0201000_23.i2);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS115S0201000_23 aLambdaS115S0201000_23) {
        Integer numValueOf;
        RecyclerView.ViewHolder viewHolder;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取到了缓存的卡片[viewholder=");
        C986370bfM c986370bfM = ((C986250bfA) aLambdaS115S0201000_23.l1).LIZJ;
        if (c986370bfM != null && (viewHolder = c986370bfM.LIZ) != null) {
            numValueOf = Integer.valueOf(viewHolder.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("][position=");
        sb.append(aLambdaS115S0201000_23.i2);
        sb.append("[数据为");
        sb.append(((NearbyC2CardData) aLambdaS115S0201000_23.l0).hashCode());
        sb.append("]]>>>");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S0201000_23(NearbyC2FeedScrollForPrerenderListener nearbyC2FeedScrollForPrerenderListener, Direction direction, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = nearbyC2FeedScrollForPrerenderListener;
        this.l0 = direction;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S0201000_23(C986250bfA c986250bfA, int i, NearbyC2CardData nearbyC2CardData, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c986250bfA;
        this.i2 = i;
        this.l0 = nearbyC2CardData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S0201000_23(int i, FTFeedModel fTFeedModel, Aweme aweme, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l1 = fTFeedModel;
        this.l0 = aweme;
    }
}
