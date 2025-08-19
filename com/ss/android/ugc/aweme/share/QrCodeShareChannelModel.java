package com.ss.android.ugc.aweme.share;

import X.C0CZB;
import X.C1085200eEl;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.qrcode.service.UgPublishShareServiceImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import java.util.LinkedHashMap;

/* loaded from: classes18.dex */
public class QrCodeShareChannelModel extends ShareChannelModel {
    public final ShareQrCodeParams u;
    public final ChannelKey v = ChannelKey.qrCode;
    public final boolean w;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.v;
    }

    @Override // X.AbstractC1069140dor
    public Class<? extends ChannelItem> LJIILIIL() {
        return QrCodeShareChannelItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJJI() {
        return new C1HEQ("default", R.drawable.__res_0x7f0830d0, R.drawable.__res_0x7f0830d0);
    }

    public C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f08592f, R.drawable.__res_0x7f08592f);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f082d37, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f082d34, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public C1085200eEl LJIJJLI() {
        UgPublishShareServiceImpl.LJFF().LIZ();
        return new C1085200eEl(R.string.__res_0x7f1172bc, "default");
    }

    public QrCodeShareChannelModel(ShareQrCodeParams shareQrCodeParams) {
        this.u = shareQrCodeParams;
        this.d = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
        this.w = true;
    }
}
