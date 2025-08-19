package com.ss.android.ugc.aweme.main;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout;
import com.ss.android.ugc.aweme.homepage.tab.top.shadow.TopShadowViewProxy;
import com.ss.android.ugc.aweme.homepage.ui.titlebar.MainTitleBar;

/* loaded from: classes42.dex */
public class MainFragment_ViewBinding implements Unbinder {
    public MainFragment LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        MainFragment mainFragment = this.LIZ;
        if (mainFragment != null) {
            this.LIZ = null;
            mainFragment.d = null;
            mainFragment.e = null;
            mainFragment.f = null;
            mainFragment.g = null;
            mainFragment.h = null;
            mainFragment.j = null;
            mainFragment.k = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public MainFragment_ViewBinding(MainFragment mainFragment, View view) {
        this.LIZ = mainFragment;
        mainFragment.d = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.i52, "field 'mFlRootLayout'", FrameLayout.class);
        Utils.findRequiredViewAsType(view, R.id.ywf, "field 'mSwipeRefreshLayoutWhenStoryOpen'", SwipeRefreshLayout.class);
        mainFragment.e = (FlippableViewPager) Utils.findRequiredViewAsType(view, R.id.viewpager, "field 'mViewPager'", FlippableViewPager.class);
        mainFragment.f = Utils.findRequiredView(view, R.id.status_bar, "field 'mStatusBarView'");
        mainFragment.g = (VisibilityControlledFrameLayout) Utils.findRequiredViewAsType(view, R.id._2au_res_0x7f0ab82b, "field 'mTitleBarContainer'", VisibilityControlledFrameLayout.class);
        mainFragment.h = (TopShadowViewProxy) Utils.findRequiredViewAsType(view, R.id._0qb_res_0x7f0aadf7, "field 'mTitleShadow'", TopShadowViewProxy.class);
        mainFragment.j = (MainTitleBar) Utils.findRequiredViewAsType(view, R.id.etj, "field 'mCommonTitleBar'", MainTitleBar.class);
        mainFragment.k = (ViewGroup) Utils.findRequiredViewAsType(view, R.id._0y6_res_0x7f0aaf6e, "field 'mTopLeftEntrance'", ViewGroup.class);
        mainFragment.l = Utils.findRequiredView(view, R.id.i1f, "field 'mLoadingViewContainer'");
        Utils.findRequiredViewAsType(view, R.id.pxs, "field 'doubleBall'", DoubleColorBallAnimationView.class);
    }
}
