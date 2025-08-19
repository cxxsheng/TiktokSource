package com.ss.android.ugc.aweme.feed.recommend.sharefeed;

import X.AbstractC1066610dkm;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;

/* loaded from: classes24.dex */
public final class FamiliarRecommendItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FamiliarRecommendItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new FamiliarRecommendPresenter();
    }

    public FamiliarRecommendItem(int i) {
        super(i);
    }
}
