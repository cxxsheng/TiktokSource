package com.ss.android.ugc.aweme.share.qrcode.paramsgroup;

import X.C1027220cjF;
import X.C20650815kd;
import X.C20652715kw;
import X.C20662215mT;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.screenshot_panel.config.ScreenshotPanelWithUserExperiment;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPanelRepository;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.DefaultShareMultiAppResServiceImp;
import com.ss.android.ugc.aweme.share.config.QrCodeDynamicModel;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.VideoShareDirectlyChannelParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ShareQrCodeScreenShotParamsGroup extends ShareQrCodeParamGroup {
    public static final ShareQrCodeScreenShotParamsGroup INSTANCE = new ShareQrCodeScreenShotParamsGroup();
    public static final List<ShareQrCodeParams> LIZ = CollectionsKt__CollectionsJVMKt.listOf(VideoShareDirectlyChannelParams.INSTANCE);

    @Override // com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeParamGroup
    public final int LJJI(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeParamGroup
    public final List<ShareQrCodeParams> LJJII() {
        return LIZ;
    }

    public static int LJJIIJ(ShareQrcodeConfig shareQrcodeConfig) {
        Object obj = ((LinkedHashMap) shareQrcodeConfig.LJII).get("bg_style");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        if (((Integer) obj).intValue() == 1) {
            return R.drawable.__res_0x7f080d22;
        }
        return R.drawable.__res_0x7f080d21;
    }

    @Override // com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeParamGroup, com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        UrlModel avatarMedium;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Map<C20650815kd, Integer> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.ll8)));
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && (avatarMedium = curUser.getAvatarMedium()) != null && (urlList = avatarMedium.getUrlList()) != null) {
            mapMutableMapOf.put(new C20650815kd(urlList), Integer.valueOf(R.id.user_avatar));
        }
        return mapMutableMapOf;
    }

    @Override // com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeParamGroup, com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        AwemeSharePackage awemeSharePackage = (AwemeSharePackage) sharePackage;
        Bundle extras = awemeSharePackage.getExtras();
        HashMap map = new HashMap();
        LJJIII(extras, "anchor_sec_uid", map);
        LJJIII(extras, "episode_stage", map);
        LJJIII(extras, "room_id", map);
        LJJIII(extras, "scene_type", map);
        Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(awemeSharePackage.getExtras().getString("ecom_share_track_params", ""), awemeSharePackage.getItemType());
        if (mapLIZ != null) {
            map.putAll(mapLIZ);
        }
        return new QrCodeMessageV2(-1, awemeSharePackage.a.getAid(), 0, map, new HashMap(), null);
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    public static void LJJIIJZLJL(ImageView imageView, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        canvas.drawCircle(bitmap.getWidth() / 2, bitmap.getHeight() / 2, bitmap.getWidth() / 2, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Aweme aweme = ((AwemeSharePackage) sharePackage).a;
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        qrCodeSaveEvent.LJIJJLI = channelKey;
        CommandServiceImpl.LIZJ().LJIJ(aweme);
        qrCodeSaveEvent.LJJIIJ.put("qr_type", UGCMonitor.TYPE_VIDEO);
        qrCodeSaveEvent.LJJIIJ.put("group_id", aweme.getAid());
        qrCodeSaveEvent.LJJIIJ.put("scene_type", "screen_shot");
        CommandServiceImpl.LIZJ().LJIJ(aweme);
        qrCodeSaveEvent.LJJIFFI = UGCMonitor.TYPE_VIDEO;
        qrCodeSaveEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeParamGroup, com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Activity context = config.getContext();
        QrCodeDynamicModel dymModel = config.getDymModel();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d33ea, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ll8)).setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.ll8)));
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k92);
        if (imageView != null) {
            imageView.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.k92)));
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4_w_res_0x7f0acaa5);
        if (imageView2 != null) {
            INSTANCE.getClass();
            imageView2.setImageResource(LJJIIJ(config));
        }
        Object obj = ((LinkedHashMap) config.LJII).get("origin_pic");
        if (!(obj instanceof Bitmap) || (bitmap = (Bitmap) obj) == null) {
            return null;
        }
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ll8)).setImageBitmap(BitmapFactory.decodeResource(config.getContext().getResources(), R.drawable.__res_0x7f085a24));
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec(bitmap.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(bitmap.getHeight(), 1073741824));
        viewGroup.layout(0, 0, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
        return viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeParamGroup, com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Activity context = config.getContext();
        QrCodeDynamicModel dymModel = config.getDymModel();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d33ea, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        Map<Integer, Bitmap> map = dymModel.LIZ;
        Integer numValueOf = Integer.valueOf(R.id.k92);
        Bitmap bitmap2 = (Bitmap) ((LinkedHashMap) map).get(numValueOf);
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
                ShareQrCodeScreenShotParamsGroup shareQrCodeScreenShotParamsGroup = INSTANCE;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.user_avatar);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                shareQrCodeScreenShotParamsGroup.getClass();
                LJJIIJZLJL((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, bitmap3);
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        ((DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ll9)).setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.ll8)));
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ll8)).setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.ll8)));
        if (imageView != null) {
            imageView.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(numValueOf));
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4_w_res_0x7f0acaa5);
        if (imageView2 != null) {
            INSTANCE.getClass();
            imageView2.setImageResource(LJJIIJ(config));
        }
        ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.u_5_res_0x7f0a8ba8);
        if (imageView3 != null) {
            imageView3.setImageResource(DefaultShareMultiAppResServiceImp.LIZ().getShareCardLogoDes());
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

    public final void LJJIII(Bundle extras, String key, HashMap metaParams) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(metaParams, "metaParams");
        metaParams.put(key, String.valueOf(extras.get(key)));
    }
}
