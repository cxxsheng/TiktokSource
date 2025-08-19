package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;

/* loaded from: classes18.dex */
public final class DeleteItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DeleteItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eEq
            public final ChannelKey d = ChannelKey.delete;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean X() {
                if (m0()) {
                    return false;
                }
                return super.X();
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean U() {
                if (!m0()) {
                    if (!(!C2272281Dq3.LIZIZ.LJIIIIZZ(C1081400e8d.LIZIZ(Z())))) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            public final boolean m0() {
                AwemeCommerceStruct commerceVideoAuthInfo;
                Aweme awemeLIZIZ = C1081400e8d.LIZIZ(Z());
                if (!C1079460e5V.LIZ(awemeLIZIZ) || !C1079460e5V.LIZIZ(awemeLIZIZ) || (commerceVideoAuthInfo = awemeLIZIZ.getCommerceVideoAuthInfo()) == null || commerceVideoAuthInfo.getAdType() != 1) {
                    return false;
                }
                return true;
            }
        };
    }

    public DeleteItem(int i) {
        super(i);
    }
}
