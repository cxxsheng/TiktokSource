package com.ss.android.ugc.aweme.im.share.group;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CreateGroupShareQrCodeParamsStyle3 extends CreateGroupShareQrCodeParamsStyle2 {
    @Override // com.ss.android.ugc.aweme.im.share.group.CreateGroupShareQrCodeParamsStyle2, com.ss.android.ugc.aweme.im.share.group.CreateGroupShareQrCodeParamsBase
    public final int LJJI() {
        return 67;
    }

    @Override // com.ss.android.ugc.aweme.im.share.group.CreateGroupShareQrCodeParamsStyle2
    public final int LJJII() {
        return R.layout.__res_0x7f0d175c;
    }

    @Override // com.ss.android.ugc.aweme.im.share.group.CreateGroupShareQrCodeParamsStyle2
    public final int LJJIII() {
        return R.layout.__res_0x7f0d175f;
    }

    @Override // com.ss.android.ugc.aweme.im.share.group.CreateGroupShareQrCodeParamsStyle2, com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ViewGroup viewGroupLJIILJJIL = super.LJIILJJIL(config, sharePackage);
        if (viewGroupLJIILJJIL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLJIILJJIL, R.id.pb8).setBackgroundResource(R.drawable.im_create_group_share_qrcode_save_bg);
            return viewGroupLJIILJJIL;
        }
        return null;
    }
}
