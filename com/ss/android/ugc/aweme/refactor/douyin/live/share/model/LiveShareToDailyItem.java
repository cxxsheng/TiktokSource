package com.ss.android.ugc.aweme.refactor.douyin.live.share.model;

import X.AbstractC1066610dkm;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;

/* loaded from: classes24.dex */
public final class LiveShareToDailyItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LiveShareToDailyItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new LiveShareToDailyPresenter();
    }

    public LiveShareToDailyItem(int i) {
        super(i);
    }
}
