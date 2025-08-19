package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1081320e8V;
import X.C1093380eRx;
import X.C1093390eRy;
import X.C20722815wF;
import X.C21629519e6;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.ShareDependService;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPShootDuetModule extends LongPressPanelAbsModule {
    public Aweme g;
    public boolean h;
    public final LPPFeedbackAndControlSpace i = LPPFeedbackAndControlSpace.PRIORITY_DUET_VIDEO;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPShootDuetModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Aweme awemeLJJLI;
        Intrinsics.checkNotNullParameter(params, "params");
        if (C21629519e6.LJJLIIIJLLLLLLLZ(params.getAweme()) || C21629519e6.LJIILIIL(params.getAweme())) {
            return 8;
        }
        Aweme aweme = params.getAweme();
        if (aweme != null) {
            ShareDependService.LIZ.getClass();
            awemeLJJLI = C1081320e8V.LIZ().LJJLI(aweme);
        } else {
            awemeLJJLI = null;
        }
        this.g = awemeLJJLI;
        if (awemeLJJLI == null) {
            return 8;
        }
        C20722815wF c20722815wF = C20722815wF.LIZIZ;
        C1093380eRx c1093380eRx = new C1093380eRx(awemeLJJLI, "长按面板");
        c1093380eRx.LIZLLL = false;
        this.h = c20722815wF.LJIIIIZZ(new C1093390eRy(c1093380eRx));
        if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isFixVideoDuetEntrance() && !this.h) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.e2("合拍");
        longPressPanelCommonItemViewLIZ.H1();
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082c34, false);
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isFixVideoDuetEntrance() && !this.h) {
            longPressPanelCommonItemViewLIZ.setAlpha(0.5f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(longPressPanelCommonItemViewLIZ, new ACListenerS40S0100000_2(context, 2078));
            return longPressPanelCommonItemViewLIZ;
        }
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 450));
        return longPressPanelCommonItemViewLIZ;
    }
}
