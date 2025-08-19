package com.ss.android.ugc.aweme.live.hostbusiness;

import X.C1090390eN8;
import X.C14NO;
import X.InterfaceC1618840s7T;
import X.InterfaceC1618870s7W;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SinglePicQrCodeShareParams extends ShareQrCodeParams {
    public static final SinglePicQrCodeShareParams INSTANCE = new SinglePicQrCodeShareParams();

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new QrCodeMessageV2(-1, "", 0, new HashMap(), new HashMap(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0s7V] */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        InterfaceC1618870s7W interfaceC1618870s7W = ((C14NO) sharePackage).LIZIZ().getLiveQrCodeConfig().LJ;
        if (interfaceC1618870s7W != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("search_guide", "打开抖音到搜索页扫一扫");
            linkedHashMap.put("image_saving_guide", "保存图片到相册");
            return interfaceC1618870s7W.LIZJ(0, config.getContext(), new InterfaceC1618840s7T() { // from class: X.0s7V
                @Override // X.InterfaceC1618840s7T
                public final void LIZ(Bitmap bitmap) {
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                }

                @Override // X.InterfaceC1618840s7T
                public final void onLoadFail() {
                }

                @Override // X.InterfaceC1618840s7T
                public final void onLoadSuccess() {
                }
            }, linkedHashMap);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        InterfaceC1618870s7W interfaceC1618870s7W = ((C14NO) sharePackage).LIZIZ().getLiveQrCodeConfig().LJ;
        if (interfaceC1618870s7W != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("search_guide", "打开抖音到搜索页扫一扫");
            linkedHashMap.put("image_saving_guide", "保存图片到相册");
            return interfaceC1618870s7W.LIZIZ(0, config.getContext(), new InterfaceC1618840s7T() { // from class: X.15l6
                @Override // X.InterfaceC1618840s7T
                public final void LIZ(Bitmap bitmap) {
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                }

                @Override // X.InterfaceC1618840s7T
                public final void onLoadFail() {
                }

                @Override // X.InterfaceC1618840s7T
                public final void onLoadSuccess() {
                }
            }, linkedHashMap);
        }
        return null;
    }
}
