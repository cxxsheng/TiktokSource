package com.ss.android.ugc.aweme.main.uiApiImpl;

import X.C2209211BRs;
import X.C2209381BSj;
import X.C2399271IpO;
import X.C858730Xfg;
import X.InterfaceC858720Xff;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.hubble.api.service.IHubbleSidebarService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.ALambdaS164S0101000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HubbleHomePageUIFrameServiceImpl extends HomePageUIFrameServiceImpl {
    @Override // com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl, com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl, com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public C858730Xfg getBuilderForFragmentInHomePageActivity() {
        float f;
        if (!NewHubbleHomePageSearchPlan.LIZ()) {
            return super.getBuilderForFragmentInHomePageActivity();
        }
        C858730Xfg c858730Xfg = new C858730Xfg();
        Context mainActivity = ActivityStack.getMainActivity();
        if (mainActivity == null) {
            mainActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        int iPx2dp = UnitUtils.px2dp(UIUtils.getScreenWidth(mainActivity));
        IPadCommonServiceDelegate.INSTANCE.LJJIJIIJI(new ALambdaS164S0101000_20(iPx2dp, c858730Xfg, 2), new ALambdaS851S0100000_20(c858730Xfg, 503));
        IHubbleSidebarService.LIZ.getClass();
        int iLIZLLL = IHubbleSidebarService.Companion.LIZ().LIZLLL();
        if (iPx2dp > 0) {
            f = iLIZLLL / (iPx2dp * 1.0f);
        } else {
            f = 0.8f;
        }
        c858730Xfg.LIZ(null, "page_feed", C2399271IpO.LIZIZ.LJIIIIZZ());
        Class<? extends CommonPageFragment> clsLJ = IHubbleSidebarService.Companion.LIZ().LJ();
        String strLIZJ = IHubbleSidebarService.Companion.LIZ().LIZJ();
        Bundle bundle = new Bundle();
        bundle.putBoolean("use_fixed_width", true);
        bundle.putInt("fixed_width_dp", iLIZLLL);
        c858730Xfg.LIZIZ(clsLJ, strLIZJ, 2, f, bundle);
        c858730Xfg.LIZJ = new InterfaceC858720Xff() { // from class: X.0Xfd
            @Override // X.InterfaceC858720Xff
            public final C858780Xfl LIZ(FragmentManager fragmentManager, int i) {
                return new C858780Xfl(fragmentManager, i);
            }
        };
        return c858730Xfg;
    }

    @Override // com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl, com.ss.android.ugc.aweme.main.homepageImpl.HomePageUIFrameServiceCommonImpl, com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService
    public void buildTetrisNodeInHomePage(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!NewHubbleHomePageSearchPlan.LIZ()) {
            super.buildTetrisNodeInHomePage(activity);
            return;
        }
        C2209381BSj c2209381BSj = C2209211BRs.LIZ(activity).g;
        IHubbleSidebarService.LIZ.getClass();
        c2209381BSj.LIZIZ(0, "page_root", IHubbleSidebarService.Companion.LIZ().LJFF(), true, false);
        c2209381BSj.LIZIZ(1, "page_root", "page_feed", true, true);
        c2209381BSj.LIZIZ(2, "page_root", IHubbleSidebarService.Companion.LIZ().LIZJ(), false, false);
    }
}
