package com.tt.miniapp.business.component.video.fullscreen;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.tt.miniapp.business.ui.BdpTitleBarService;

/* loaded from: classes4.dex */
public final class CustomTitleBarTransaction extends FullScreenTransaction {
    public boolean originCapsuleContainerVisibility;
    public boolean originFeedbackVisibility;

    @Override // com.tt.miniapp.business.component.video.fullscreen.FullScreenTransaction
    public void enterFullScreen() {
        BdpTitleBar topTitleBar = ((BdpTitleBarService) this.mContext.getService(BdpTitleBarService.class)).getTopTitleBar();
        if (topTitleBar != null && topTitleBar.getStyle() == BdpTitleBar.Style.CUSTOM) {
            this.originCapsuleContainerVisibility = topTitleBar.getCapsuleContainerVisibility();
            this.originFeedbackVisibility = topTitleBar.getFeedbackIconVisibility();
            topTitleBar.setCapsuleContainerVisibility(false);
            topTitleBar.setFeedbackIconVisibility(false);
        }
    }

    @Override // com.tt.miniapp.business.component.video.fullscreen.FullScreenTransaction
    public void exitFullScreen() {
        BdpTitleBar topTitleBar = ((BdpTitleBarService) this.mContext.getService(BdpTitleBarService.class)).getTopTitleBar();
        if (topTitleBar != null && topTitleBar.getStyle() == BdpTitleBar.Style.CUSTOM) {
            topTitleBar.setCapsuleContainerVisibility(this.originCapsuleContainerVisibility);
            topTitleBar.setFeedbackIconVisibility(this.originFeedbackVisibility);
        }
    }

    public CustomTitleBarTransaction(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
