package kotlin.jvm.internal;

import X.C1010503qW;
import X.C1030803tn;
import X.C1034103uK;
import X.InterfaceC1033303uC;
import X.InterfaceC1107500eoj;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateHandler;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateManager;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessUIProxy;
import com.ss.android.ugc.campaign.coin.newpendant.MutliScenceManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes12.dex */
public class ALambdaS72S0210000_1 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS72S0210000_1 aLambdaS72S0210000_1) {
        BusinessStateManager businessStateManager = ((BusinessStateHandler) aLambdaS72S0210000_1.l1).a;
        InterfaceC1033303uC currentOwner = (InterfaceC1033303uC) aLambdaS72S0210000_1.l0;
        boolean z = aLambdaS72S0210000_1.z2;
        businessStateManager.getClass();
        Intrinsics.checkNotNullParameter(currentOwner, "currentOwner");
        Iterator<CoinPendantView> it = businessStateManager.LIZJ().iterator();
        while (it.hasNext()) {
            CoinPendantView pendantView = it.next();
            businessStateManager.LIZLLL().getClass();
            Intrinsics.checkNotNullParameter(pendantView, "pendantView");
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleCurBusinessCoinExpandChange curOwner:");
            sb.append(currentOwner);
            sb.append(" expand:");
            sb.append(z);
            campaignLogger.i("BusinessUIProxy", StringBuilderCache.release(sb));
            C1030803tn c1030803tn = new C1030803tn(3);
            View viewLJ = BusinessUIProxy.LJ(pendantView, BusinessUIProxy.LJIIIIZZ(currentOwner));
            View viewLJII = BusinessUIProxy.LJII(pendantView, BusinessUIProxy.LJIIJJI(currentOwner));
            View viewLJI = BusinessUIProxy.LJI(pendantView, BusinessUIProxy.LJIIIZ(currentOwner));
            C1034103uK c1034103uKLJIL = pendantView.LJIL();
            if (z) {
                C1010503qW.LIZIZ(pendantView);
                if (viewLJ == null) {
                    viewLJ = BusinessUIProxy.LIZ(currentOwner, pendantView);
                }
                if (viewLJII == null) {
                    viewLJII = BusinessUIProxy.LIZJ(currentOwner, pendantView);
                }
                if (viewLJI == null) {
                    viewLJI = BusinessUIProxy.LIZIZ(currentOwner, pendantView);
                }
                currentOwner.LJIIIIZZ().LIZ(viewLJ, viewLJII, viewLJI, c1030803tn, c1034103uKLJIL);
            } else {
                currentOwner.LJIIIIZZ().LIZIZ(viewLJ, viewLJII, viewLJI, c1030803tn, c1034103uKLJIL);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS72S0210000_1 r11) {
        /*
            Method dump skipped, instructions count: 849
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS72S0210000_1.invoke$1(kotlin.jvm.internal.ALambdaS72S0210000_1):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S0210000_1(BusinessStateHandler businessStateHandler, InterfaceC1033303uC interfaceC1033303uC, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = businessStateHandler;
        this.l0 = interfaceC1033303uC;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S0210000_1(MutliScenceManager mutliScenceManager, boolean z, InterfaceC1107500eoj interfaceC1107500eoj, int i) {
        super(0);
        this.$t = i;
        this.l1 = mutliScenceManager;
        this.z2 = z;
        this.l0 = interfaceC1107500eoj;
    }
}
