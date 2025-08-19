package com.ss.android.ugc.aweme.share;

import X.AbstractC20650215kX;
import X.AbstractC20650415kZ;
import X.AbstractC20673315oG;
import X.C1094350eTW;
import X.C1280360jJX;
import X.C20651215kh;
import X.C20662215mT;
import X.InterfaceC1094210eTI;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.share.QrCodeSharePlatformChannel;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ext.QrCodeWrapperChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class QrCodeSharePlatformChannel extends QrCodeWrapperChannel {
    public final int b;
    public final SharePackage c;
    public final C20662215mT d;
    public ShareQrCodeParams e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QrCodeSharePlatformChannel(WebSharePackage sharePackage, InterfaceC1094210eTI channel) {
        super(channel);
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.b = 11;
        this.c = sharePackage;
        this.d = null;
        this.e = null;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ext.QrCodeWrapperChannel
    public final void LJ(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        ShareQrCodeParams shareQrCodeParamsLIZ = this.e;
        if (shareQrCodeParamsLIZ == null) {
            Lazy<Map<String, String>> lazy = QrCodeSharePlatformAction.f;
            shareQrCodeParamsLIZ = C1094350eTW.LIZ(this.b);
            if (shareQrCodeParamsLIZ == null) {
                return;
            }
        }
        this.e = shareQrCodeParamsLIZ;
        Intrinsics.checkNotNull(shareQrCodeParamsLIZ);
        QrShowInfo qrShowInfoLJIIL = shareQrCodeParamsLIZ.LJIIL(C1280360jJX.LIZIZ(context), this.c);
        qrShowInfoLJIIL.getClass();
        List<DecorateQrChannel> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new DecorateQrChannel(this.a));
        Intrinsics.checkNotNullParameter(listMutableListOf, "<set-?>");
        qrShowInfoLJIIL.c = listMutableListOf;
        C20651215kh c20651215kh = new C20651215kh(new AbstractC20650415kZ() { // from class: X.15kn
            @Override // X.AbstractC20650415kZ
            public final Bitmap LIZ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                QrCodeSharePlatformChannel qrCodeSharePlatformChannel = this.LIZ;
                ShareQrCodeParams shareQrCodeParams = qrCodeSharePlatformChannel.e;
                if (shareQrCodeParams != null) {
                    return shareQrCodeParams.LJIILIIL(config, qrCodeSharePlatformChannel.c);
                }
                return null;
            }

            @Override // X.AbstractC20650415kZ
            public final ViewGroup LIZIZ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                QrCodeSharePlatformChannel qrCodeSharePlatformChannel = this.LIZ;
                ShareQrCodeParams shareQrCodeParams = qrCodeSharePlatformChannel.e;
                if (shareQrCodeParams != null) {
                    return shareQrCodeParams.LJIILJJIL(config, qrCodeSharePlatformChannel.c);
                }
                return null;
            }

            @Override // X.AbstractC20650415kZ
            public final ViewGroup LIZJ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                QrCodeSharePlatformChannel qrCodeSharePlatformChannel = this.LIZ;
                ShareQrCodeParams shareQrCodeParams = qrCodeSharePlatformChannel.e;
                if (shareQrCodeParams != null) {
                    return shareQrCodeParams.LJIILL(config, qrCodeSharePlatformChannel.c);
                }
                return null;
            }

            @Override // X.AbstractC20650415kZ
            public final void LJ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                final QrCodeSharePlatformChannel qrCodeSharePlatformChannel = this.LIZ;
                ShareQrCodeParams shareQrCodeParams = qrCodeSharePlatformChannel.e;
                if (shareQrCodeParams != null) {
                    shareQrCodeParams.LJJ(config, new C1090390eN8() { // from class: X.15kv
                        @Override // X.C1090390eN8
                        public final void LIZJ() {
                            QrCodeSharePlatformChannel qrCodeSharePlatformChannel2 = qrCodeSharePlatformChannel;
                            ShareQrCodeParams shareQrCodeParams2 = qrCodeSharePlatformChannel2.e;
                            if (shareQrCodeParams2 != null) {
                                shareQrCodeParams2.LJIJI(qrCodeSharePlatformChannel2.c);
                            }
                        }

                        @Override // X.C1090390eN8
                        public final void LIZLLL() {
                            QrCodeSharePlatformChannel qrCodeSharePlatformChannel2 = qrCodeSharePlatformChannel;
                            ShareQrCodeParams shareQrCodeParams2 = qrCodeSharePlatformChannel2.e;
                            if (shareQrCodeParams2 != null) {
                                shareQrCodeParams2.LJIJJ(qrCodeSharePlatformChannel2.c);
                            }
                        }

                        @Override // X.C1090390eN8
                        public final void LIZIZ(String key) {
                            Intrinsics.checkNotNullParameter(key, "key");
                            qrCodeSharePlatformChannel.c.getExtras().putString("click_button", key);
                            QrCodeSharePlatformChannel qrCodeSharePlatformChannel2 = qrCodeSharePlatformChannel;
                            ShareQrCodeParams shareQrCodeParams2 = qrCodeSharePlatformChannel2.e;
                            if (shareQrCodeParams2 != null) {
                                shareQrCodeParams2.LJIIZILJ(qrCodeSharePlatformChannel2.c, key);
                            }
                        }

                        @Override // X.C1090390eN8
                        public final void LJ(String key) {
                            Intrinsics.checkNotNullParameter(key, "key");
                            QrCodeSharePlatformChannel qrCodeSharePlatformChannel2 = qrCodeSharePlatformChannel;
                            ShareQrCodeParams shareQrCodeParams2 = qrCodeSharePlatformChannel2.e;
                            if (shareQrCodeParams2 != null) {
                                shareQrCodeParams2.LJIJ(qrCodeSharePlatformChannel2.c, key);
                            }
                            QrCodeSharePlatformChannel qrCodeSharePlatformChannel3 = qrCodeSharePlatformChannel;
                            ShareQrCodeParams shareQrCodeParams3 = qrCodeSharePlatformChannel3.e;
                            if (shareQrCodeParams3 != null) {
                                shareQrCodeParams3.LJII(qrCodeSharePlatformChannel3.b, qrCodeSharePlatformChannel3.c, qrCodeSharePlatformChannel3.d);
                            }
                        }
                    }, qrCodeSharePlatformChannel.c);
                }
            }
        });
        c20651215kh.LIZIZ = this.b;
        ShareQrCodeParams shareQrCodeParams = this.e;
        Intrinsics.checkNotNull(shareQrCodeParams);
        c20651215kh.LIZIZ(shareQrCodeParams.LJIIIIZZ(this.c));
        ShareQrCodeParams shareQrCodeParams2 = this.e;
        Intrinsics.checkNotNull(shareQrCodeParams2);
        c20651215kh.LIZLLL(shareQrCodeParams2.LJIIJ(this.c));
        c20651215kh.LIZJ(qrShowInfoLJIIL);
        c20651215kh.LIZ(C1280360jJX.LIZIZ(context));
        c20651215kh.LJIIJJI = this.c.getExtras().getString("enter_from");
        c20651215kh.LJI = Integer.valueOf(this.c.getExtras().getInt("SHARE_QR_TYPE", 1));
        final ShareQrcodeConfig shareQrcodeConfig = new ShareQrcodeConfig(c20651215kh);
        ShareQrCodeManager.LIZIZ(shareQrcodeConfig, new AbstractC20650215kX() { // from class: X.15Of
            @Override // X.AbstractC20650215kX
            public final void LIZ(int i, boolean z) {
                QrCodeSharePlatformChannel qrCodeSharePlatformChannel = this.LIZ;
                ShareQrCodeParams shareQrCodeParams3 = qrCodeSharePlatformChannel.e;
                if (shareQrCodeParams3 != null) {
                    shareQrCodeParams3.LJIJJLI(shareQrcodeConfig, i, z, qrCodeSharePlatformChannel.c);
                }
            }

            @Override // X.AbstractC20650215kX
            public final void LIZIZ(int i, boolean z) {
                QrCodeSharePlatformChannel qrCodeSharePlatformChannel = this.LIZ;
                ShareQrCodeParams shareQrCodeParams3 = qrCodeSharePlatformChannel.e;
                if (shareQrCodeParams3 != null) {
                    shareQrCodeParams3.LJIL(shareQrcodeConfig, i, z, qrCodeSharePlatformChannel.c);
                }
            }
        });
        ShareQrCodeParams shareQrCodeParams3 = this.e;
        if (shareQrCodeParams3 != null) {
            shareQrCodeParams3.LJ(this.c, this.d);
        }
    }
}
