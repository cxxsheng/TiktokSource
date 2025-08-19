package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.quick.presenter.RedPacketModel;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import java.util.List;

/* loaded from: classes18.dex */
public final class RedPacketItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "RedPacketItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eG9
            public final ChannelKey d = ChannelKey.redPacket;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final void b0() {
                List<? extends InterfaceC1082590eAY> list = RedPacketModel.w;
                TrackerAttributionWrapper.mobClickHelperOnEventV3("selfvideo_page_more_redpacket_show", C1AZ3.LIZ(C1081400e8d.LIZIZ(Z()), AbstractC1088120eJT.i0(Z())).builder(), "com.ss.android.ugc.aweme.sharefeed.quick.presenter.RedPacketPresenter", "com.ss.android.ugc.aweme.sharefeed.quick.presenter.RedPacketPresenter", "onChannelShow", "()V", "0");
            }
        };
    }

    public RedPacketItem(int i) {
        super(i);
    }
}
