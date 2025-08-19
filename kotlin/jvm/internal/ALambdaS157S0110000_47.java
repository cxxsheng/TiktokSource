package kotlin.jvm.internal;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.tt.miniapp.ad.model.AbsFlowAdResult;
import com.tt.miniapp.ad.model.FlowAdViewState;
import com.tt.miniapp.component.awemeuser.AwemeUserCardView;
import com.tt.miniapphost.ad.flow.domain.model.FlowAdResult;
import com.tt.miniapphost.ad.flow.ui.FlowAdContainer;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes43.dex */
public class ALambdaS157S0110000_47 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS157S0110000_47 aLambdaS157S0110000_47) {
        if (aLambdaS157S0110000_47.z1 != ((AwemeUserCardView) aLambdaS157S0110000_47.l0).getHasFollowed()) {
            if (aLambdaS157S0110000_47.z1) {
                ((AwemeUserCardView) aLambdaS157S0110000_47.l0).onFollowSucceed(0);
            } else {
                ((AwemeUserCardView) aLambdaS157S0110000_47.l0).onUnfollowSucceed();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS157S0110000_47 aLambdaS157S0110000_47) {
        AbsFlowAdResult.Source source;
        boolean z;
        if (aLambdaS157S0110000_47.z1 && ((FlowAdContainer) aLambdaS157S0110000_47.l0).shouldSendRebound && CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"scrollView", "swiper"}).contains(((FlowAdContainer) aLambdaS157S0110000_47.l0).getScrollContainerType())) {
            FlowAdContainer flowAdContainer = (FlowAdContainer) aLambdaS157S0110000_47.l0;
            FlowAdViewState flowAdViewState = FlowAdViewState.ReboundBlock;
            FlowAdResult flowAdResult = flowAdContainer.adView;
            if (flowAdResult != null) {
                source = flowAdResult.getSource();
            } else {
                source = null;
            }
            if (source == AbsFlowAdResult.Source.PRELOAD) {
                z = true;
            } else {
                z = false;
            }
            flowAdContainer.onFlowAdViewChange(flowAdViewState, z);
            BdpLogger.i("FlowAdComponent", "rebound block sent");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S0110000_47(boolean z, FlowAdContainer flowAdContainer, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = flowAdContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS157S0110000_47(boolean z, AwemeUserCardView awemeUserCardView, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = awemeUserCardView;
    }
}
