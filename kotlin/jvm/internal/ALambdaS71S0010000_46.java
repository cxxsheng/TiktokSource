package kotlin.jvm.internal;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.homepage.ui.HomePageTabUiConfigManagerInnerProxy;
import com.ss.android.ugc.aweme.innerpush.mob.InnerPushPerformanceMonitor;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes42.dex */
public class ALambdaS71S0010000_46 extends Lambda implements Function0 {
    public final int $t;
    public boolean z0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS71S0010000_46 aLambdaS71S0010000_46) {
        if (!aLambdaS71S0010000_46.z0) {
            InnerPushPerformanceMonitor.INSTANCE.reportPushUserAction("page_destroy", null);
        }
        InnerPushLog2.i(InnerPushModuleTag.DEFAULT, "dismiss window callback", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS71S0010000_46 aLambdaS71S0010000_46) {
        HomePageTabUiConfigManagerInnerProxy homePageTabUiConfigManagerInnerProxy = HomePageTabUiConfigManagerInnerProxy.LIZ;
        if (!homePageTabUiConfigManagerInnerProxy.isEnable()) {
            if (aLambdaS71S0010000_46.z0) {
                Integer num = (Integer) HomePageTabUiConfigManagerInnerProxy.LJ.getValue();
                if (num != null) {
                    num.intValue();
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.__res_0x7f060005);
                }
            } else {
                Integer num2 = (Integer) HomePageTabUiConfigManagerInnerProxy.LIZLLL.getValue();
                if (num2 != null) {
                    num2.intValue();
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.TextReverse);
                }
            }
        }
        return Integer.valueOf(HomePageTabUiConfigManagerInnerProxy.LJIILL(homePageTabUiConfigManagerInnerProxy.LJIILJJIL(aLambdaS71S0010000_46.z0, true), homePageTabUiConfigManagerInnerProxy.LJIIIIZZ(aLambdaS71S0010000_46.z0, true, null)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S0010000_46(boolean z, int i) {
        super(0);
        this.$t = i;
        this.z0 = z;
    }
}
