package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel;

import X.AbstractC1066610dkm;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;

/* loaded from: classes20.dex */
public final class SearchAiShareQrChannelItem extends ChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchAiShareQrChannelItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new SearchAiShareQrChannelPresenter();
    }

    public SearchAiShareQrChannelItem(int i) {
        super(i);
    }
}
