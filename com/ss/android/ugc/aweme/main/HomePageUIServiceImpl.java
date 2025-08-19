package com.ss.android.ugc.aweme.main;

import X.C2248551Css;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl;
import com.ss.android.ugc.aweme.services.IHomePageUIService;
import com.ss.android.ugc.aweme.tools.external.publish.ToolsPublishServiceImpl;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomePageUIServiceImpl implements IHomePageUIService {
    public static volatile HomePageUIServiceImpl LIZ;

    public static HomePageUIServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (HomePageUIServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomePageUIServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IHomePageUIService
    public final int getCommonTitleBarRedId() {
        return R.id.etj;
    }

    @Override // com.ss.android.ugc.aweme.services.IHomePageUIService
    public final int getGlobalCommentContainerId() {
        return R.id.j23;
    }

    @Override // com.ss.android.ugc.aweme.services.IHomePageUIService
    public final int getTitleBarContainerResId() {
        return R.id._2au_res_0x7f0ab82b;
    }

    @Override // com.ss.android.ugc.aweme.services.IHomePageUIService
    public final int getTitleShadowRedId() {
        return R.id._0qb_res_0x7f0aadf7;
    }

    @Override // com.ss.android.ugc.aweme.services.IHomePageUIService
    public final int getTopLeftEntranceResId() {
        return R.id._0y6_res_0x7f0aaf6e;
    }

    @Override // com.ss.android.ugc.aweme.services.IHomePageUIService
    public final int getBottomTabDividerResId() {
        if (C2248551Css.LIZIZ.LJ()) {
            return -1;
        }
        return R.id.b_e_res_0x7f0a12fd;
    }

    @Override // com.ss.android.ugc.aweme.services.IHomePageUIService
    public final void hidePublishView(FragmentActivity fragmentActivity) {
        ToolsPublishServiceImpl.LIZIZ().hidePublishView(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.services.IHomePageUIService
    public final void tryShowPublishView(FragmentActivity fragmentActivity) {
        ToolsPublishServiceImpl.LIZIZ().tryShowPublishView(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.services.IHomePageUIService
    public final void addRootFragment(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        HomePageDiffAbilityDefaultImpl.LJJIJIIJIL().LJIIIIZZ(activity, new ALambdaS875S0100000_44(activity, 426));
    }
}
