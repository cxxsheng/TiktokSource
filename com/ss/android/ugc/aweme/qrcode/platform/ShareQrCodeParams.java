package com.ss.android.ugc.aweme.qrcode.platform;

import X.C1090390eN8;
import X.C1094460eTh;
import X.C20650815kd;
import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ttm.player.MediaPlayer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class ShareQrCodeParams extends C1094460eTh {
    public abstract QrCodeMessage LJIIJ(SharePackage sharePackage);

    public Bitmap LJIILIIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return null;
    }

    public abstract ViewGroup LJIILJJIL(ShareQrcodeConfig shareQrcodeConfig, SharePackage sharePackage);

    public abstract ViewGroup LJIILL(ShareQrcodeConfig shareQrcodeConfig, SharePackage sharePackage);

    public void LJIIZILJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    public void LJIJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    public void LJIJI(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    public void LJIJJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    public abstract void LJIJJLI(ShareQrcodeConfig shareQrcodeConfig, int i, boolean z, SharePackage sharePackage);

    public abstract void LJIL(ShareQrcodeConfig shareQrcodeConfig, int i, boolean z, SharePackage sharePackage);

    public abstract void LJJ(ShareQrcodeConfig shareQrcodeConfig, C1090390eN8 c1090390eN8, SharePackage sharePackage);

    public Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new LinkedHashMap();
    }

    public Map<C20650815kd, Integer> LJIIIZ(SharePackage sharePackage, Bundle bundle) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return LJIIIIZZ(sharePackage);
    }

    public QrCodeMessage LJIIJJI(SharePackage sharePackage, Bundle bundle) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return LJIIJ(sharePackage);
    }

    public QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new QrShowInfo(0, null, false, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public ViewGroup LJIILLIIL(ShareQrcodeConfig config, SharePackage sharePackage, String viewType) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        return LJIILL(config, sharePackage);
    }
}
