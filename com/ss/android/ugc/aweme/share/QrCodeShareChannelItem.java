package com.ss.android.ugc.aweme.share;

import X.AbstractC1066610dkm;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;

/* loaded from: classes18.dex */
public final class QrCodeShareChannelItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "QrCodeShareChannelItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new QrCodeChannelPresenter();
    }

    public QrCodeShareChannelItem(int i) {
        super(-1);
    }
}
