package com.ss.android.ugc.aweme.share.qrcode.paramsgroup;

import X.C20650815kd;
import X.C20662215mT;
import android.app.Activity;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.JXShareScreenShotExp;
import com.ss.android.ugc.aweme.feed.screenshot_panel.config.ScreenshotPanelWithUserExperiment;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPanelRepository;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.DefaultShareMultiAppResServiceImp;
import com.ss.android.ugc.aweme.share.config.QrCodeDynamicModel;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class JXShareQrCodeScreenShotParamsGroup extends ShareQrCodeParamGroup {
    @Override // com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeParamGroup
    public final List<ShareQrCodeParams> LJJII() {
        ShareQrCodeScreenShotParamsGroup.INSTANCE.getClass();
        return ShareQrCodeScreenShotParamsGroup.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeParamGroup, com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return ShareQrCodeScreenShotParamsGroup.INSTANCE.LJIIIIZZ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeParamGroup, com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return ShareQrCodeScreenShotParamsGroup.INSTANCE.LJIIJ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeParamGroup
    public final int LJJI(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ShareQrCodeScreenShotParamsGroup.INSTANCE.getClass();
        return 0;
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ShareQrCodeScreenShotParamsGroup.INSTANCE.getClass();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ShareQrCodeScreenShotParamsGroup.INSTANCE.LJIJ(sharePackage, channelKey);
    }

    @Override // com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeParamGroup, com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return ShareQrCodeScreenShotParamsGroup.INSTANCE.LJIILL(config, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeParamGroup, com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!((Boolean) JXShareScreenShotExp.LIZIZ.getValue()).booleanValue()) {
            return ShareQrCodeScreenShotParamsGroup.INSTANCE.LJIILJJIL(config, sharePackage);
        }
        Activity context = config.getContext();
        QrCodeDynamicModel dymModel = config.getDymModel();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d33eb, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        Bitmap bitmap2 = (Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.k92));
        if (bitmap2 != null && bitmap2.isRecycled()) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.u_4_res_0x7f0a8ba7);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.u_3_res_0x7f0a8ba6);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k92);
        if (ScreenshotPanelWithUserExperiment.LIZ() && ScreenshotPanelRepository.Setting.LIZJ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            Bitmap bitmap3 = (Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.user_avatar));
            if (bitmap3 != null) {
                ShareQrCodeScreenShotParamsGroup shareQrCodeScreenShotParamsGroup = ShareQrCodeScreenShotParamsGroup.INSTANCE;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.user_avatar);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                shareQrCodeScreenShotParamsGroup.getClass();
                ShareQrCodeScreenShotParamsGroup.LJJIIJZLJL((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, bitmap3);
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        ((DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ll9)).setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.ll8)));
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ll8)).setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.ll8)));
        if (imageView != null) {
            imageView.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.k92)));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_7_res_0x7f0abde7);
        if (textView != null) {
            textView.setText(DefaultShareMultiAppResServiceImp.LIZ().getShareSaveDesRes(context));
        }
        Object obj = ((LinkedHashMap) config.LJII).get("origin_pic");
        if (!(obj instanceof Bitmap) || (bitmap = (Bitmap) obj) == null) {
            return null;
        }
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec(bitmap.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(bitmap.getHeight(), 1073741824));
        viewGroup.layout(0, 0, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
        return viewGroup;
    }
}
