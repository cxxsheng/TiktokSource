package com.ss.android.ugc.aweme.share;

import X.AbstractC1066610dkm;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;

/* loaded from: classes24.dex */
public final class OutsideShareChannelItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "OutsideShareChannelItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new OutsideChannelPresenter();
    }

    public OutsideShareChannelItem(int i) {
        super(-1);
    }
}
