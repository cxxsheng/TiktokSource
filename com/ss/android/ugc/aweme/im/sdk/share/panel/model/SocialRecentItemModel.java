package com.ss.android.ugc.aweme.im.sdk.share.panel.model;

import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SocialRecentItemModel extends IMShareChannelModel {
    public final List<IMContact> v;
    public final ChannelKey w;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.w;
    }

    public SocialRecentItemModel(List<IMContact> contacts) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        this.v = contacts;
        this.w = ChannelKey.IMRecentFriend;
    }
}
