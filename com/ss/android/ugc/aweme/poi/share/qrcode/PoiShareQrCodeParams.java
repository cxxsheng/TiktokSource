package com.ss.android.ugc.aweme.poi.share.qrcode;

import X.C1002310c54;
import X.C1017620cTl;
import X.C1027220cjF;
import X.C1081320e8V;
import X.C1090390eN8;
import X.C160M;
import X.C20650815kd;
import X.C20652715kw;
import X.C20662215mT;
import X.InterfaceC1094340eTV;
import android.app.Activity;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.share.PoiSharePackage;
import com.ss.android.ugc.aweme.poi.share.qrcode.lynx.PoiLynxQrCodeDialog;
import com.ss.android.ugc.aweme.poi.share.qrcode.lynx.PoiLynxQrCodeView;
import com.ss.android.ugc.aweme.poi.share.qrcode.lynx.ShareTemplateView;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.CommonVerQrCodeDialog;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ttm.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiShareQrCodeParams extends ShareQrCodeParams {
    public static final PoiShareQrCodeParams INSTANCE = new PoiShareQrCodeParams();

    public static boolean LJJI(SharePackage sharePackage) {
        PoiSharePackage poiSharePackage;
        C1017620cTl c1017620cTl;
        if ((sharePackage instanceof PoiSharePackage) && (poiSharePackage = (PoiSharePackage) sharePackage) != null && (c1017620cTl = poiSharePackage.c) != null) {
            return c1017620cTl.LIZ;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (LJJI(sharePackage)) {
            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ, 0));
        }
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.ll8)));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        PoiSharePackage poiSharePackage;
        PoiStruct poiStruct;
        String str;
        String str2;
        PoiSharePackage poiSharePackage2;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        boolean z = sharePackage instanceof PoiSharePackage;
        PoiBundle poiBundle = null;
        if (z && (poiSharePackage = (PoiSharePackage) sharePackage) != null && (poiStruct = poiSharePackage.a) != null) {
            if (z && (poiSharePackage2 = (PoiSharePackage) sharePackage) != null) {
                poiBundle = poiSharePackage2.b;
            }
            HashMap map = new HashMap();
            map.put("request_params", sharePackage.getExtras().getString("share_business_ext", "{}"));
            String string = sharePackage.getExtras().getString("life_share_ext");
            if (string != null) {
                map.put("life_share_ext", string);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str3 = "";
                if (poiBundle == null || (str = poiBundle.bizCode) == null) {
                    str = "";
                }
                linkedHashMap.put("biz_code", str);
                if (poiBundle != null && (str2 = poiBundle.backendType) != null) {
                    str3 = str2;
                }
                linkedHashMap.put("poi_backend_type", str3);
                map.put("qrcode_query", FormatExtensionKtKt.toJSONString(linkedHashMap));
                return new QrCodeMessageV2(7, poiStruct.poiId, 0, map, new HashMap(), null);
            }
            return new QrCodeMessageV2(7, poiStruct.poiId, 0, new HashMap(), new HashMap(), null);
        }
        return new QrCodeMessageV2(-1, "", 0, new HashMap(), new HashMap(), null);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        ShareTemplateView shareTemplateView;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (LJJI(sharePackage)) {
            WeakReference<ShareTemplateView> weakReference = PoiLynxQrCodeView.LIZ;
            if (weakReference != null && (shareTemplateView = weakReference.get()) != null) {
                return shareTemplateView.getSelectView();
            }
            return null;
        }
        return ShareUtilImpl.LJJJLIIL().LIZ(config);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        qrCodeSaveEvent.LJIJJ = "";
        qrCodeSaveEvent.LJIJJLI = channelKey;
        qrCodeSaveEvent.LJIL = "shaped";
        qrCodeSaveEvent.LJJ = "click_qr_code";
        qrCodeSaveEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        PoiSharePackage poiSharePackage;
        PoiStruct poiStruct;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if ((sharePackage instanceof PoiSharePackage) && (poiSharePackage = (PoiSharePackage) sharePackage) != null && (poiStruct = poiSharePackage.a) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(poiStruct.poiName);
            String strRelease = StringBuilderCache.release(sb);
            ShareDependService.LIZ.getClass();
            return new QrShowInfo(0, null, false, strRelease, C1081320e8V.LIZ().LJIJJLI(context, poiStruct), null, null, 415);
        }
        return new QrShowInfo(0, null, false, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        PoiSharePackage poiSharePackage;
        C1017620cTl c1017620cTl;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (LJJI(sharePackage)) {
            if (!(sharePackage instanceof PoiSharePackage) || (poiSharePackage = (PoiSharePackage) sharePackage) == null || (c1017620cTl = poiSharePackage.c) == null) {
                return null;
            }
            String str = c1017620cTl.LIZIZ;
            ShareTemplateView shareTemplateView = new ShareTemplateView(config.getContext());
            Activity context = config.getContext();
            c1017620cTl.LIZLLL = UnitUtils.px2dp(ScreenUtils.getFullScreenHeight(context) - DeviceUtils.getNavigationBarHeight(context)) - 183;
            Intrinsics.checkNotNull(str);
            shareTemplateView.LJJ(c1017620cTl, str);
            PoiLynxQrCodeView.LIZ = new WeakReference<>(shareTemplateView);
            return shareTemplateView;
        }
        return ShareUtilImpl.LJJJLIIL().LIZLLL(config);
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        PoiSharePackage poiSharePackage;
        PoiStruct poiStruct;
        String productType;
        String str;
        String productBizline;
        String str2;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String lifeShareExt = null;
        if ((sharePackage instanceof PoiSharePackage) && (poiSharePackage = (PoiSharePackage) sharePackage) != null && (poiStruct = poiSharePackage.a) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("poi_id", poiStruct.poiId);
            eventMapBuilderNewBuilder.appendParam("platform", "scan");
            eventMapBuilderNewBuilder.appendParam("qr_code_type", "shaped");
            eventMapBuilderNewBuilder.appendParam("enter_from", sharePackage.getExtras().getString("enter_from"));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_qr_code", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.poi.share.qrcode.PoiShareQrCodeParams", "com.ss.android.ugc.aweme.poi.share.qrcode.PoiShareQrCodeParams", "onClickMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
            PoiBundle poiBundle = ((PoiSharePackage) sharePackage).b;
            Map mapLJIJI = PoiMobUtils.LJIJI(AppMonitor.INSTANCE.getCurrentActivity(), poiBundle, "share_poi");
            HashMap map = new HashMap();
            String str3 = "poi_page";
            map.put("enter_from", "poi_page");
            if (poiBundle != null && (str2 = poiBundle.from) != null) {
                str3 = str2;
            }
            map.put("previous_page", str3);
            String str4 = poiStruct.poiId;
            String str5 = "";
            if (str4 == null) {
                str4 = "";
            }
            map.put("poi_id", str4);
            map.put("platform", "qr_code");
            map.put("share_mode", "shaped_qr_code");
            map.put("enter_method", "click_qr_code");
            PoiExtJsonStruct poiExtJsonStruct = poiStruct.poiJsonStruct;
            if (poiExtJsonStruct == null || (productType = poiExtJsonStruct.getProductType()) == null) {
                productType = "";
            }
            map.put("product_type", productType);
            PoiExtJsonStruct poiExtJsonStruct2 = poiStruct.poiJsonStruct;
            if (poiExtJsonStruct2 != null && (productBizline = poiExtJsonStruct2.getProductBizline()) != null) {
                str5 = productBizline;
            }
            map.put("product_bizline", str5);
            map.put("poi_backend_type", poiStruct.getBackendTypeCode());
            if (C160M.LIZIZ(poiStruct)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("poi_device_samecity", str);
            if (mapLJIJI != null) {
                map.putAll(mapLJIJI);
            }
            String string = sharePackage.getExtras().getString("life_share_ext");
            if (string == null) {
                ShareInfo shareInfo = poiStruct.shareInfo;
                if (shareInfo != null) {
                    lifeShareExt = shareInfo.getLifeShareExt();
                }
            } else {
                lifeShareExt = string;
            }
            map.putAll(PoiMobUtils.LJIIZILJ(lifeShareExt));
            map.putAll(PoiMobUtils.LJIIJJI(sharePackage));
            C1002310c54.LIZJ("share_poi", map);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIIZILJ(SharePackage sharePackage, String channelKey) {
        PoiSharePackage poiSharePackage;
        PoiStruct poiStruct;
        String str;
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String lifeShareExt = null;
        if ((sharePackage instanceof PoiSharePackage) && (poiSharePackage = (PoiSharePackage) sharePackage) != null && (poiStruct = poiSharePackage.a) != null) {
            C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(sharePackage.getExtras().getString("ecom_share_track_params"), sharePackage.getItemType(), channelKey, "qr_code", sharePackage.getExtras().getString("enter_from"), null);
            String string = sharePackage.getExtras().getString("life_share_ext");
            if (string == null) {
                ShareInfo shareInfo = poiStruct.shareInfo;
                if (shareInfo != null) {
                    lifeShareExt = shareInfo.getLifeShareExt();
                }
            } else {
                lifeShareExt = string;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("poi_id", poiStruct.poiId);
            eventMapBuilderNewBuilder.appendParam("enter_from", sharePackage.getExtras().getString("enter_from"));
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_qr_code");
            eventMapBuilderNewBuilder.appendParam("platform", channelKey);
            eventMapBuilderNewBuilder.appendParam("share_mode", "shaped_qr_code");
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) PoiMobUtils.LJIIZILJ(lifeShareExt));
            eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiStruct.getBackendTypeCode());
            if (C160M.LIZIZ(poiStruct)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_poi", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.poi.share.qrcode.PoiShareQrCodeParams", "com.ss.android.ugc.aweme.poi.share.qrcode.PoiShareQrCodeParams", "mobChannelClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.ss.android.ugc.aweme.poi.share.qrcode.lynx.PoiLynxQrCodeDialog] */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        CommonVerQrCodeDialog commonVerQrCodeDialog;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (LJJI(sharePackage)) {
            commonVerQrCodeDialog = new PoiLynxQrCodeDialog(config.getContext(), config, 12, c1090390eN8);
        } else {
            commonVerQrCodeDialog = new CommonVerQrCodeDialog(config.getContext(), config, 12, c1090390eN8);
        }
        config.getDymModel().setDialog(commonVerQrCodeDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonVerQrCodeDialog);
        c1090390eN8.LIZJ();
        if (config.getQrShowInfo().j) {
            commonVerQrCodeDialog.anim(true);
        }
        commonVerQrCodeDialog.setDismissListener(new ALambdaS854S0100000_23(sharePackage, 429));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (LJJI(sharePackage)) {
            if (!config.getQrShowInfo().k) {
                DmtToast.makeNeutralToast(config.getContext(), R.string.__res_0x7f1169eb).show();
            }
            config.getQrShowInfo().setQrDataLoadFinish(false);
        } else if (z) {
            ShareUtilImpl.LJJJLIIL().LIZJ(false, config);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (LJJI(sharePackage)) {
            PoiLynxQrCodeView.LIZ(config, sharePackage);
            return;
        }
        ShareUtilImpl.LJJJLIIL().LJJJJLL(config);
        if (!z) {
            return;
        }
        ShareUtilImpl.LJJJLIIL().LIZJ(true, config);
        InterfaceC1094340eTV dialog = config.getDymModel().getDialog();
        if (dialog != null) {
            dialog.anim(true);
        }
    }
}
