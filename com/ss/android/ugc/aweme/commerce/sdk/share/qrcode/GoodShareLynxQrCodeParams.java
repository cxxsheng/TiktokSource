package com.ss.android.ugc.aweme.commerce.sdk.share.qrcode;

import X.C1027220cjF;
import X.C1027390cjW;
import X.C1027810ckC;
import X.C1028520clL;
import X.C1090390eN8;
import X.C20650815kd;
import X.C20652715kw;
import X.C20653215l1;
import X.C20653415l3;
import X.C20662215mT;
import Y.ADListenerS722S0100000_42;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.sdk.helper.ECommerceLogUtil;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.AnchorV3GoodSharePackage;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.LocalQrChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.QQChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.QzoneChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.WechatChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.WechatMomentChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.WeiboChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter.GoodQrCodeView;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter.GoodShareQrTemplateView;
import com.ss.android.ugc.aweme.commerce.service.models.BaseDetailPromotion;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class GoodShareLynxQrCodeParams extends ShareQrCodeParams {
    public static final GoodShareLynxQrCodeParams INSTANCE = new GoodShareLynxQrCodeParams();
    public static final String LIZ = "GoodShareLynxQrCodeParams";

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        GoodQrCodeView.LIZ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ, 0));
    }

    public final String LJJI(SharePackage sharePackage) {
        return C20653415l3.LIZ(sharePackage.getExtras().getString("user_id"), sharePackage.getExtras().getString("promotion_id"), sharePackage.getExtras().getString("product_id"), sharePackage.getExtras().getString("aweme_id"));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) throws JSONException {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        HashMap mapLIZ = C1028520clL.LIZ(sharePackage);
        if (!mapLIZ.isEmpty()) {
            return new QrCodeMessageV2(20, LJJI(sharePackage), 0, mapLIZ, new HashMap(), null);
        }
        String strLJJI = LJJI(sharePackage);
        long j = sharePackage.getExtras().getLong("promotion_source", BaseDetailPromotion.SourceType.UNKNOWN.getType());
        HashMap map = new HashMap();
        map.put("ecom_share_secret_params", "page_detail");
        String string = sharePackage.getExtras().getString("sec_user_id");
        if (string == null) {
            string = "";
        }
        map.put("sec_uid", string);
        String string2 = sharePackage.getExtras().getString("meta_param");
        if (string2 == null) {
            string2 = "";
        }
        JSONObject jSONObjectLIZLLL = C1027390cjW.LIZLLL(C1027810ckC.LIZ(string2, "scan_qr"));
        jSONObjectLIZLLL.put("promotion_source", j);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL);
        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        map.put("goods_meta_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.AnchorV3GoodSharePackage");
        String string3 = ((AnchorV3GoodSharePackage) sharePackage).a.getString("share_extra_info");
        if (string3 == null) {
            string3 = "";
        }
        map.put("share_extra_info", string3);
        map.put("request_page", String.valueOf(sharePackage.getExtras().getInt("request_page", 1)));
        String string4 = sharePackage.getExtras().getString("request_additions");
        if (string4 == null) {
            string4 = "";
        }
        map.put("request_additions", string4);
        String string5 = sharePackage.getExtras().getString("channel_id");
        if (string5 == null) {
            string5 = "";
        }
        map.put("channel_id", string5);
        map.put("channel_type", String.valueOf(sharePackage.getExtras().getInt("channel_type", 0)));
        if (C1027220cjF.LIZIZ().getShareService().LJFF()) {
            String string6 = sharePackage.getExtras().getString("bcm");
            if (string6 == null) {
                string6 = "";
            }
            map.put("bcm", string6);
        }
        String string7 = sharePackage.getExtras().getString("ngroup_buy_token");
        if (string7 == null) {
            string7 = "";
        }
        map.put("ngroup_buy_token", string7);
        String string8 = sharePackage.getExtras().getString("benefit_group_info");
        if (string8 == null) {
            string8 = "";
        }
        map.put("share_group_info", string8);
        Map<String, String> mapLIZ2 = C1027220cjF.LIZIZ().getShareService().LIZ(sharePackage.getExtras().getString("ecom_share_track_params", ""), sharePackage.getItemType());
        Intrinsics.checkNotNull(mapLIZ2);
        map.putAll(mapLIZ2);
        return new QrCodeMessageV2(20, strLJJI, 0, map, new HashMap(), null);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return GoodQrCodeView.LIZIZ(config, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        GoodShareQrTemplateView goodShareQrTemplateView;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        WeakReference<GoodShareQrTemplateView> weakReference = GoodQrCodeView.LIZ;
        if (weakReference != null && (goodShareQrTemplateView = weakReference.get()) != null) {
            return goodShareQrTemplateView.LJJI(sharePackage);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        super.LJIJ(sharePackage, channelKey);
        GoodQrCodeView.LIZ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIIZILJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ECommerceLogUtil.INSTANCE.dForCommentScene(LIZ, " mobChannelClick()");
        C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(sharePackage.getExtras().getString("ecom_share_track_params"), sharePackage.getItemType(), channelKey, "qr_code", null, null);
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        try {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(sharePackage.getExtras().getString("btm_page_id"));
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c26271.d28462", pageFinderVia);
            Intrinsics.checkNotNull(mapCreateReportParams, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            C20653215l1 c20653215l1 = new C20653215l1();
            c20653215l1.LJI = sharePackage.getExtras().getString("author_id");
            c20653215l1.LJFF = sharePackage.getExtras().getString("promotion_id");
            c20653215l1.LJIIIIZZ = String.valueOf(sharePackage.getExtras().getLong("promotion_source", -1L));
            c20653215l1.LJIILIIL = "2";
            c20653215l1.LJIILL = sharePackage.getExtras().getString("carrier_source");
            if (!mapCreateReportParams.isEmpty()) {
                c20653215l1.LIZ(mapCreateReportParams);
            }
            c20653215l1.LJI();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.qr.goo41", "oclm", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ECommerceLogUtil.INSTANCE.dForCommentScene(LIZ, "startShare");
        return new QrShowInfo(0, CollectionsKt__CollectionsKt.mutableListOf(new DecorateQrChannel(new WechatChannelNewStyle()), new DecorateQrChannel(new WechatMomentChannelNewStyle()), new DecorateQrChannel(new QQChannelNewStyle()), new DecorateQrChannel(new QzoneChannelNewStyle()), new DecorateQrChannel(new WeiboChannelNewStyle(0)), new LocalQrChannelNewStyle()), false, sharePackage.getTitle(), C20653415l3.LIZIZ(sharePackage.getExtras().getLong("price")).toString(), null, null, 411);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ECommerceLogUtil.INSTANCE.dForCommentScene(LIZ, "startShare");
        GoodsShareLynxVerQrCodeDialog goodsShareLynxVerQrCodeDialog = new GoodsShareLynxVerQrCodeDialog(config.getContext(), config, 0, c1090390eN8, sharePackage);
        config.getDymModel().setDialog(goodsShareLynxVerQrCodeDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(goodsShareLynxVerQrCodeDialog);
        c1090390eN8.LIZJ();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(goodsShareLynxVerQrCodeDialog, new ADListenerS722S0100000_42(sharePackage, 23));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        GoodQrCodeView.LIZJ(config, sharePackage);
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
}
