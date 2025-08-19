package com.ss.android.ugc.aweme.share.qrcode.qrcodeparams;

import X.C1027220cjF;
import X.C1084620eDp;
import X.C1090390eN8;
import X.C1280360jJX;
import X.C1484740odB;
import X.C20650815kd;
import X.C20652715kw;
import X.C20662215mT;
import X.InterfaceC1094340eTV;
import X.InterfaceC1992507kW;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.pad_impl.business.ug.PadBusinessUGServiceImpl;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.share.config.QrCodeDynamicModel;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SummerLiveSharePanelParams extends ShareQrCodeParams {
    public static final SummerLiveSharePanelParams INSTANCE = new SummerLiveSharePanelParams();

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LiveSharePackage liveSharePackage = (LiveSharePackage) sharePackage;
        Bundle extras = liveSharePackage.getExtras();
        HashMap map = new HashMap();
        VsSharePanelParams vsSharePanelParams = VsSharePanelParams.INSTANCE;
        vsSharePanelParams.LJJI(extras, "anchor_sec_uid", map);
        vsSharePanelParams.LJJI(extras, "episode_stage", map);
        map.put("room_id", String.valueOf(liveSharePackage.a.getRoomId()));
        vsSharePanelParams.LJJI(extras, "from_request_id", map);
        vsSharePanelParams.LJJI(extras, "camera_id", map);
        vsSharePanelParams.LJJI(extras, "match_id", map);
        vsSharePanelParams.LJJI(extras, "camera_type", map);
        vsSharePanelParams.LJJI(extras, "live_common_share_params", map);
        map.put("share_platform", "share_qrcode");
        Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(liveSharePackage.getExtras().getString("ecom_share_track_params", ""), liveSharePackage.getItemType());
        if (mapLIZ != null) {
            map.putAll(mapLIZ);
        }
        return new QrCodeMessageV2(-1, String.valueOf(liveSharePackage.a.getRoomId()), 0, map, new HashMap(), null);
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        LiveSharePackage liveSharePackage;
        String userIdStr;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Long lValueOf = null;
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            ShareParams shareParams = liveSharePackage.a;
            if (shareParams != null) {
                lValueOf = Long.valueOf(shareParams.getRoomId());
            }
            eventMapBuilderNewBuilder.appendParam("room_id", String.valueOf(lValueOf));
            eventMapBuilderNewBuilder.appendParam("platform", ChannelKey.qrCode.getValue());
            String str = "";
            eventMapBuilderNewBuilder.appendParam("share_method", liveSharePackage.getExtras().getString("qr_enter_method", ""));
            ShareParams shareParams2 = liveSharePackage.a;
            if (shareParams2 != null && (userIdStr = shareParams2.getUserIdStr()) != null) {
                str = userIdStr;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str);
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) liveSharePackage.a.getLogExtraParams());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_live", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.SummerLiveSharePanelParams", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.SummerLiveSharePanelParams", "onClickMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        String str;
        boolean zLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LiveSharePackage liveSharePackage = (LiveSharePackage) sharePackage;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        String string = liveSharePackage.getExtras().getString("author_name");
        String str2 = "";
        if (string == null) {
            string = "";
        }
        sb.append(string);
        String strRelease = StringBuilderCache.release(sb);
        C1484740odB liveQrCodeConfig = liveSharePackage.a.getLiveQrCodeConfig();
        if (liveQrCodeConfig == null || (str = liveQrCodeConfig.LIZIZ) == null) {
            str = "";
        }
        if (!C1084620eDp.LIZ(C1280360jJX.LIZIZ(context))) {
            zLIZIZ = false;
        } else {
            zLIZIZ = PadBusinessUGServiceImpl.LIZLLL().LIZIZ(AFLambdaS340S0000000_42.get$arr$(307));
        }
        Bundle bundle = new Bundle();
        String string2 = liveSharePackage.getExtras().getString("room_member_count");
        if (string2 != null) {
            str2 = string2;
        }
        bundle.putString("room_member_count", str2);
        return new QrShowInfo(0, null, zLIZIZ, strRelease, str, null, bundle, 151);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Activity context = config.getContext();
        QrShowInfo qrShowInfo = config.getQrShowInfo();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d33b5, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1qa_res_0x7f0ab453);
        if (textView != null) {
            textView.setText(qrShowInfo.f);
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_i_res_0x7f0abdf6)).setText(qrShowInfo.g);
        CrashlyticsWrapper.log("SummerLiveSharePanelParams", "SummerLiveSharePanelParams getShowView");
        return viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIIZILJ(SharePackage sharePackage, String channelKey) {
        String str;
        LiveSharePackage liveSharePackage;
        String str2;
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (Intrinsics.areEqual(channelKey, "image_icon")) {
            str = "save_local";
        } else {
            str = channelKey;
        }
        Long lValueOf = null;
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (Intrinsics.areEqual(channelKey, "image_icon")) {
                str2 = "preview";
            } else {
                str2 = "save";
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str2);
            ShareParams shareParams = liveSharePackage.a;
            if (shareParams != null) {
                lValueOf = Long.valueOf(shareParams.getRoomId());
            }
            eventMapBuilderNewBuilder.appendParam("room_id", String.valueOf(lValueOf));
            eventMapBuilderNewBuilder.appendParam("platform", str);
            eventMapBuilderNewBuilder.appendParam("previous_page", sharePackage.getExtras().getString("previous_page"));
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) liveSharePackage.a.getLogExtraParams());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("qr_code_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.SummerLiveSharePanelParams", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.SummerLiveSharePanelParams", "mobChannelClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        String str;
        LiveSharePackage liveSharePackage;
        String str2;
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (Intrinsics.areEqual(channelKey, "image_icon")) {
            str = "save_local";
        } else {
            str = channelKey;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonQrShareDialog save Qr to img, platform: ");
        sb.append(str);
        CrashlyticsWrapper.log(4, "BaseQRCodeShareDialog", StringBuilderCache.release(sb));
        Long lValueOf = null;
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null) {
            QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
            String string = sharePackage.getExtras().getString("previous_page");
            if (string == null) {
                string = "";
            }
            qrCodeSaveEvent.LJIJJ = string;
            qrCodeSaveEvent.LJIJJLI = str;
            qrCodeSaveEvent.LJIL = "shaped";
            if (Intrinsics.areEqual(channelKey, "image_icon")) {
                str2 = "preview";
            } else {
                str2 = "save";
            }
            qrCodeSaveEvent.LJJ = str2;
            ShareParams shareParams = liveSharePackage.a;
            if (shareParams != null) {
                lValueOf = Long.valueOf(shareParams.getRoomId());
            }
            qrCodeSaveEvent.LJ("room_id", String.valueOf(lValueOf), InterfaceC1992507kW.LIZ);
            qrCodeSaveEvent.post();
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIZ(SharePackage sharePackage, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (bundle != null) {
            i = bundle.getInt("page_pos", 0);
        } else {
            i = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getImageMap pos ");
        sb.append(i);
        CrashlyticsWrapper.log("SummerLiveSharePanelParams", StringBuilderCache.release(sb));
        LiveSharePackage liveSharePackage = (LiveSharePackage) sharePackage;
        C1484740odB liveQrCodeConfig = liveSharePackage.a.getLiveQrCodeConfig();
        int iMin = Math.min(liveQrCodeConfig.LIZJ.size(), liveQrCodeConfig.LIZLLL.size());
        if (i >= iMin) {
            i = iMin - 1;
        }
        CollectionsKt___CollectionsKt.toList(CollectionsKt__CollectionsKt.emptyList());
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZIZ(liveSharePackage.a.getLiveQrCodeConfig().LIZLLL.get(i).getUrls()), Integer.valueOf(R.id.k92)), TuplesKt.to(C20652715kw.LIZIZ(liveSharePackage.a.getLiveQrCodeConfig().LIZJ.get(i).getUrls()), Integer.valueOf(R.id.jr__res_0x7f0a42ab)), TuplesKt.to(C20652715kw.LIZIZ(liveSharePackage.a.getLiveQrCodeConfig().LIZLLL.get(i).getUrls()), -1), TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.ll8)));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Activity context = config.getContext();
        QrCodeDynamicModel dymModel = config.getDymModel();
        QrShowInfo qrShowInfo = config.getQrShowInfo();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d33b5, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ll8);
        if (imageView != null) {
            imageView.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.ll8)));
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k92);
        if (imageView2 != null && (bitmap = (Bitmap) ((LinkedHashMap) dymModel.LIZ).get(-1)) != null) {
            imageView2.setImageBitmap(bitmap);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1qa_res_0x7f0ab453);
        if (textView != null) {
            textView.setText(qrShowInfo.f);
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_i_res_0x7f0abdf6)).setText(qrShowInfo.g);
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec((int) UIUtils.dip2Px(context, 375.0f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) UIUtils.dip2Px(context, 666.0f), 1073741824));
        viewGroup.layout(0, 0, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
        CrashlyticsWrapper.log("SummerLiveSharePanelParams", "SummerLiveSharePanelParams get save view");
        return viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILLIIL(ShareQrcodeConfig config, SharePackage sharePackage, String viewType) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Activity context = config.getContext();
        if (Intrinsics.areEqual(viewType, "preview_card")) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d35bb, new FrameLayout(context));
            if (viewInflate instanceof ViewGroup) {
                return (ViewGroup) viewInflate;
            }
            return null;
        }
        return LJIILL(config, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        InterfaceC1094340eTV dialog;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadSuccess ket ");
        sb.append(i);
        sb.append("  isFinish ");
        sb.append(z);
        CrashlyticsWrapper.log("SummerLiveSharePanelParams", StringBuilderCache.release(sb));
        if (z && (dialog = config.getDymModel().getDialog()) != null) {
            dialog.anim(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (z && !config.getQrShowInfo().k) {
            if (!NetworkUtils.isNetworkAvailable(config.getContext())) {
                Toast toast = DuxToast.lastShownToast.get();
                if (toast != null) {
                    toast.cancel();
                }
                DuxToast.showToast(UGFileUtilsKt.getContext(), "网络异常，请稍后再试", (Drawable) null);
                return;
            }
            Toast toast2 = DuxToast.lastShownToast.get();
            if (toast2 != null) {
                toast2.cancel();
            }
            DuxToast.showToast(UGFileUtilsKt.getContext(), "分享异常，请稍后再试", (Drawable) null);
        }
    }
}
