package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;

/* loaded from: classes18.dex */
public final class RewardItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "RewardItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0e7t
            public final ChannelKey d = ChannelKey.reward;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final void b0() {
                long jLongValue;
                String str = "";
                String string = AbstractC1088120eJT.i0(Z()).getExtras().getString(ExtraKey.enterFrom.getValue(), "");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                String aid = C1081400e8d.LIZIZ(Z()).getAid();
                if (aid != null) {
                    str = aid;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", str);
                Long l = C1081400e8d.LIZIZ(Z()).authorUserId;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", jLongValue);
                eventMapBuilderNewBuilder.appendParam("enter_from", string);
                eventMapBuilderNewBuilder.appendParam("enter_method", "click_share_button");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_zanshang_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.RewardPresenter", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.RewardPresenter", "onChannelShow", "()V", "0");
                super.b0();
            }
        };
    }

    public RewardItem(int i) {
        super(i);
    }
}
