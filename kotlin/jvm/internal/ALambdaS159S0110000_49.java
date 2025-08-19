package kotlin.jvm.internal;

import X.InterfaceC2180981AHd;
import X.InterfaceC2287951EaE;
import android.telecom.TelecomManager;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.component.FormatLiveComponentContentPlayerLogic;
import com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshLayout;
import com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshState;
import com.ss.android.ugc.aweme.widget.span.pager.PagerSnapAlignHelper;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListManager;
import com.ss.android.ugc.aweme.xsearch.searchlist.XSearchList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes46.dex */
public class ALambdaS159S0110000_49 extends Lambda implements Function0 {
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
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS159S0110000_49 aLambdaS159S0110000_49) {
        ((TelecomManager) aLambdaS159S0110000_49.l0).showInCallScreen(aLambdaS159S0110000_49.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS159S0110000_49 aLambdaS159S0110000_49) {
        ((FormatLiveComponentContentPlayerLogic) aLambdaS159S0110000_49.l0).setState(new ALambdaS33S0010000_23(aLambdaS159S0110000_49.z1, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS159S0110000_49 aLambdaS159S0110000_49) {
        ((FormatLiveComponentContentPlayerLogic) aLambdaS159S0110000_49.l0).setState(new ALambdaS33S0010000_23(aLambdaS159S0110000_49.z1, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS159S0110000_49 aLambdaS159S0110000_49) {
        SearchListManager searchListManager = ((XSearchList) aLambdaS159S0110000_49.l0).getSearchListManager();
        ((PagerSnapAlignHelper) searchListManager.LIZIZ().LJJIJ.getValue()).LIZIZ(aLambdaS159S0110000_49.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS159S0110000_49 aLambdaS159S0110000_49) {
        InterfaceC2180981AHd interfaceC2180981AHd;
        ((LearningRefreshLayout) aLambdaS159S0110000_49.l0).LJII(LearningRefreshState.Refreshing);
        if (aLambdaS159S0110000_49.z1 && (interfaceC2180981AHd = ((LearningRefreshLayout) aLambdaS159S0110000_49.l0).C) != null) {
            interfaceC2180981AHd.onRefresh();
        }
        InterfaceC2287951EaE interfaceC2287951EaE = ((LearningRefreshLayout) aLambdaS159S0110000_49.l0).x;
        if (interfaceC2287951EaE != null) {
            interfaceC2287951EaE.LIZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S0110000_49(FormatLiveComponentContentPlayerLogic formatLiveComponentContentPlayerLogic, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatLiveComponentContentPlayerLogic;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S0110000_49(XSearchList xSearchList, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = xSearchList;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S0110000_49(TelecomManager telecomManager, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = telecomManager;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS159S0110000_49(LearningRefreshLayout learningRefreshLayout, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = learningRefreshLayout;
        this.z1 = z;
    }
}
