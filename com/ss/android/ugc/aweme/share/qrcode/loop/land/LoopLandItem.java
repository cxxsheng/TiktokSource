package com.ss.android.ugc.aweme.share.qrcode.loop.land;

import X.AbstractC1066610dkm;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;

/* loaded from: classes18.dex */
public final class LoopLandItem extends ChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LoopLandItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        CrashlyticsWrapper.log("LoopLandItem", "initPresenter");
        return new LoopLandItemPresenter();
    }

    public LoopLandItem(int i) {
        super(i);
    }
}
