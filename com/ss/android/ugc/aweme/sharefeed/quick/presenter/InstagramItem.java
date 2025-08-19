package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.privacy.model.ActionStatus;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;

/* loaded from: classes18.dex */
public final class InstagramItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "InstagramItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eK5
            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return ChannelKey.instagram;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean U() {
                if (AbstractC1088120eJT.f0(Z()).LJI() != 1 || C20722815wF.LIZIZ.LJ(C1081400e8d.LIZIZ(Z())).LIZ != ActionStatus.NORMAL) {
                    return false;
                }
                return true;
            }
        };
    }

    public InstagramItem(int i) {
        super(i);
    }
}
