package com.tt.miniapp.business.component.video.fullscreen;

import android.view.View;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.page.MiniAppViewService;

/* loaded from: classes4.dex */
public class AnchorTransaction extends FullScreenTransaction {
    public boolean mAnchorButtonHidden;

    private View getAnchorButton() {
        return ((MiniAppViewService) this.mContext.getService(MiniAppViewService.class)).getAnchorView();
    }

    @Override // com.tt.miniapp.business.component.video.fullscreen.FullScreenTransaction
    public void enterFullScreen() {
        View anchorButton = getAnchorButton();
        if (anchorButton != null && anchorButton.getVisibility() == 0) {
            anchorButton.setVisibility(4);
            this.mAnchorButtonHidden = true;
        }
    }

    @Override // com.tt.miniapp.business.component.video.fullscreen.FullScreenTransaction
    public void exitFullScreen() {
        View anchorButton;
        if (!this.mAnchorButtonHidden || (anchorButton = getAnchorButton()) == null) {
            return;
        }
        anchorButton.setVisibility(0);
        this.mAnchorButtonHidden = false;
    }

    public AnchorTransaction(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
