package com.ss.android.ugc.aweme.face2face.v2.share_panel;

import X.AbstractC1066610dkm;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;

/* loaded from: classes24.dex */
public final class F2fSharePanelChannelItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "F2fSharePanelChannelItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new F2fSharePanelChannelPresenter();
    }

    public F2fSharePanelChannelItem(int i) {
        super(i);
    }
}
