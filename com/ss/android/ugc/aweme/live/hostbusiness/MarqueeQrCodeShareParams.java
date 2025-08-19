package com.ss.android.ugc.aweme.live.hostbusiness;

import X.C1090390eN8;
import X.C1094350eTW;
import X.C14NO;
import X.C20650515ka;
import X.C20650815kd;
import X.C20652715kw;
import X.C20662215mT;
import X.InterfaceC1618840s7T;
import X.InterfaceC1618870s7W;
import X.InterfaceC1992507kW;
import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareSubScene;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.live.hostbusiness.MarqueeQrCodeShareParams;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.LiveShareService;
import com.ss.android.ugc.aweme.share.LocalQrChannel;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MarqueeQrCodeShareParams extends ShareQrCodeParams {
    public static final MarqueeQrCodeShareParams INSTANCE = new MarqueeQrCodeShareParams();
    public static final boolean LIZ;

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        LIZ = ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        InterfaceC1618870s7W interfaceC1618870s7W = ((C14NO) sharePackage).LIZIZ().getLiveQrCodeConfig().LJ;
        if (interfaceC1618870s7W != null) {
            C20650815kd c20650815kd = C20652715kw.LIZ;
            interfaceC1618870s7W.LJ();
            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(c20650815kd, Integer.valueOf(R.id.uj9)));
        }
        return super.LJIIIIZZ(sharePackage);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Lazy<Map<String, String>> lazy = QrCodeSharePlatformAction.f;
        ShareQrCodeParams shareQrCodeParamsLIZ = C1094350eTW.LIZ(((C14NO) sharePackage).LIZJ());
        if (shareQrCodeParamsLIZ == null) {
            return new QrCodeMessageV2(-1, "", 0, new HashMap(), new HashMap(), null);
        }
        return shareQrCodeParamsLIZ.LJIIJ(sharePackage);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJJII(SharePackage sharePackage, List list) {
        IIMService iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
        if (iIMServiceLJIILLIIL != null && iIMServiceLJIILLIIL.isImReduction()) {
            return;
        }
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.ILiveSharePackage");
        if (((C14NO) sharePackage).LIZIZ().getShareSubScene() == ShareSubScene.Unknown) {
            return;
        }
        list.add(1, new QrImChannel(sharePackage, LiveShareService.createILiveShareServicebyMonsterPlugin(false).createBaseImChannel()));
    }

    public static void LJJI(Bitmap bitmap, ShareQrcodeConfig shareQrcodeConfig) {
        Bitmap bitmap2;
        Intrinsics.checkNotNullParameter(shareQrcodeConfig, "<this>");
        if (bitmap == null) {
            Parcelable parcelable = shareQrcodeConfig.getDymModel().LJ.getParcelable("avater_bmp");
            if (!(parcelable instanceof Bitmap) || (bitmap2 = (Bitmap) parcelable) == null) {
                return;
            }
        } else {
            bitmap2 = bitmap;
        }
        View view = (View) ((LinkedHashMap) shareQrcodeConfig.getDymModel().LIZIZ).get("preview_card");
        if (view == null) {
            shareQrcodeConfig.getDymModel().LJ.putParcelable("avater_bmp", bitmap);
            return;
        }
        int width = bitmap2.getWidth();
        int iMin = Math.min((bitmap2.getWidth() * 9) / 7, bitmap2.getHeight());
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap2, 0, (bitmap2.getHeight() - iMin) / 2, width, iMin);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jr__res_0x7f0a42ab);
        if (imageView != null) {
            imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJJIFFI(SharePackage sharePackage, List list) {
        IABTestService iABTestServiceAbTestService;
        if (LIZ) {
            return;
        }
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.ILiveSharePackage");
        ShareParams shareParamsLIZIZ = ((C14NO) sharePackage).LIZIZ();
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iABTestServiceAbTestService = orNull.abTestService()) != null && iABTestServiceAbTestService.abEnableSjbShareToStory(shareParamsLIZIZ.getShareSubScene().getScene()) && shareParamsLIZIZ.getShareSubScene() != ShareSubScene.Unknown && shareParamsLIZIZ.getShareSubScene() != ShareSubScene.LiveTabMatchMember && shareParamsLIZIZ.getShareSubScene() != ShareSubScene.LiveTabMatchSituation && shareParamsLIZIZ.getShareSubScene() != ShareSubScene.LiveAfterMatch && shareParamsLIZIZ.getShareSubScene() != ShareSubScene.LivePaidPackage) {
            list.add(1, new QrDailyChannel(sharePackage, LiveShareService.createILiveShareServicebyMonsterPlugin(false).createShareDailyChannel()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        int i = config.getDymModel().LJ.getInt("page_pos", 0);
        InterfaceC1618870s7W interfaceC1618870s7W = ((C14NO) sharePackage).LIZIZ().getLiveQrCodeConfig().LJ;
        if (interfaceC1618870s7W == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("search_guide", "打开抖音到搜索页扫一扫");
        linkedHashMap.put("image_saving_guide", "保存图片到相册");
        ViewGroup viewGroupLIZJ = interfaceC1618870s7W.LIZJ(i, config.getContext(), null, linkedHashMap);
        if (viewGroupLIZJ != null) {
            interfaceC1618870s7W.LJ();
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZJ, R.id.uj9);
            if (imageView != null) {
                Map<Integer, Bitmap> map = config.getDymModel().LIZ;
                interfaceC1618870s7W.LJ();
                imageView.setImageBitmap((Bitmap) ((LinkedHashMap) map).get(Integer.valueOf(R.id.uj9)));
            }
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZJ, interfaceC1618870s7W.LJIIIZ());
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f0843cf);
            }
        }
        return viewGroupLIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(final ShareQrcodeConfig config, SharePackage sharePackage) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        int i = config.getDymModel().LJ.getInt("page_pos", 0);
        InterfaceC1618870s7W interfaceC1618870s7W = ((C14NO) sharePackage).LIZIZ().getLiveQrCodeConfig().LJ;
        if (interfaceC1618870s7W != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("search_guide", "打开抖音到搜索页扫一扫");
            linkedHashMap.put("image_saving_guide", "保存图片到相册");
            C20650515ka c20650515ka = config.LJIIIZ;
            if (!c20650515ka.LIZ) {
                c20650515ka.LIZ = true;
            }
            ViewGroup viewGroupLIZIZ = interfaceC1618870s7W.LIZIZ(i, config.getContext(), new InterfaceC1618840s7T() { // from class: X.15kc
                @Override // X.InterfaceC1618840s7T
                public final void onLoadFail() {
                    C20650515ka c20650515ka2 = config.LJIIIZ;
                    synchronized (c20650515ka2) {
                        c20650515ka2.LIZIZ = Boolean.FALSE;
                        Function0<Unit> function0 = c20650515ka2.LIZLLL;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                }

                @Override // X.InterfaceC1618840s7T
                public final void onLoadSuccess() {
                    C20650515ka c20650515ka2 = config.LJIIIZ;
                    synchronized (c20650515ka2) {
                        c20650515ka2.LIZIZ = Boolean.TRUE;
                        Function0<Unit> function0 = c20650515ka2.LIZJ;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                }

                @Override // X.InterfaceC1618840s7T
                public final void LIZ(Bitmap bitmap) {
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    MarqueeQrCodeShareParams marqueeQrCodeShareParams = MarqueeQrCodeShareParams.INSTANCE;
                    ShareQrcodeConfig shareQrcodeConfig = config;
                    marqueeQrCodeShareParams.getClass();
                    MarqueeQrCodeShareParams.LJJI(bitmap, shareQrcodeConfig);
                }
            }, linkedHashMap);
            if (viewGroupLIZIZ != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZIZ, interfaceC1618870s7W.LJIIIZ())) != null) {
                imageView.setImageResource(R.drawable.__res_0x7f0843cf);
            }
            return viewGroupLIZIZ;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        String str;
        C14NO c14no;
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
        if ((sharePackage instanceof C14NO) && (c14no = (C14NO) sharePackage) != null) {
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
            ShareParams shareParamsLIZIZ = c14no.LIZIZ();
            if (shareParamsLIZIZ != null) {
                lValueOf = Long.valueOf(shareParamsLIZIZ.getRoomId());
            }
            qrCodeSaveEvent.LJ("room_id", String.valueOf(lValueOf), InterfaceC1992507kW.LIZ);
            qrCodeSaveEvent.post();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        C14NO c14no;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if ((sharePackage instanceof C14NO) && (c14no = (C14NO) sharePackage) != null) {
            String string = sharePackage.getExtras().getString("click_button", "qr_code");
            String string2 = sharePackage.getExtras().getString("panel_type", "two_level");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("share_type", "pic");
            eventMapBuilderNewBuilder.appendParam("room_id", String.valueOf(c14no.LIZIZ().getRoomId()));
            eventMapBuilderNewBuilder.appendParam("platform", string);
            String str = "";
            eventMapBuilderNewBuilder.appendParam("share_method", c14no.LIZ().getString("qr_enter_method", ""));
            String userIdStr = c14no.LIZIZ().getUserIdStr();
            if (userIdStr != null) {
                str = userIdStr;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str);
            eventMapBuilderNewBuilder.appendParam("panel_type", string2);
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c14no.LIZIZ().getLogExtraParams());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_live", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.hostbusiness.MarqueeQrCodeShareParams", "com.ss.android.ugc.aweme.live.hostbusiness.MarqueeQrCodeShareParams", "onClickMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIIZILJ(SharePackage sharePackage, String channelKey) {
        String str;
        C14NO c14no;
        String str2;
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (Intrinsics.areEqual(channelKey, "image_icon")) {
            str = "save_local";
        } else {
            str = channelKey;
        }
        Long lValueOf = null;
        if ((sharePackage instanceof C14NO) && (c14no = (C14NO) sharePackage) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("share_type", "pic");
            eventMapBuilderNewBuilder.appendParam("panel_type", "two_level");
            if (Intrinsics.areEqual(channelKey, "image_icon")) {
                str2 = "preview";
            } else {
                str2 = "save";
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str2);
            ShareParams shareParamsLIZIZ = c14no.LIZIZ();
            if (shareParamsLIZIZ != null) {
                lValueOf = Long.valueOf(shareParamsLIZIZ.getRoomId());
            }
            eventMapBuilderNewBuilder.appendParam("room_id", String.valueOf(lValueOf));
            eventMapBuilderNewBuilder.appendParam("platform", str);
            eventMapBuilderNewBuilder.appendParam("previous_page", sharePackage.getExtras().getString("previous_page"));
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c14no.LIZIZ().getLogExtraParams());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("qr_code_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.hostbusiness.MarqueeQrCodeShareParams", "com.ss.android.ugc.aweme.live.hostbusiness.MarqueeQrCodeShareParams", "mobChannelClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        boolean z;
        boolean z2;
        List<DecorateQrChannel> listMutableListOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        QrShowInfo qrShowInfo = new QrShowInfo(0, null, false, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
        INSTANCE.getClass();
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(context) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(context) != 6 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(context) != 8) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new DecorateQrChannel(new WechatChannel()), new DecorateQrChannel(new WechatMomentChannel()), new DecorateQrChannel(new WeiboChannel(null, null, 3, null)), new DecorateQrChannel(new QQChannel()), new DecorateQrChannel(new QzoneChannel()), new LocalQrChannel(null));
        } else {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new LocalQrChannel(null), new DecorateQrChannel(new WechatChannel()), new DecorateQrChannel(new WechatMomentChannel()), new DecorateQrChannel(new QQChannel()), new DecorateQrChannel(new QzoneChannel()));
            Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.ILiveSharePackage");
            ShareParams shareParamsLIZIZ = ((C14NO) sharePackage).LIZIZ();
            if (shareParamsLIZIZ.getShareSubScene() != ShareSubScene.ReceivePaidTicket && shareParamsLIZIZ.getShareSubScene() != ShareSubScene.LivePaidTicket) {
                LJJIFFI(sharePackage, listMutableListOf);
                LJJII(sharePackage, listMutableListOf);
            } else {
                LJJII(sharePackage, listMutableListOf);
                LJJIFFI(sharePackage, listMutableListOf);
            }
        }
        Intrinsics.checkNotNullParameter(listMutableListOf, "<set-?>");
        qrShowInfo.c = listMutableListOf;
        qrShowInfo.a = R.style.__res_0x7f12073c;
        return qrShowInfo;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILLIIL(ShareQrcodeConfig config, SharePackage sharePackage, String viewType) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Activity context = config.getContext();
        if (Intrinsics.areEqual(viewType, "preview_card")) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d229c, new FrameLayout(context));
            if (!(viewInflate instanceof ViewGroup) || (viewGroup = (ViewGroup) viewInflate) == null) {
                return null;
            }
            INSTANCE.getClass();
            LJJI(null, config);
            return viewGroup;
        }
        return LJIILL(config, sharePackage);
    }
}
