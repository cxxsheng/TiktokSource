package com.tt.miniapp.business.component.video.fullscreen;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.page.AppbrandSinglePage;

/* loaded from: classes4.dex */
public class BottomBarTransaction extends FullScreenTransaction {
    public boolean mBottomHidden;

    @Override // com.tt.miniapp.business.component.video.fullscreen.FullScreenTransaction
    public void enterFullScreen() {
        AppbrandSinglePage currentPage = getCurrentPage();
        if (currentPage == null || currentPage.isBottomBarHidden()) {
            return;
        }
        currentPage.hideBottomBar();
        this.mBottomHidden = true;
    }

    @Override // com.tt.miniapp.business.component.video.fullscreen.FullScreenTransaction
    public void exitFullScreen() {
        if (!this.mBottomHidden) {
            return;
        }
        this.mBottomHidden = false;
        AppbrandSinglePage currentPage = getCurrentPage();
        if (currentPage == null || currentPage.isBottomBarShown()) {
            return;
        }
        currentPage.showBottomBar();
    }

    public BottomBarTransaction(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
