package com.ss.android.ugc.aweme.share.action;

import X.AbstractC20650215kX;
import X.AbstractC20650415kZ;
import X.C1093370eRw;
import X.C1094140eTB;
import X.C1094350eTW;
import X.C1280360jJX;
import X.C19914512pA;
import X.C20648215kD;
import X.C20651215kh;
import X.C20662215mT;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeClickParamsGroup;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class QrCodeSharePlatformAction extends C1094140eTB {
    public static final Lazy<Map<String, String>> f = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(592));
    public final int b;
    public final SharePackage c;
    public final C20662215mT d;
    public final ShareQrCodeParams e;

    @Override // X.C1094140eTB, com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public int iconId() {
        if (this.c.getExtras().getBoolean(ExtraKey.isLandscapeFirst.getValue(), false)) {
            return R.drawable.__res_0x7f0830cd;
        }
        return super.iconId();
    }

    @Override // X.C1094140eTB, com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ShareQrCodeParams shareQrCodeParams = this.e;
        if (shareQrCodeParams != null) {
            shareQrCodeParams.LJI(this.c, this.d);
        }
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public void execute(Context context, final SharePackage sharePackage) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        final ShareQrCodeParams shareQrCodeParamsLIZ = this.e;
        if (shareQrCodeParamsLIZ == null) {
            shareQrCodeParamsLIZ = C1094350eTW.LIZ(this.b);
        }
        C20648215kD.LJ(new C20648215kD(this.b), "share_qr_code_click_button", null, 6);
        HashMap map = new HashMap();
        map.put("schema_type", Integer.valueOf(this.b));
        String string = sharePackage.getExtras().getString("enter_from");
        if (string == null) {
            string = "";
        }
        map.put("enter_from", string);
        map.put("object_id", sharePackage.getIdentifier());
        map.put("click_area", "qr_code");
        map.put("user_id", PlatformAbility.LIZIZ.getAccount().LIZ());
        Object obj = sharePackage.getExtras().get("panel_name");
        if (obj == null) {
            obj = "share_3row_panel";
        }
        map.put("panel_name", obj);
        C19914512pA.LIZ(map);
        C1093370eRw.LIZIZ(map);
        Bundle extras = sharePackage.getExtras();
        new WechatChannel();
        extras.putString("click_button", "weixin");
        if (shareQrCodeParamsLIZ == null) {
            return;
        }
        QrShowInfo qrShowInfoLJIIL = shareQrCodeParamsLIZ.LJIIL(C1280360jJX.LIZIZ(context), sharePackage);
        qrShowInfoLJIIL.getClass();
        AbstractC20650415kZ abstractC20650415kZ = new AbstractC20650415kZ() { // from class: X.0eTS
            @Override // X.AbstractC20650415kZ
            public final Bitmap LIZ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                ShareQrCodeParams shareQrCodeParams = shareQrCodeParamsLIZ;
                if (shareQrCodeParams != null) {
                    return shareQrCodeParams.LJIILIIL(config, sharePackage);
                }
                return null;
            }

            @Override // X.AbstractC20650415kZ
            public final ViewGroup LIZIZ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                ShareQrCodeParams shareQrCodeParams = shareQrCodeParamsLIZ;
                if (shareQrCodeParams != null) {
                    return shareQrCodeParams.LJIILJJIL(config, sharePackage);
                }
                return null;
            }

            @Override // X.AbstractC20650415kZ
            public final ViewGroup LIZJ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                ShareQrCodeParams shareQrCodeParams = shareQrCodeParamsLIZ;
                if (shareQrCodeParams != null) {
                    return shareQrCodeParams.LJIILL(config, sharePackage);
                }
                return null;
            }

            @Override // X.AbstractC20650415kZ
            public final void LJ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                final ShareQrCodeParams shareQrCodeParams = shareQrCodeParamsLIZ;
                if (shareQrCodeParams != null) {
                    final SharePackage sharePackage2 = sharePackage;
                    final QrCodeSharePlatformAction qrCodeSharePlatformAction = this;
                    shareQrCodeParams.LJJ(config, new C1090390eN8() { // from class: X.0eTE
                        @Override // X.C1090390eN8
                        public final void LIZ() {
                            C1090390eN8 c1090390eN8;
                            C20662215mT c20662215mT = qrCodeSharePlatformAction.d;
                            if (c20662215mT != null && (c1090390eN8 = c20662215mT.LIZJ) != null) {
                                c1090390eN8.LIZ();
                            }
                        }

                        @Override // X.C1090390eN8
                        public final void LIZLLL() {
                            C1090390eN8 c1090390eN8;
                            C20662215mT c20662215mT = qrCodeSharePlatformAction.d;
                            if (c20662215mT != null && (c1090390eN8 = c20662215mT.LIZJ) != null) {
                                c1090390eN8.LIZLLL();
                            }
                            ShareQrCodeParams shareQrCodeParams2 = shareQrCodeParams;
                            if (shareQrCodeParams2 != null) {
                                shareQrCodeParams2.LJIJJ(sharePackage2);
                            }
                            EventBusWrapper.post(new C0CVS(null));
                        }

                        @Override // X.C1090390eN8
                        public final void LIZIZ(String key) {
                            C1090390eN8 c1090390eN8;
                            Intrinsics.checkNotNullParameter(key, "key");
                            C20662215mT c20662215mT = qrCodeSharePlatformAction.d;
                            if (c20662215mT != null && (c1090390eN8 = c20662215mT.LIZJ) != null) {
                                c1090390eN8.LIZIZ(key);
                            }
                            sharePackage2.getExtras().putString("click_button", key);
                            ShareQrCodeParams shareQrCodeParams2 = shareQrCodeParams;
                            if (shareQrCodeParams2 != null) {
                                shareQrCodeParams2.LJIIZILJ(sharePackage2, key);
                            }
                            EventBusWrapper.post(new C0CVS(key));
                        }

                        @Override // X.C1090390eN8
                        public final void LJ(String key) {
                            C1090390eN8 c1090390eN8;
                            Intrinsics.checkNotNullParameter(key, "key");
                            C20662215mT c20662215mT = qrCodeSharePlatformAction.d;
                            if (c20662215mT != null && (c1090390eN8 = c20662215mT.LIZJ) != null) {
                                c1090390eN8.LJ(key);
                            }
                            ShareQrCodeParams shareQrCodeParams2 = shareQrCodeParams;
                            if (shareQrCodeParams2 != null) {
                                shareQrCodeParams2.LJIJ(sharePackage2, key);
                            }
                            ShareQrCodeParams shareQrCodeParams3 = shareQrCodeParams;
                            if (shareQrCodeParams3 != null) {
                                QrCodeSharePlatformAction qrCodeSharePlatformAction2 = qrCodeSharePlatformAction;
                                shareQrCodeParams3.LJII(qrCodeSharePlatformAction2.b, sharePackage2, qrCodeSharePlatformAction2.d);
                            }
                        }
                    }, sharePackage2);
                }
            }
        };
        int i = sharePackage.getExtras().getInt("bitmap_compress_format", Bitmap.CompressFormat.JPEG.ordinal());
        C20651215kh c20651215kh = new C20651215kh(abstractC20650415kZ);
        c20651215kh.LIZIZ = this.b;
        c20651215kh.LIZIZ(shareQrCodeParamsLIZ.LJIIIIZZ(sharePackage));
        c20651215kh.LIZLLL(shareQrCodeParamsLIZ.LJIIJ(sharePackage));
        c20651215kh.LIZJ(qrShowInfoLJIIL);
        c20651215kh.LIZ(C1280360jJX.LIZIZ(context));
        try {
            objCreateFailure = Bitmap.CompressFormat.values()[i];
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha.act1.qrc9", "gbitcom3for", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Bitmap.CompressFormat.JPEG;
        }
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) objCreateFailure;
        if (compressFormat != null) {
            c20651215kh.LJIIIZ = compressFormat;
        }
        c20651215kh.LJIIJ = sharePackage.getIdentifier();
        c20651215kh.LJIIJJI = sharePackage.getExtras().getString("enter_from");
        c20651215kh.LJI = Integer.valueOf(sharePackage.getExtras().getInt("SHARE_QR_TYPE", 1));
        final ShareQrcodeConfig shareQrcodeConfig = new ShareQrcodeConfig(c20651215kh);
        shareQrcodeConfig.LJII.put("channel", "qr_code");
        ShareQrCodeManager.LIZIZ(shareQrcodeConfig, new AbstractC20650215kX() { // from class: X.0eTP
            @Override // X.AbstractC20650215kX
            public final void LIZ(int i2, boolean z) {
                ShareQrCodeParams shareQrCodeParams = shareQrCodeParamsLIZ;
                if (shareQrCodeParams != null) {
                    shareQrCodeParams.LJIJJLI(shareQrcodeConfig, i2, z, sharePackage);
                }
            }

            @Override // X.AbstractC20650215kX
            public final void LIZIZ(int i2, boolean z) {
                ShareQrCodeParams shareQrCodeParams = shareQrCodeParamsLIZ;
                if (shareQrCodeParams != null) {
                    shareQrCodeParams.LJIL(shareQrcodeConfig, i2, z, sharePackage);
                }
            }
        });
        shareQrCodeParamsLIZ.LJ(sharePackage, this.d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QrCodeSharePlatformAction(int i, SharePackage sharePackage, C20662215mT c20662215mT, ShareQrCodeParams shareQrCodeParams) {
        super((String) null, 3);
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.b = i;
        this.c = sharePackage;
        this.d = c20662215mT;
        this.e = shareQrCodeParams;
    }

    public /* synthetic */ QrCodeSharePlatformAction(int i, SharePackage sharePackage, C20662215mT c20662215mT, ShareQrCodeClickParamsGroup shareQrCodeClickParamsGroup, int i2) {
        this(i, sharePackage, (i2 & 4) != 0 ? null : c20662215mT, (i2 & 8) != 0 ? null : shareQrCodeClickParamsGroup);
    }
}
