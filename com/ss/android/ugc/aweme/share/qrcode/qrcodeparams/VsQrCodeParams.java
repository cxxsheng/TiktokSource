package com.ss.android.ugc.aweme.share.qrcode.qrcodeparams;

import O.O;
import X.C1027220cjF;
import X.C1084620eDp;
import X.C1090390eN8;
import X.C1280360jJX;
import X.C20650815kd;
import X.C20652715kw;
import X.C20662215mT;
import X.InterfaceC1094340eTV;
import X.InterfaceC1094520eTn;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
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
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.share.CommonVerQrCodeDialog;
import com.ss.android.ugc.aweme.share.DefaultShareMultiAppResServiceImp;
import com.ss.android.ugc.aweme.share.config.QrCodeDynamicModel;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.qrcode.CommonHorQrCodeDialog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class VsQrCodeParams extends ShareQrCodeParams {
    public static final VsQrCodeParams INSTANCE = new VsQrCodeParams();
    public static final List<InterfaceC1094520eTn> LIZ = CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1094520eTn() { // from class: X.15jz
        @Override // X.InterfaceC1094520eTn
        public final int LIZIZ() {
            return 40;
        }

        @Override // X.InterfaceC1094520eTn
        public final void LJ(int i, ShareQrcodeConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
        }

        @Override // X.InterfaceC1094520eTn
        public final ViewGroup LIZ(ShareQrcodeConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            Activity context = config.getContext();
            QrCodeDynamicModel dymModel = config.getDymModel();
            QrShowInfo qrShowInfo = config.getQrShowInfo();
            String string = null;
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d334f, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewInflate;
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ll8);
            if (imageView != null) {
                imageView.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.ll8)));
            }
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k92);
            if (imageView2 != null) {
                imageView2.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.k92)));
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1qa_res_0x7f0ab453);
            if (textView != null) {
                textView.setText(qrShowInfo.f);
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._16k_res_0x7f0ab6df);
            if (textView2 != null) {
                textView2.setText(qrShowInfo.g);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2l7_res_0x7f0ab9f6);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_d_res_0x7f0abdf1);
            Bundle bundle = qrShowInfo.i;
            if (bundle != null) {
                string = bundle.getString("room_member_count");
            }
            if (!TextUtils.isEmpty(string) && textView3 != null) {
                textView3.setText(string);
                textView3.setVisibility(0);
            }
            ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.logo);
            if (imageView3 != null) {
                imageView3.setImageResource(DefaultShareMultiAppResServiceImp.LIZ().getQrcodeDrawableRes());
            }
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(750, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            viewGroup.layout(0, 0, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
            return viewGroup;
        }

        @Override // X.InterfaceC1094520eTn
        public final ViewGroup LIZLLL(ShareQrcodeConfig config) {
            ViewGroup viewGroup;
            Intrinsics.checkNotNullParameter(config, "config");
            Activity context = config.getContext();
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d334d, new FrameLayout(context));
            if (!(viewInflate instanceof ViewGroup) || (viewGroup = (ViewGroup) viewInflate) == null) {
                return null;
            }
            QrShowInfo qrShowInfo = config.getQrShowInfo();
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1qa_res_0x7f0ab453);
            if (textView != null) {
                textView.setText(qrShowInfo.f);
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_i_res_0x7f0abdf6);
            if (textView2 != null) {
                textView2.setText(qrShowInfo.g);
            }
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k92);
            if (imageView != null) {
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2_d_res_0x7f0abdf1);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2l7_res_0x7f0ab9f6);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x56);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.cjk);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
            }
            DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uje);
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
                dmtStatusView.setVisibility(0);
                dmtStatusView.showLoading();
            }
            return viewGroup;
        }

        @Override // X.InterfaceC1094520eTn
        public final void LIZJ(boolean z, ShareQrcodeConfig config) {
            DmtStatusView dmtStatusView;
            Intrinsics.checkNotNullParameter(config, "config");
            config.getQrShowInfo().setQrDataLoadFinish(z);
            ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
            if (viewGroupLIZ != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.uje)) != null) {
                dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
                dmtStatusView.setVisibility(8);
            }
            config.getQrShowInfo().setQrDataLoadFinish(z);
        }
    });

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ(((LiveSharePackage) sharePackage).LIZLLL()), Integer.valueOf(R.id.k92)), TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.ll8)));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LiveSharePackage liveSharePackage = (LiveSharePackage) sharePackage;
        Bundle extras = liveSharePackage.getExtras();
        HashMap map = new HashMap();
        LJJI(extras, "anchor_sec_uid", map);
        LJJI(extras, "episode_stage", map);
        map.put("room_id", String.valueOf(liveSharePackage.a.getRoomId()));
        LJJI(extras, "from_request_id", map);
        LJJI(extras, "im_channel_invite_id", map);
        HashMap<String, String> extraParams = liveSharePackage.a.getExtraParams();
        if (extraParams == null) {
            extraParams = new HashMap<>();
        }
        map.putAll(extraParams);
        Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(liveSharePackage.getExtras().getString("ecom_share_track_params", ""), liveSharePackage.getItemType());
        if (mapLIZ != null) {
            map.putAll(mapLIZ);
        }
        map.put("share_platform", "share_qrcode");
        String strValueOf = String.valueOf(liveSharePackage.a.getEpisodeId());
        HashMap<String, String> activityInfo = liveSharePackage.a.getActivityInfo();
        if (activityInfo == null) {
            activityInfo = new HashMap<>();
        }
        return new QrCodeMessageV2(-1, strValueOf, 0, map, activityInfo, liveSharePackage.a.getShareSceneConfigName());
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return LIZ.get(0).LIZ(config);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return LIZ.get(0).LIZLLL(config);
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        HashMap<? extends String, ? extends String> map = new HashMap<>();
        String string = sharePackage.getExtras().getString("live_id");
        String str = "";
        if (string == null) {
            string = "";
        }
        map.put("anchor_id", string);
        String string2 = sharePackage.getExtras().getString("user_type");
        if (string2 == null) {
            string2 = "";
        }
        map.put("use_type", string2);
        String string3 = sharePackage.getExtras().getString("request_id");
        if (string3 == null) {
            string3 = "";
        }
        map.put("request_id", string3);
        String string4 = sharePackage.getExtras().getString("previous_page");
        if (string4 == null) {
            string4 = "";
        }
        map.put("previous_page", string4);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String string5 = sharePackage.getExtras().getString("live_id");
        if (string5 != null) {
            str = string5;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", str);
        eventMapBuilderNewBuilder.appendParam("platform", "scan");
        eventMapBuilderNewBuilder.appendParam(map);
        eventMapBuilderNewBuilder.appendParam("qr_code_type", "shaped");
        eventMapBuilderNewBuilder.appendParam("enter_from", "live_page");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_qr_code", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.VsQrCodeParams", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.VsQrCodeParams", "onClickMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        int i;
        String strRelease;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LiveSharePackage liveSharePackage = (LiveSharePackage) sharePackage;
        boolean zLIZ = C1084620eDp.LIZ(C1280360jJX.LIZIZ(context));
        if (zLIZ) {
            i = R.style.__res_0x7f120ce2;
        } else {
            i = R.style.__res_0x7f120ae7;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        String string = liveSharePackage.getExtras().getString("author_name");
        String str = "";
        if (string == null) {
            string = "";
        }
        sb.append(string);
        String strRelease2 = StringBuilderCache.release(sb);
        Bundle extras = liveSharePackage.getExtras();
        ShareParams live = liveSharePackage.a;
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(live, "live");
        if (live.getCurrentPeriod() == null) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(live.getCurrentPeriod());
            sb2.append(' ');
            strRelease = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        String string2 = extras.getString("room_title");
        if (string2 != null) {
            str = string2;
        }
        sb3.append(str);
        return new QrShowInfo(i, null, zLIZ, strRelease2, StringBuilderCache.release(sb3), null, null, 406);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        String str;
        HashMap<? extends String, ? extends String> map;
        String str2;
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String strValueOf = String.valueOf(1);
        String string = sharePackage.getExtras().getString("previous_page");
        String str3 = "";
        if (string == null) {
            string = "";
        }
        if (Intrinsics.areEqual(strValueOf, string)) {
            str = "vs_livesdk_qr_code_save";
        } else {
            str = "vs_video_qr_code_save";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        String string2 = sharePackage.getExtras().getString("vs_room_log_params");
        if (string2 == null) {
            string2 = "";
        }
        if (TextUtils.isEmpty(string2)) {
            map = null;
        } else {
            map = (HashMap) GsonProtectorUtils.fromJson(GsonUtil.getGson(), string2, new TypeToken<HashMap<String, String>>() { // from class: X.08BD
            }.getType());
            if (map == null) {
                map = new HashMap<>();
            }
            map.put("is_vs", ProfileManager.VERSION);
        }
        eventMapBuilder.appendParam(map);
        String string3 = sharePackage.getExtras().getString("previous_page");
        if (string3 == null) {
            string3 = "";
        }
        eventMapBuilder.appendParam("enter_from", string3);
        eventMapBuilder.appendParam("enter_method", "click_qr_code");
        if (Intrinsics.areEqual(channelKey, "save_local")) {
            str2 = LiveAudienceAvatarConfig.DEFAULT;
        } else {
            str2 = channelKey;
        }
        eventMapBuilder.appendParam("platform", str2);
        eventMapBuilder.appendParam("share_mode", "shaped_qr_code");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.VsQrCodeParams", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.VsQrCodeParams", "mobChannelFinish", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
        CrashlyticsWrapper.log(4, "BaseQRCodeShareDialog", O.C("CommonQrShareDialog save Qr to img, platform: ", channelKey));
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        String string4 = sharePackage.getExtras().getString("previous_page");
        if (string4 != null) {
            str3 = string4;
        }
        qrCodeSaveEvent.LJIJJ = str3;
        qrCodeSaveEvent.LJIJJLI = channelKey;
        qrCodeSaveEvent.LJIL = "shaped";
        qrCodeSaveEvent.LJJ = "click_qr_code";
        qrCodeSaveEvent.post();
    }

    public final void LJJI(Bundle extras, String key, HashMap metaParams) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(metaParams, "metaParams");
        Object obj = extras.get(key);
        if (!(obj instanceof String) || obj == null) {
            obj = "";
        }
        metaParams.put(key, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.ss.android.ugc.aweme.share.qrcode.CommonHorQrCodeDialog] */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        CommonVerQrCodeDialog commonVerQrCodeDialog;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LiveSharePanelParams.INSTANCE.getClass();
        InterfaceC1094520eTn interfaceC1094520eTn = LiveSharePanelParams.LIZ.get(0);
        if (config.getQrShowInfo().d) {
            commonVerQrCodeDialog = new CommonHorQrCodeDialog(config.getContext(), config, c1090390eN8);
        } else {
            commonVerQrCodeDialog = new CommonVerQrCodeDialog(config.getContext(), config, interfaceC1094520eTn.LIZIZ(), c1090390eN8);
        }
        config.getDymModel().setDialog(commonVerQrCodeDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonVerQrCodeDialog);
        c1090390eN8.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        List<InterfaceC1094520eTn> list = LIZ;
        list.get(0).LJ(i, config);
        if (!z) {
            return;
        }
        list.get(0).LIZJ(true, config);
        InterfaceC1094340eTV dialog = config.getDymModel().getDialog();
        if (dialog != null) {
            dialog.anim(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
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
            LIZ.get(0).LIZJ(false, config);
        }
    }
}
