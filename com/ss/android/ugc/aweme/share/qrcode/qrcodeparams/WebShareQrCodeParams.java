package com.ss.android.ugc.aweme.share.qrcode.qrcodeparams;

import X.C04G2;
import X.C1027220cjF;
import X.C1090390eN8;
import X.C20650815kd;
import X.C20652715kw;
import X.C20653515l4;
import X.C20655115lK;
import X.InterfaceC1094340eTV;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.CommandShareParams;
import com.ss.android.ugc.aweme.share.CommonVerQrCodeDialog;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV1;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class WebShareQrCodeParams extends ShareQrCodeParams {
    public static final WebShareQrCodeParams INSTANCE = new WebShareQrCodeParams();

    public static C04G2 LJJI(SharePackage sharePackage) {
        Integer numValueOf;
        CommandShareParams commandShareParamsLIZ = C20655115lK.LIZ(sharePackage);
        if (commandShareParamsLIZ == null || (numValueOf = Integer.valueOf(commandShareParamsLIZ.getSchemaType())) == null || numValueOf.intValue() != 62) {
            return null;
        }
        return new C04G2();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C04G2 c04g2LJJI = LJJI(sharePackage);
        Integer numValueOf = Integer.valueOf(R.id.k92);
        Integer numValueOf2 = Integer.valueOf(R.id.ll8);
        if (c04g2LJJI != null) {
            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ, numValueOf2), TuplesKt.to(C20652715kw.LIZ(sharePackage.getExtras().getString("thumb_url")), numValueOf));
        }
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ, numValueOf2), TuplesKt.to(C20652715kw.LIZ(sharePackage.getExtras().getString("thumb_url")), numValueOf));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (LJJI(sharePackage) != null) {
            byte[] bytes = sharePackage.getUrl().getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return new QrCodeMessageV2(11, Base64.encodeToString(bytes, 2), 0, new HashMap(), new HashMap(), null);
        }
        byte[] bytes2 = sharePackage.getUrl().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        return new QrCodeMessageV1(11, Base64.encodeToString(bytes2, 2), "");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIIZILJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(sharePackage.getExtras().getString("ecom_share_track_params"), sharePackage.getItemType(), channelKey, "qr_code", null, null);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        qrCodeSaveEvent.LJIJJ = "webview";
        qrCodeSaveEvent.LJIJJLI = channelKey;
        qrCodeSaveEvent.LJIL = "general";
        qrCodeSaveEvent.LJJI = sharePackage.getExtras().getString("activity_name");
        qrCodeSaveEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String description = sharePackage.getDescription();
        if (StringsKt__StringsKt.isBlank(description)) {
            description = sharePackage.getTitle();
        }
        QrShowInfo qrShowInfo = new QrShowInfo(0, null, false, null, description, null, null, 447);
        DecorateQrChannel decorateQrChannel = C20653515l4.LIZ;
        if (decorateQrChannel != null) {
            C20653515l4.LIZ = null;
            qrShowInfo.c.add(0, decorateQrChannel);
        }
        INSTANCE.getClass();
        ArrayList<String> stringArrayList = sharePackage.getExtras().getStringArrayList("qrcode_forbid_channels");
        if (stringArrayList != null) {
            List<DecorateQrChannel> list = qrShowInfo.c;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!stringArrayList.contains(((ForwardChannel) obj).key())) {
                    arrayList.add(obj);
                }
            }
            list.retainAll(arrayList);
        }
        return qrShowInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0116  */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.ViewGroup LJIILL(com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig r10, com.ss.android.ugc.aweme.sharer.ui.SharePackage r11) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.WebShareQrCodeParams.LJIILL(com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig, com.ss.android.ugc.aweme.sharer.ui.SharePackage):android.view.ViewGroup");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x018c  */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.ViewGroup LJIILJJIL(com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig r18, com.ss.android.ugc.aweme.sharer.ui.SharePackage r19) {
        /*
            Method dump skipped, instructions count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.WebShareQrCodeParams.LJIILJJIL(com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig, com.ss.android.ugc.aweme.sharer.ui.SharePackage):android.view.ViewGroup");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.ChannelQrCodeDialog] */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        CommonVerQrCodeDialog commonVerQrCodeDialog;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (config.getQrShowInfo().c.size() == 1 && !ABManager.getInstance().getBooleanValue(true, "share_new_style_ui", 31744, false)) {
            commonVerQrCodeDialog = new ChannelQrCodeDialog(config.getContext(), config, c1090390eN8);
        } else {
            commonVerQrCodeDialog = new CommonVerQrCodeDialog(config.getContext(), config, 12, c1090390eN8);
        }
        config.getDymModel().setDialog(commonVerQrCodeDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonVerQrCodeDialog);
        c1090390eN8.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (z) {
            if (!config.getQrShowInfo().k) {
                if (!NetworkUtils.isNetworkAvailable(config.getContext())) {
                    Toast toast = DuxToast.lastShownToast.get();
                    if (toast != null) {
                        toast.cancel();
                    }
                    DuxToast.showToast(UGFileUtilsKt.getContext(), "网络异常，请稍后再试", (Drawable) null);
                } else {
                    Toast toast2 = DuxToast.lastShownToast.get();
                    if (toast2 != null) {
                        toast2.cancel();
                    }
                    DuxToast.showToast(UGFileUtilsKt.getContext(), "分享异常，请稍后再试", (Drawable) null);
                }
            }
            config.getQrShowInfo().setQrDataLoadFinish(false);
            ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
            if (viewGroupLIZ != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.uje)) != null) {
                dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
                dmtStatusView.setVisibility(8);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        DmtStatusView dmtStatusView;
        Bitmap bitmap;
        DmtStatusView dmtStatusView2;
        Bitmap bitmap2;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C04G2 c04g2LJJI = LJJI(sharePackage);
        Integer numValueOf = Integer.valueOf(R.id.k92);
        if (c04g2LJJI != null) {
            if (i == R.id.k92 && (bitmap2 = (Bitmap) ((LinkedHashMap) config.getDymModel().LIZ).get(numValueOf)) != null) {
                ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
                Intrinsics.checkNotNull(viewGroupLIZ, "null cannot be cast to non-null type android.view.ViewGroup");
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.k92);
                if (imageView != null) {
                    imageView.setImageBitmap(C04G2.LIZ(imageView.getWidth(), imageView.getHeight(), bitmap2));
                }
            }
            if (z) {
                config.getQrShowInfo().setQrDataLoadFinish(true);
                ViewGroup viewGroupLIZ2 = config.getDymModel().LIZ();
                if (viewGroupLIZ2 != null && (dmtStatusView2 = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ2, R.id.uje)) != null) {
                    dmtStatusView2.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView2.getContext()));
                    dmtStatusView2.setVisibility(8);
                }
                InterfaceC1094340eTV dialog = config.getDymModel().getDialog();
                if (dialog != null) {
                    dialog.anim(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != R.id.ll8 && (bitmap = (Bitmap) ((LinkedHashMap) config.getDymModel().LIZ).get(numValueOf)) != null) {
            ViewGroup viewGroupLIZ3 = config.getDymModel().LIZ();
            Intrinsics.checkNotNull(viewGroupLIZ3, "null cannot be cast to non-null type android.view.ViewGroup");
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ3, R.id.k92);
            float width = bitmap.getWidth() / bitmap.getHeight();
            float f = 1.0f;
            if (width > 1.0f) {
                if (imageView2 != null) {
                    imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                }
            } else {
                f = 0.75f;
                if (width < 0.75f) {
                    if (imageView2 != null) {
                        imageView2.setScaleType(ImageView.ScaleType.MATRIX);
                    }
                    Matrix matrix = new Matrix();
                    float fLIZJ = FunctoolsKt.LIZJ(280) / bitmap.getWidth();
                    matrix.setScale(fLIZJ, fLIZJ);
                    if (imageView2 != null) {
                        imageView2.setImageMatrix(matrix);
                    }
                } else {
                    if (imageView2 != null) {
                        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
                    }
                    float fDip2Px = UIUtils.dip2Px(UGFileUtilsKt.getContext(), 280 / width);
                    ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams).height = MathKt__MathJVMKt.roundToInt(fDip2Px);
                }
            }
            width = f;
            float fDip2Px2 = UIUtils.dip2Px(UGFileUtilsKt.getContext(), 280 / width);
            ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams2).height = MathKt__MathJVMKt.roundToInt(fDip2Px2);
        }
        if (!z) {
            return;
        }
        config.getQrShowInfo().setQrDataLoadFinish(true);
        ViewGroup viewGroupLIZ4 = config.getDymModel().LIZ();
        if (viewGroupLIZ4 != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ4, R.id.uje)) != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
            dmtStatusView.setVisibility(8);
        }
        InterfaceC1094340eTV dialog2 = config.getDymModel().getDialog();
        if (dialog2 != null) {
            dialog2.anim(true);
        }
    }
}
