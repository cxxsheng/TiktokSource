package com.ss.android.ugc.aweme.sharefeed.dialog.explore;

import X.C1HEQ;
import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;

/* loaded from: classes18.dex */
public final class VerDividerModel extends ShareChannelModel {
    public final int u;
    public final int v;
    public final ChannelKey w;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.w;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return DividerItem.class;
    }

    public VerDividerModel() {
        this(-1, -1);
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("", -1, -1);
    }

    public VerDividerModel(int i, int i2) {
        this.u = i;
        this.v = i2;
        this.w = ChannelKey.f66default;
    }
}
