package com.ss.android.ugc.aweme.im.share.group;

import X.C1090390eN8;
import X.C1723450uqC;
import X.C20650815kd;
import X.C20662215mT;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.group.api.model.common.GroupOwnerABConstantsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class GroupShareQrCodeParams extends ShareQrCodeParams {
    public static final GroupShareQrCodeParams INSTANCE = new GroupShareQrCodeParams();
    public static ShareQrCodeParams LIZ;
    public static String LIZIZ;

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return LJJI(sharePackage).LJIIIIZZ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return LJJI(sharePackage).LJIIJ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJI(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LJJI(sharePackage).LJIJI(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LJJI(sharePackage).LJIJJ(sharePackage);
    }

    public static ShareQrCodeParams LJJI(SharePackage sharePackage) {
        ShareQrCodeParams shareQrCodeParams;
        if (!Intrinsics.areEqual(LIZIZ, sharePackage.getIdentifier())) {
            LIZIZ = sharePackage.getIdentifier();
            if (((Boolean) GroupOwnerABConstantsKt.LIZJ(C1723450uqC.LIZ().LJII(LIZIZ), GroupOwnerABConstantsKt.LJIIJ)).booleanValue()) {
                IMModuleTag iMModuleTag = IMModuleTag.QRCODE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GroupShareQrCodeParams use old params for group: ");
                sb.append(LIZIZ);
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                shareQrCodeParams = GroupShareQrCodeParamsNew.INSTANCE;
            } else {
                IMModuleTag iMModuleTag2 = IMModuleTag.QRCODE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("GroupShareQrCodeParams use new params for group: ");
                sb2.append(LIZIZ);
                IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                shareQrCodeParams = GroupShareQrCodeParamsOld.INSTANCE;
            }
            LIZ = shareQrCodeParams;
        }
        ShareQrCodeParams shareQrCodeParams2 = LIZ;
        if (shareQrCodeParams2 == null) {
            return GroupShareQrCodeParamsOld.INSTANCE;
        }
        return shareQrCodeParams2;
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LJJI(sharePackage).LJ(sharePackage, c20662215mT);
    }

    @Override // X.C1094460eTh
    public final void LJI(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LJJI(sharePackage).LJI(sharePackage, c20662215mT);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIZ(SharePackage sharePackage, Bundle bundle) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return LJJI(sharePackage).LJIIIZ(sharePackage, bundle);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJJI(SharePackage sharePackage, Bundle bundle) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return LJJI(sharePackage).LJIIJJI(sharePackage, bundle);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return LJJI(sharePackage).LJIIL(context, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Bitmap LJIILIIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return LJJI(sharePackage).LJIILIIL(config, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return LJJI(sharePackage).LJIILJJIL(config, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return LJJI(sharePackage).LJIILL(config, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIIZILJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LJJI(sharePackage).LJIIZILJ(sharePackage, channelKey);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LJJI(sharePackage).LJIJ(sharePackage, channelKey);
    }

    @Override // X.C1094460eTh
    public final void LJII(int i, SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LJJI(sharePackage).LJII(i, sharePackage, c20662215mT);
    }

    @Override // X.C1094460eTh
    public final boolean LIZJ(Context context, SharePackage sharePackage, boolean z) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        return LJJI(sharePackage).LIZJ(context, sharePackage, z);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILLIIL(ShareQrcodeConfig config, SharePackage sharePackage, String viewType) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        return LJJI(sharePackage).LJIILLIIL(config, sharePackage, viewType);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LJJI(sharePackage).LJJ(config, c1090390eN8, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LJJI(sharePackage).LJIJJLI(config, i, z, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LJJI(sharePackage).LJIL(config, i, z, sharePackage);
    }
}
