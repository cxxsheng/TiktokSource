package com.ss.android.ugc.aweme.share.qrcode.loop;

import X.AbstractC1066610dkm;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;

/* loaded from: classes18.dex */
public final class LoopItem extends ChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LoopItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        CrashlyticsWrapper.log("LoopItem", "initPresenter");
        return new LoopItemPresenter();
    }

    public LoopItem(int i) {
        super(i);
    }
}
