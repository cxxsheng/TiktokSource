package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;

/* loaded from: classes18.dex */
public final class WallPaperItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "WallPaperItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eEB
            public final ChannelKey d = ChannelKey.liveWallPaper;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean U() {
                Aweme awemeLIZIZ = C1081400e8d.LIZIZ(Z());
                if (awemeLIZIZ.getDownloadStatus() != 0 || awemeLIZIZ.getDownloadStatus() == 1 || !awemeLIZIZ.getAwemeControl().canShare()) {
                    return false;
                }
                return true;
            }
        };
    }

    public WallPaperItem(int i) {
        super(i);
    }
}
