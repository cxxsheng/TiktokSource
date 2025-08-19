package com.ss.android.ugc.aweme.closefriends.moment.longpresspanel;

import X.AbstractC1069140dor;
import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressIMItemModel extends AbstractC1069140dor {
    public final IMContact j;
    public final ChannelKey k;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.k;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return LongPressIMItem.class;
    }

    public LongPressIMItemModel(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        this.j = contact;
        this.k = ChannelKey.IMFriend;
    }
}
