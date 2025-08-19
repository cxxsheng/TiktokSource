package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.downgradeimpl.GoldLikeInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;

/* loaded from: classes24.dex */
public final class GoldLikeShareItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "GoldLikeShareItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0mAj
            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return ChannelKey.goldLike;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final void b0() {
                Aweme awemeLIZIZ = C1081400e8d.LIZIZ(Z());
                IGoldLikeInteraction iGoldLikeInteractionLIZ = GoldLikeInteractionDowngradeImpl.LIZ();
                if (iGoldLikeInteractionLIZ != null) {
                    iGoldLikeInteractionLIZ.goldCoinsLikeShowEvent(awemeLIZIZ.getAuthorUid(), awemeLIZIZ, "share_borad");
                }
            }
        };
    }

    public GoldLikeShareItem(int i) {
        super(i);
    }
}
