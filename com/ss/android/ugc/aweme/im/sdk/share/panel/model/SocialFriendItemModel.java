package com.ss.android.ugc.aweme.im.sdk.share.panel.model;

import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SocialFriendItemModel extends IMShareChannelModel {
    public final IMContact v;
    public final String w;
    public final ChannelKey x;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.x;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.panel.model.IMShareChannelModel
    public final int hashCode() {
        IMContact iMContact = this.v;
        if (iMContact != null) {
            return iMContact.hashCode();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.panel.model.IMShareChannelModel
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SocialFriendItemModel)) {
            return false;
        }
        IMContact iMContact = this.v;
        IMContact iMContact2 = ((SocialFriendItemModel) obj).v;
        if (iMContact != null) {
            return Intrinsics.areEqual(iMContact, iMContact2);
        }
        if (iMContact2 == null) {
            return true;
        }
        return false;
    }

    public SocialFriendItemModel(IMContact contact, String str) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        this.v = contact;
        this.w = str;
        this.x = ChannelKey.IMFriend;
    }
}
