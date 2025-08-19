package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.ugc.aweme.MusicEditButton;

/* loaded from: classes18.dex */
public final class EditMusicItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "EditMusicItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eN5
            public final ChannelKey d = ChannelKey.editMusic;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean U() {
                MusicEditButton musicEditButton;
                if (!C763740Tqr.LIZ()) {
                    return false;
                }
                if (!C1347480l3n.LJFF(C1081400e8d.LIZIZ(Z())) && ((musicEditButton = C1081400e8d.LIZIZ(Z()).musicEditButton) == null || !musicEditButton.inMusicEditExpire)) {
                    return false;
                }
                return true;
            }
        };
    }

    public EditMusicItem(int i) {
        super(i);
    }
}
