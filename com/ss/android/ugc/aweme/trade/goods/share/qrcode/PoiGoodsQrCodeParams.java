package com.ss.android.ugc.aweme.trade.goods.share.qrcode;

import X.C0BEH;
import X.C1090390eN8;
import X.C20650815kd;
import X.C20652715kw;
import X.C20662215mT;
import X.InterfaceC1094340eTV;
import X.InterfaceC1094520eTn;
import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.CommonVerQrCodeDialog;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.trade.goods.entity.GroupbuyCoverUrl;
import com.ss.android.ugc.aweme.trade.goods.entity.QrCodeShareInfo;
import com.ss.android.ugc.aweme.trade.goods.share.GoodsSharePackage;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiGoodsQrCodeParams extends ShareQrCodeParams {
    public static final PoiGoodsQrCodeParams INSTANCE = new PoiGoodsQrCodeParams();
    public static final List<InterfaceC1094520eTn> LIZ = CollectionsKt__CollectionsJVMKt.listOf(PoiGoodsQrCodeView.LIZ);

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        GoodsSharePackage goodsSharePackage;
        String url;
        QrCodeShareInfo qrCodeShareInfo;
        List<GroupbuyCoverUrl> covers;
        GroupbuyCoverUrl groupbuyCoverUrl;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (sharePackage instanceof GoodsSharePackage) {
            goodsSharePackage = (GoodsSharePackage) sharePackage;
        } else {
            goodsSharePackage = null;
        }
        if (goodsSharePackage == null || (qrCodeShareInfo = goodsSharePackage.a) == null || (covers = qrCodeShareInfo.getCovers()) == null || (groupbuyCoverUrl = covers.get(0)) == null || (url = groupbuyCoverUrl.getUrl()) == null) {
            url = "";
        }
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(new C20650815kd(CollectionsKt__CollectionsJVMKt.listOf(url)), Integer.valueOf(R.id.k92)), TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.ll8)));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x007c A[Catch: Exception -> 0x00b0, TryCatch #0 {Exception -> 0x00b0, blocks: (B:45:0x007c, B:46:0x0081, B:42:0x0070, B:44:0x0076), top: B:62:0x0070 }] */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.share.config.QrCodeMessage LJIIJ(com.ss.android.ugc.aweme.sharer.ui.SharePackage r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.share.qrcode.PoiGoodsQrCodeParams.LJIIJ(com.ss.android.ugc.aweme.sharer.ui.SharePackage):com.ss.android.ugc.aweme.share.config.QrCodeMessage");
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

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        String spuName;
        GoodsSharePackage goodsSharePackage;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        QrCodeShareInfo qrCodeShareInfo = null;
        if ((sharePackage instanceof GoodsSharePackage) && (goodsSharePackage = (GoodsSharePackage) sharePackage) != null) {
            qrCodeShareInfo = goodsSharePackage.a;
        }
        if (qrCodeShareInfo == null || (spuName = qrCodeShareInfo.getSpuName()) == null) {
            spuName = "";
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("spu_info", qrCodeShareInfo);
        return new QrShowInfo(0, null, false, spuName, null, null, bundle, 223);
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        GoodsSharePackage goodsSharePackage;
        String str;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if ((sharePackage instanceof GoodsSharePackage) && (goodsSharePackage = (GoodsSharePackage) sharePackage) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("platform", "qr_code");
            String str2 = goodsSharePackage.d;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("life_share_ext", str2);
            Map<String, String> map = goodsSharePackage.b;
            if (map != null && (str = map.get("poi_enter_id")) != null) {
                str3 = str;
            }
            eventMapBuilderNewBuilder.appendParam("poi_enter_id", str3);
            C0BEH.LIZIZ(PoiMobUtils.LJIIJJI(sharePackage), eventMapBuilderNewBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_poi_goods", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.trade.goods.share.qrcode.PoiGoodsQrCodeParams", "com.ss.android.ugc.aweme.trade.goods.share.qrcode.PoiGoodsQrCodeParams", "onClickMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIIZILJ(SharePackage sharePackage, String channelKey) {
        GoodsSharePackage goodsSharePackage;
        String str;
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if ((sharePackage instanceof GoodsSharePackage) && (goodsSharePackage = (GoodsSharePackage) sharePackage) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("platform", channelKey);
            String str2 = goodsSharePackage.d;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("life_share_ext", str2);
            Map<String, String> map = goodsSharePackage.b;
            if (map != null && (str = map.get("poi_enter_id")) != null) {
                str3 = str;
            }
            eventMapBuilderNewBuilder.appendParam("poi_enter_id", str3);
            C0BEH.LIZIZ(PoiMobUtils.LJIIJJI(sharePackage), eventMapBuilderNewBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_poi_goods", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.trade.goods.share.qrcode.PoiGoodsQrCodeParams", "com.ss.android.ugc.aweme.trade.goods.share.qrcode.PoiGoodsQrCodeParams", "mobChannelClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        CommonVerQrCodeDialog commonVerQrCodeDialog = new CommonVerQrCodeDialog(config.getContext(), config, LIZ.get(0).LIZIZ(), c1090390eN8);
        config.getDymModel().setDialog(commonVerQrCodeDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonVerQrCodeDialog);
        c1090390eN8.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (z) {
            LIZ.get(0).LIZJ(false, config);
        }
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
}
