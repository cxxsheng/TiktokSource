package com.ss.android.ugc.aweme.share.commentpanel;

import X.C817760Vvn;
import X.InterfaceC1081140e8D;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.improve.channel.CopyLinkChannelV2;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CopyChannelModel extends OutSideModel {
    public final ChannelKey k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final int f12332m;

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
        return this.f12332m;
    }

    @Override // com.ss.android.ugc.aweme.share.commentpanel.OutSideModel
    public final String LJIILLIIL() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.share.commentpanel.OutSideModel, X.AbstractC1069140dor
    public final boolean LJI() {
        return ABManager.getInstance().getBooleanValue(true, "im_share_copy_panel_enable_copy_link_btn", 31744, true);
    }

    public CopyChannelModel() {
        super(new CopyLinkChannelV2());
        this.k = ChannelKey.copyLink;
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11804e);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        this.l = strLJFF;
        this.f12332m = R.drawable.__res_0x7f0859a2;
    }
}
