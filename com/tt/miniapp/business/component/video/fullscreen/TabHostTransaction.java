package com.tt.miniapp.business.component.video.fullscreen;

import android.content.res.Resources;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.page.AppbrandHomePageViewWindow;
import com.tt.miniapp.page.AppbrandViewWindowBase;

/* loaded from: classes4.dex */
public class TabHostTransaction extends FullScreenTransaction {
    public boolean mTabHostHidden;

    @Override // com.tt.miniapp.business.component.video.fullscreen.FullScreenTransaction
    public void enterFullScreen() throws Resources.NotFoundException {
        AppbrandViewWindowBase currentViewWindowBase = getCurrentViewWindowBase();
        if (!(currentViewWindowBase instanceof AppbrandHomePageViewWindow)) {
            return;
        }
        AppbrandHomePageViewWindow appbrandHomePageViewWindow = (AppbrandHomePageViewWindow) currentViewWindowBase;
        if (appbrandHomePageViewWindow.isTabMode() && appbrandHomePageViewWindow.isTabBarVisible()) {
            appbrandHomePageViewWindow.setTabBarVisibility(false, false);
            this.mTabHostHidden = true;
        }
    }

    @Override // com.tt.miniapp.business.component.video.fullscreen.FullScreenTransaction
    public void exitFullScreen() throws Resources.NotFoundException {
        if (!this.mTabHostHidden) {
            return;
        }
        this.mTabHostHidden = false;
        AppbrandViewWindowBase currentViewWindowBase = getCurrentViewWindowBase();
        if (!(currentViewWindowBase instanceof AppbrandHomePageViewWindow)) {
            return;
        }
        AppbrandHomePageViewWindow appbrandHomePageViewWindow = (AppbrandHomePageViewWindow) currentViewWindowBase;
        if (appbrandHomePageViewWindow.isTabMode() && !appbrandHomePageViewWindow.isTabBarVisible()) {
            appbrandHomePageViewWindow.setTabBarVisibility(true, false);
        }
    }

    public TabHostTransaction(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
