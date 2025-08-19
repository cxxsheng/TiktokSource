package com.tt.miniapp.business.component.video.fullscreen;

import android.view.View;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.page.AppbrandSinglePage;

/* loaded from: classes4.dex */
public class NavigationBarTransaction extends FullScreenTransaction {
    public boolean mNavigationBarHidden;

    private View getFloatingCapsuleView() {
        AppbrandSinglePage currentPage = getCurrentPage();
        if (currentPage == null) {
            return null;
        }
        return currentPage.getTitleBar().getFloatingCapsuleView();
    }

    private View getNavigationBar() {
        AppbrandSinglePage currentPage = getCurrentPage();
        if (currentPage == null) {
            return null;
        }
        return currentPage.getTitleBar().getRootView();
    }

    @Override // com.tt.miniapp.business.component.video.fullscreen.FullScreenTransaction
    public void enterFullScreen() {
        View navigationBar = getNavigationBar();
        if (navigationBar != null && navigationBar.getVisibility() == 0) {
            this.mNavigationBarHidden = true;
            navigationBar.setVisibility(8);
            View floatingCapsuleView = getFloatingCapsuleView();
            if (floatingCapsuleView != null) {
                floatingCapsuleView.setVisibility(8);
            }
        }
    }

    @Override // com.tt.miniapp.business.component.video.fullscreen.FullScreenTransaction
    public void exitFullScreen() {
        View navigationBar;
        if (!this.mNavigationBarHidden || (navigationBar = getNavigationBar()) == null) {
            return;
        }
        navigationBar.setVisibility(0);
        this.mNavigationBarHidden = false;
        View floatingCapsuleView = getFloatingCapsuleView();
        if (floatingCapsuleView != null) {
            floatingCapsuleView.setVisibility(0);
        }
    }

    public NavigationBarTransaction(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
