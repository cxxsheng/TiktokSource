package com.tt.miniapp.titlemenu.item;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.share.ShareService;

/* loaded from: classes4.dex */
public abstract class AbsShareMenuItem extends MiniAppMenuItemAdapter<BdpAppContext> {
    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isItemVisible() {
        return isShareItemVisible(getAppContext());
    }

    public AbsShareMenuItem(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public static boolean isShareItemVisible(BdpAppContext bdpAppContext) {
        return ((ShareService) bdpAppContext.getService(ShareService.class)).showShareButton();
    }
}
