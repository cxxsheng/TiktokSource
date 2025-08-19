package kotlin.jvm.internal;

import android.view.View;
import com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchVideoExperienceUIHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes12.dex */
public class ALambdaS5S0410000_1 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0410000_1 aLambdaS5S0410000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        ((FirstCycleVideoExperienceUIHandler) aLambdaS5S0410000_1.l3).LJIIIZ((PendantCapsuleView) aLambdaS5S0410000_1.l0, aLambdaS5S0410000_1.z4, (CoinPendantConf) aLambdaS5S0410000_1.l2);
        FirstCycleVideoExperienceUIHandler firstCycleVideoExperienceUIHandler = (FirstCycleVideoExperienceUIHandler) aLambdaS5S0410000_1.l3;
        CoinPendantConf coinPendantConf = (CoinPendantConf) aLambdaS5S0410000_1.l2;
        View view = (View) aLambdaS5S0410000_1.l1;
        firstCycleVideoExperienceUIHandler.getClass();
        FirstCycleVideoExperienceUIHandler.LJIILIIL(view, coinPendantConf);
        ((FirstCycleVideoExperienceUIHandler) aLambdaS5S0410000_1.l3).LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0410000_1 aLambdaS5S0410000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        ((WatchVideoExperienceUIHandler) aLambdaS5S0410000_1.l3).LJIIIZ((PendantCapsuleView) aLambdaS5S0410000_1.l0, aLambdaS5S0410000_1.z4, (CoinPendantConf) aLambdaS5S0410000_1.l2);
        ((WatchVideoExperienceUIHandler) aLambdaS5S0410000_1.l3).LJIIL((View) aLambdaS5S0410000_1.l1);
        ((WatchVideoExperienceUIHandler) aLambdaS5S0410000_1.l3).LJ(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0410000_1(WatchVideoExperienceUIHandler watchVideoExperienceUIHandler, PendantCapsuleView pendantCapsuleView, boolean z, CoinPendantConf coinPendantConf, View view, int i) {
        super(1);
        this.$t = i;
        this.l3 = watchVideoExperienceUIHandler;
        this.l0 = pendantCapsuleView;
        this.z4 = z;
        this.l2 = coinPendantConf;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0410000_1(FirstCycleVideoExperienceUIHandler firstCycleVideoExperienceUIHandler, PendantCapsuleView pendantCapsuleView, boolean z, CoinPendantConf coinPendantConf, View view, int i) {
        super(1);
        this.$t = i;
        this.l3 = firstCycleVideoExperienceUIHandler;
        this.l0 = pendantCapsuleView;
        this.z4 = z;
        this.l2 = coinPendantConf;
        this.l1 = view;
    }
}
