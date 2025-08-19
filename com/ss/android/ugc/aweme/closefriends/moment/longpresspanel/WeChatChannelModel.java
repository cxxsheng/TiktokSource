package com.ss.android.ugc.aweme.closefriends.moment.longpresspanel;

import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;

/* loaded from: classes18.dex */
public final class WeChatChannelModel extends OutSideModel {
    public final ChannelKey k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final int f8922m;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment.longpresspanel.OutSideModel, X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return LongPressOutSideItem.class;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment.longpresspanel.OutSideModel
    public final int LJIILL() {
        return this.f8922m;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment.longpresspanel.OutSideModel
    public final String LJIILLIIL() {
        return this.l;
    }

    public WeChatChannelModel() {
        super(new WechatChannel());
        this.k = ChannelKey.weixin;
        this.l = "微信";
        this.f8922m = R.drawable.__res_0x7f0859ef;
    }
}
