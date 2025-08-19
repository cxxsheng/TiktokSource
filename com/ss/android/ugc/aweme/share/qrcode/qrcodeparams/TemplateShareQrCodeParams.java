package com.ss.android.ugc.aweme.share.qrcode.qrcodeparams;

import X.C1090390eN8;
import X.C1HGI;
import X.C20647215k3;
import X.C20650815kd;
import X.C20652715kw;
import X.C20662215mT;
import X.InterfaceC1094340eTV;
import android.app.Activity;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.CommonVerQrCodeDialog;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.improve.pkg.TemplateSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class TemplateShareQrCodeParams extends ShareQrCodeParams {
    public static final TemplateShareQrCodeParams INSTANCE = new TemplateShareQrCodeParams();

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.ll8)));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        TemplateSharePackage templateSharePackage;
        TemplateResponseItem templateResponseItem;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if ((sharePackage instanceof TemplateSharePackage) && (templateSharePackage = (TemplateSharePackage) sharePackage) != null && (templateResponseItem = templateSharePackage.a) != null) {
            String strValueOf = String.valueOf(templateResponseItem.getId());
            HashMap map = new HashMap();
            map.put("mv_id", strValueOf);
            map.put("mv_type", String.valueOf(sharePackage.getExtras().getInt("mv_type", 0)));
            map.put("mv_loki_id", sharePackage.getExtras().getString("mv_loki_id", ""));
            map.put("template_source", String.valueOf(sharePackage.getExtras().getInt("template_source", 0)));
            map.put("enter_from", "template_source");
            map.put("is_from_share", ProfileManager.VERSION);
            return new QrCodeMessageV2(71, String.valueOf(templateResponseItem.getId()), 0, map, map, SharePanelScene.TEMPLATE_SHARE_PANEL.getScene());
        }
        return new QrCodeMessageV2(-1, "", 0, new HashMap(), new HashMap(), null);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return C20647215k3.LIZ.LIZ(config);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return C20647215k3.LIZ.LIZLLL(config);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        qrCodeSaveEvent.LJIJJ = "template_page";
        qrCodeSaveEvent.LJIJJLI = channelKey;
        qrCodeSaveEvent.LJIL = "shaped";
        qrCodeSaveEvent.LJJ = "click_qr_code";
        qrCodeSaveEvent.post();
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        TemplateSharePackage templateSharePackage;
        TemplateResponseItem templateResponseItem;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if ((sharePackage instanceof TemplateSharePackage) && (templateSharePackage = (TemplateSharePackage) sharePackage) != null && (templateResponseItem = templateSharePackage.a) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("mv_id", templateResponseItem.getId());
            eventMapBuilderNewBuilder.appendParam("mv_type", String.valueOf(sharePackage.getExtras().getInt("mv_type", 0)));
            eventMapBuilderNewBuilder.appendParam("platform", "qr_code");
            eventMapBuilderNewBuilder.appendParam("qr_code_type", "shaped");
            eventMapBuilderNewBuilder.appendParam("enter_from", "template_page");
            eventMapBuilderNewBuilder.appendParam("group_id", sharePackage.getExtras().getString("group_id"));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_qr_code", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.TemplateShareQrCodeParams", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.TemplateShareQrCodeParams", "onClickMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        TemplateSharePackage templateSharePackage;
        TemplateResponseItem templateResponseItem;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if ((sharePackage instanceof TemplateSharePackage) && (templateSharePackage = (TemplateSharePackage) sharePackage) != null && (templateResponseItem = templateSharePackage.a) != null) {
            return new QrShowInfo(0, null, false, templateResponseItem.getTitle(), context.getResources().getString(R.string.__res_0x7f114f89, C1HGI.LIZIZ(templateResponseItem.getUsageAmount())), null, null, 415);
        }
        return new QrShowInfo(0, null, false, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        CommonVerQrCodeDialog commonVerQrCodeDialog = new CommonVerQrCodeDialog(config.getContext(), config, 12, c1090390eN8);
        config.getDymModel().setDialog(commonVerQrCodeDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonVerQrCodeDialog);
        c1090390eN8.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (z) {
            C20647215k3.LIZ.LIZJ(false, config);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!z) {
            return;
        }
        C20647215k3.LIZ.LIZJ(true, config);
        InterfaceC1094340eTV dialog = config.getDymModel().getDialog();
        if (dialog != null) {
            dialog.anim(true);
        }
    }
}
