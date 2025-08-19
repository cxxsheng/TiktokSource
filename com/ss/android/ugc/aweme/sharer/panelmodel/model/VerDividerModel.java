package com.ss.android.ugc.aweme.sharer.panelmodel.model;

import X.AbstractC1069140dor;
import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import com.ss.android.ugc.aweme.sharer.panelv2.base.DefaultChannelKey;

/* loaded from: classes18.dex */
public final class VerDividerModel extends AbstractC1069140dor {
    public final int j;
    public final int k;
    public final DefaultChannelKey l;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.l;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return DividerItem.class;
    }

    public VerDividerModel() {
        this(-1, -1);
    }

    public VerDividerModel(int i, int i2) {
        this.j = i;
        this.k = i2;
        this.l = DefaultChannelKey.f67default;
    }
}
