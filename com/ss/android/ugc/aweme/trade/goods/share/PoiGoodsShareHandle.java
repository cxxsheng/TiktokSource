package com.ss.android.ugc.aweme.trade.goods.share;

import X.AbstractC20673315oG;
import X.C0BEH;
import X.C1002310c54;
import X.C1081320e8V;
import X.C1280360jJX;
import X.C20653915l8;
import X.C20657215lf;
import X.C20662215mT;
import X.C20682115pg;
import X.C20686815qR;
import X.C20687115qU;
import X.C20687315qW;
import X.C3067010s;
import X.InterfaceC1093650eSO;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.setting.model.WebShareModeOrder;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewTag;
import com.ss.android.ugc.aweme.trade.goods.share.qrcode.PoiGoodsQrCodeParams;
import com.ss.android.ugc.aweme.web.share.model.WebShareInfo;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiGoodsShareHandle {
    public static final /* synthetic */ int LIZ = 0;

    public static CommandSharePlatformChannel LIZJ(IntentChannel intentChannel, GoodsSharePackage goodsSharePackage) {
        return new CommandSharePlatformChannel(45, goodsSharePackage, intentChannel, (C20662215mT) null, GoodsShareCommandParams.INSTANCE);
    }

    public static final class JsbShareImChannel extends ForwardChannel {
        public final GoodsSharePackage b;
        public final String c;
        public final BaseCommonJavaMethod.IReturn d;
        public final ITipParams e;

        @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
        public final boolean LJI(Context context, AbstractC20673315oG content) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(context, "context");
            C20682115pg.LIZ(C1280360jJX.LIZIZ(context), this.b, this.c, this.d, this.e);
            return true;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JsbShareImChannel(InterfaceC1094210eTI channel, GoodsSharePackage sharePackage, ITipParams iTipParams) {
            super(channel);
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            this.b = sharePackage;
            this.c = null;
            this.d = null;
            this.e = iTipParams;
        }
    }

    public static void LIZ(Activity activity, C20687315qW infoWrapper, Map map, String str, String traceSessionId, ITipParams iTipParams, JSONObject jSONObject) {
        Map mapEmptyMap = map;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(infoWrapper, "infoWrapper");
        Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
        C20687115qU c20687115qU = infoWrapper.LIZ;
        WebShareInfo webShareInfo = new WebShareInfo(c20687115qU.LJ(), c20687115qU.LIZ(), c20687115qU.LIZIZ(), c20687115qU.LJFF(), "", "", null, "");
        String strOptString = null;
        FrescoHelper.LJIJJ(webShareInfo.getImage(), null);
        String strLIZJ = c20687115qU.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        GoodsSharePackage goodsSharePackageLIZJ = C20686815qR.LIZJ(activity, webShareInfo, strLIZJ, infoWrapper, mapEmptyMap, str, traceSessionId, jSONObject);
        SharePanelConfig.Builder builder = new SharePanelConfig.Builder();
        builder.supportIm(!IMProxy.get().isImReduction());
        if (!IMProxy.get().isImReduction()) {
            ShareDependService.LIZ.getClass();
            ImChannel imChannelLJJJI = C1081320e8V.LIZ().LJJJI(goodsSharePackageLIZJ, "", -1, null);
            Intrinsics.checkNotNull(imChannelLJJJI);
            builder.addChannel(new JsbShareImChannel(imChannelLJJJI, goodsSharePackageLIZJ, iTipParams));
        }
        builder.setTipsParams(iTipParams);
        builder.sharePackage(goodsSharePackageLIZJ);
        builder.addChannel(LIZJ(new WechatChannel(), goodsSharePackageLIZJ));
        builder.addChannel(LIZJ(new WechatMomentChannel(), goodsSharePackageLIZJ));
        builder.addChannel(LIZJ(new QQChannel(), goodsSharePackageLIZJ));
        builder.addChannel(LIZJ(new QzoneChannel(), goodsSharePackageLIZJ));
        builder.addChannel(LIZJ(new WeiboChannel(activity, null, 2, null), goodsSharePackageLIZJ));
        builder.shareTitle(R.string.__res_0x7f1181c2);
        builder.cancelTitle(R.string.__res_0x7f110cca);
        builder.channelComparator(new WebShareModeOrder(infoWrapper.LIZ.LIZLLL()));
        builder.hideNotInstalledChannel(true);
        String str2 = infoWrapper.LIZLLL;
        if (str2 != null && str2.length() != 0) {
            builder.addSheetAction(new C20657215lf(infoWrapper.LIZLLL));
        }
        builder.addSheetAction(new C20653915l8(goodsSharePackageLIZJ));
        if (C3067010s.LIZ() && goodsSharePackageLIZJ.a != null) {
            builder.addSheetAction(new QrCodeSharePlatformAction(45, goodsSharePackageLIZJ, null, PoiGoodsQrCodeParams.INSTANCE));
        }
        builder.banChannel("qzone");
        builder.setBottomOfTitleViewTag(SharePanelBottomOfTitleViewTag.LIFE_SERVICE);
        final InterfaceC1093650eSO interfaceC1093650eSO = infoWrapper.LJI;
        builder.listener(new InterfaceC1093650eSO() { // from class: X.0eSN
            @Override // X.InterfaceC1093650eSO
            public final void LIZ(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                InterfaceC1093650eSO interfaceC1093650eSO2 = interfaceC1093650eSO;
                if (interfaceC1093650eSO2 != null) {
                    interfaceC1093650eSO2.LIZ(context, sharePackage);
                }
            }

            @Override // X.InterfaceC1093650eSO
            public final void LIZIZ(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                InterfaceC1093650eSO interfaceC1093650eSO2 = interfaceC1093650eSO;
                if (interfaceC1093650eSO2 != null) {
                    interfaceC1093650eSO2.LIZIZ(context, sharePackage);
                }
            }

            @Override // X.InterfaceC1093650eSO
            public final void LIZLLL(SheetAction action, SharePackage sharePackage, Context context) {
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                InterfaceC1093650eSO interfaceC1093650eSO2 = interfaceC1093650eSO;
                if (interfaceC1093650eSO2 != null) {
                    interfaceC1093650eSO2.LIZLLL(action, sharePackage, context);
                }
            }

            @Override // X.InterfaceC1093660eSP
            public final void LIZJ(InterfaceC1094210eTI channel, boolean z, SharePackage sharePackage, Context context) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(context, "context");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "h5_page");
                eventMapBuilderNewBuilder.appendParam("platform", channel.key());
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("h5_share", mapBuilder);
                InterfaceC1093650eSO interfaceC1093650eSO2 = interfaceC1093650eSO;
                if (interfaceC1093650eSO2 != null) {
                    interfaceC1093650eSO2.LIZJ(channel, z, sharePackage, context);
                }
            }
        });
        ShareDependService.LIZ.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C1081320e8V.LIZ().LJIIIIZZ(activity, builder.build(), R.style.__res_0x7f120718));
        if (jSONObject != null) {
            strOptString = jSONObject.optString("log_params");
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        C0BEH.LIZIZ(mapEmptyMap, eventMapBuilder);
        C0BEH.LIZIZ(PoiMobUtils.LIZ(strOptString), eventMapBuilder);
        eventMapBuilder.appendParam("platform", "copy");
        eventMapBuilder.appendParam("share_mode", "normal_share");
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_share_show", mapBuilder);
    }
}
