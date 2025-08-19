package com.ss.android.ugc.aweme.share.qrcode.paramsgroup;

import X.C1090390eN8;
import X.C20650815kd;
import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class ShareQrCodeParamGroup extends ShareQrCodeParams {
    public abstract int LJJI(SharePackage sharePackage);

    public abstract List<ShareQrCodeParams> LJJII();

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Map<C20650815kd, Integer> mapLJIIIIZZ;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ShareQrCodeParams shareQrCodeParamsLJJIFFI = LJJIFFI(sharePackage);
        if (shareQrCodeParamsLJJIFFI == null || (mapLJIIIIZZ = shareQrCodeParamsLJJIFFI.LJIIIIZZ(sharePackage)) == null) {
            return new LinkedHashMap();
        }
        return mapLJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public QrCodeMessage LJIIJ(SharePackage sharePackage) {
        QrCodeMessage qrCodeMessageLJIIJ;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ShareQrCodeParams shareQrCodeParamsLJJIFFI = LJJIFFI(sharePackage);
        if (shareQrCodeParamsLJJIFFI == null || (qrCodeMessageLJIIJ = shareQrCodeParamsLJJIFFI.LJIIJ(sharePackage)) == null) {
            return new QrCodeMessageV2(-1, "", 0, new HashMap(), new HashMap(), null);
        }
        return qrCodeMessageLJIIJ;
    }

    public final ShareQrCodeParams LJJIFFI(SharePackage sharePackage) {
        List<ShareQrCodeParams> listLJJII = LJJII();
        if (listLJJII != null && !listLJJII.isEmpty()) {
            return (ShareQrCodeParams) CollectionsKt___CollectionsKt.getOrNull(LJJII(), LJJI(sharePackage) % LJJII().size());
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIZ(SharePackage sharePackage, Bundle bundle) {
        Map<C20650815kd, Integer> mapLJIIIZ;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ShareQrCodeParams shareQrCodeParamsLJJIFFI = LJJIFFI(sharePackage);
        if (shareQrCodeParamsLJJIFFI == null || (mapLJIIIZ = shareQrCodeParamsLJJIFFI.LJIIIZ(sharePackage, bundle)) == null) {
            return new LinkedHashMap();
        }
        return mapLJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ShareQrCodeParams shareQrCodeParamsLJJIFFI = LJJIFFI(sharePackage);
        if (shareQrCodeParamsLJJIFFI != null) {
            return shareQrCodeParamsLJJIFFI.LJIILJJIL(config, sharePackage);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ShareQrCodeParams shareQrCodeParamsLJJIFFI = LJJIFFI(sharePackage);
        if (shareQrCodeParamsLJJIFFI != null) {
            return shareQrCodeParamsLJJIFFI.LJIILL(config, sharePackage);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJJI(SharePackage sharePackage, Bundle bundle) {
        QrCodeMessage qrCodeMessageLJIIJJI;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ShareQrCodeParams shareQrCodeParamsLJJIFFI = LJJIFFI(sharePackage);
        if (shareQrCodeParamsLJJIFFI == null || (qrCodeMessageLJIIJJI = shareQrCodeParamsLJJIFFI.LJIIJJI(sharePackage, bundle)) == null) {
            return new QrCodeMessageV2(-1, "", 0, new HashMap(), new HashMap(), null);
        }
        return qrCodeMessageLJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        QrShowInfo qrShowInfoLJIIL;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ShareQrCodeParams shareQrCodeParamsLJJIFFI = LJJIFFI(sharePackage);
        if (shareQrCodeParamsLJJIFFI == null || (qrShowInfoLJIIL = shareQrCodeParamsLJJIFFI.LJIIL(context, sharePackage)) == null) {
            return new QrShowInfo(0, null, false, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
        }
        return qrShowInfoLJIIL;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ShareQrCodeParams shareQrCodeParamsLJJIFFI = LJJIFFI(sharePackage);
        if (shareQrCodeParamsLJJIFFI != null) {
            shareQrCodeParamsLJJIFFI.LJJ(config, c1090390eN8, sharePackage);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ShareQrCodeParams shareQrCodeParamsLJJIFFI = LJJIFFI(sharePackage);
        if (shareQrCodeParamsLJJIFFI != null) {
            shareQrCodeParamsLJJIFFI.LJIJJLI(config, i, z, sharePackage);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ShareQrCodeParams shareQrCodeParamsLJJIFFI = LJJIFFI(sharePackage);
        if (shareQrCodeParamsLJJIFFI != null) {
            shareQrCodeParamsLJJIFFI.LJIL(config, i, z, sharePackage);
        }
    }
}
