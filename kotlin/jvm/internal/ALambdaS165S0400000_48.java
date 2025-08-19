package kotlin.jvm.internal;

import android.app.Activity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.coverchoose.CoverChooseConfig;
import com.ss.android.ugc.aweme.services.coverchoose.ICoverChooseService;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveGeneralAtTransmit;
import com.ss.android.ugc.aweme.videoanalyzeentrance.eventmanager.chapter.coveredit.CoverEditJsManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes44.dex */
public class ALambdaS165S0400000_48 extends Lambda implements Function0 {
    public final int $t;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS165S0400000_48 aLambdaS165S0400000_48) {
        super/*X.1Civ*/.LJ((BaseNotice) aLambdaS165S0400000_48.l1, (Activity) aLambdaS165S0400000_48.l0, (INoticeMobParams) aLambdaS165S0400000_48.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS165S0400000_48 aLambdaS165S0400000_48) {
        super/*X.1Civ*/.LJI((BaseNotice) aLambdaS165S0400000_48.l1, (Activity) aLambdaS165S0400000_48.l0, (INoticeMobParams) aLambdaS165S0400000_48.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS165S0400000_48 aLambdaS165S0400000_48) {
        ((ICoverChooseService) aLambdaS165S0400000_48.l2).toOptimizeCover(((CoverEditJsManager) aLambdaS165S0400000_48.l3).LIZIZ, (Aweme) aLambdaS165S0400000_48.l0, (CoverChooseConfig) aLambdaS165S0400000_48.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S0400000_48(InteractiveGeneralAtTransmit interactiveGeneralAtTransmit, BaseNotice baseNotice, Activity activity, INoticeMobParams iNoticeMobParams, int i) {
        super(0);
        this.$t = i;
        this.l3 = interactiveGeneralAtTransmit;
        this.l1 = baseNotice;
        this.l0 = activity;
        this.l2 = iNoticeMobParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS165S0400000_48(ICoverChooseService iCoverChooseService, CoverEditJsManager coverEditJsManager, Aweme aweme, CoverChooseConfig coverChooseConfig, int i) {
        super(0);
        this.$t = i;
        this.l2 = iCoverChooseService;
        this.l3 = coverEditJsManager;
        this.l0 = aweme;
        this.l1 = coverChooseConfig;
    }
}
