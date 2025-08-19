package com.ss.android.ugc.aweme.share.commentpanel;

import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;

/* loaded from: classes18.dex */
public final class CommentWechatMomentChannelModel extends OutSideModel {
    public final ChannelKey k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final int f12330m;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.k;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return CommentLongPressOutSideItem.class;
    }

    @Override // com.ss.android.ugc.aweme.share.commentpanel.OutSideModel
    public final int LJIILL() {
        return this.f12330m;
    }

    @Override // com.ss.android.ugc.aweme.share.commentpanel.OutSideModel
    public final String LJIILLIIL() {
        return this.l;
    }

    public CommentWechatMomentChannelModel() {
        super(new WechatMomentChannel());
        this.k = ChannelKey.weixin_moments;
        this.l = "微信朋友圈";
        this.f12330m = R.drawable.__res_0x7f08599d;
    }
}
