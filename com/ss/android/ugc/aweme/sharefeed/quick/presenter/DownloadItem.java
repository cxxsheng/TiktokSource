package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.privacy.model.ActionStatus;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;

/* loaded from: classes18.dex */
public final class DownloadItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DownloadItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eKG
            public final ChannelKey d = ChannelKey.download;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean U() {
                if (C20722815wF.LIZIZ.LJ(C1081400e8d.LIZIZ(Z())).LIZ == ActionStatus.NORMAL) {
                    return true;
                }
                return false;
            }
        };
    }

    public DownloadItem(int i) {
        super(i);
    }
}
