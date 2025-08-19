package com.ss.android.ugc.aweme.closefriends.moment.longpresspanel;

import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;

/* loaded from: classes18.dex */
public final class WechatMomentChannelModel extends OutSideModel {
    public final ChannelKey k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final int f8923m;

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
        return this.f8923m;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment.longpresspanel.OutSideModel
    public final String LJIILLIIL() {
        return this.l;
    }

    public WechatMomentChannelModel() {
        super(new WechatMomentChannel());
        this.k = ChannelKey.weixin_moments;
        this.l = "朋友圈";
        this.f8923m = R.drawable.__res_0x7f0859f2;
    }
}
