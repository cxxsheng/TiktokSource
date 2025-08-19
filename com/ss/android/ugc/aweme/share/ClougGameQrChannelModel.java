package com.ss.android.ugc.aweme.share;

import X.C1085200eEl;
import X.C1HEQ;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;

/* loaded from: classes18.dex */
public final class ClougGameQrChannelModel extends QrCodeShareChannelModel {
    @Override // com.ss.android.ugc.aweme.share.QrCodeShareChannelModel, com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl("分享二维码", "default");
    }

    @Override // com.ss.android.ugc.aweme.share.QrCodeShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        Bundle extras;
        SharePackage sharePackageLJJ = LJJ();
        if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null && extras.getBoolean(ExtraKey.isLandscapeFirst.getValue(), false)) {
            return new C1HEQ("default", R.drawable.__res_0x7f0859bc, R.drawable.__res_0x7f0859bc);
        }
        return super.getIcon();
    }

    public ClougGameQrChannelModel(ShareQrCodeParams shareQrCodeParams) {
        super(shareQrCodeParams);
    }
}
