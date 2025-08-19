package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;

/* loaded from: classes18.dex */
public final class FansManagerItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FansManagerItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eG4
            public final ChannelKey d = ChannelKey.fansTools;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final void b0() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                eventMapBuilderNewBuilder.appendParam("enter_method", "share_button");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_fanstong_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.FansManagerPresenter", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.FansManagerPresenter", "onChannelShow", "()V", "0");
            }
        };
    }

    public FansManagerItem(int i) {
        super(i);
    }
}
