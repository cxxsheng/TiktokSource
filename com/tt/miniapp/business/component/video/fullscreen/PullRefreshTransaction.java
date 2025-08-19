package com.tt.miniapp.business.component.video.fullscreen;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.page.AppbrandSinglePage;

/* loaded from: classes4.dex */
public final class PullRefreshTransaction extends FullScreenTransaction {
    public boolean mDisablePullToRefresh;

    @Override // com.tt.miniapp.business.component.video.fullscreen.FullScreenTransaction
    public void enterFullScreen() {
        AppbrandSinglePage currentPage = getCurrentPage();
        if (currentPage != null && currentPage.isPullDownRefreshEnabled()) {
            currentPage.setDisableRefresh(true);
            this.mDisablePullToRefresh = true;
        }
    }

    @Override // com.tt.miniapp.business.component.video.fullscreen.FullScreenTransaction
    public void exitFullScreen() {
        AppbrandSinglePage currentPage;
        if (this.mDisablePullToRefresh && (currentPage = getCurrentPage()) != null) {
            currentPage.setDisableRefresh(false);
            this.mDisablePullToRefresh = false;
        }
    }

    public PullRefreshTransaction(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
