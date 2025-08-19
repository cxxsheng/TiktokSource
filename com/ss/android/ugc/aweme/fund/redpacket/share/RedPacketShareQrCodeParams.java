package com.ss.android.ugc.aweme.fund.redpacket.share;

import X.C0KK5;
import X.C1090390eN8;
import X.C20650815kd;
import X.C20652715kw;
import X.C20662215mT;
import android.app.Activity;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.fund.redpacket.api.RedPacketApi;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ttm.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class RedPacketShareQrCodeParams extends ShareQrCodeParams {
    public static final RedPacketShareQrCodeParams INSTANCE = new RedPacketShareQrCodeParams();

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        RedPacketQrCodeView.LIZ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ, 0));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C0KK5 c0kk5 = ((RedPacketSharePackage) sharePackage).a;
        String str = c0kk5.LIZ;
        HashMap map = new HashMap();
        map.put("room_id", c0kk5.LIZ);
        return new QrCodeMessageV2(56, str, 0, new HashMap(), map, "live_social_red_packet");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        RedPacketQrCodeView.LIZ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new QrShowInfo(0, null, false, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        RedPacketTemplateView redPacketTemplateView;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        WeakReference<RedPacketTemplateView> weakReference = RedPacketQrCodeView.LIZ;
        if (weakReference != null && (redPacketTemplateView = weakReference.get()) != null) {
            return redPacketTemplateView.getSelectView();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIIZILJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C0KK5 c0kk5 = ((RedPacketSharePackage) sharePackage).a;
        RedPacketApi.Companion companion = RedPacketApi.LIZ;
        String str = c0kk5.LIZLLL;
        companion.getClass();
        RedPacketApi.Companion.LJ(str);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C0KK5 c0kk5 = ((RedPacketSharePackage) sharePackage).a;
        RedPacketTemplateView redPacketTemplateView = new RedPacketTemplateView(config.getContext());
        redPacketTemplateView.LJJ(c0kk5);
        RedPacketQrCodeView.LIZ = new WeakReference<>(redPacketTemplateView);
        return redPacketTemplateView;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        RedPacketShareVerQrCodeDialog redPacketShareVerQrCodeDialog = new RedPacketShareVerQrCodeDialog(config.getContext(), config, 30, c1090390eN8);
        config.getDymModel().setDialog(redPacketShareVerQrCodeDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(redPacketShareVerQrCodeDialog);
        c1090390eN8.LIZJ();
        if (config.getQrShowInfo().j) {
            redPacketShareVerQrCodeDialog.anim(true);
        }
        redPacketShareVerQrCodeDialog.setDismissListener(new ALambdaS857S0100000_26(sharePackage, 297));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        RedPacketQrCodeView.LIZIZ(config, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        RedPacketQrCodeView.LIZIZ(config, sharePackage);
    }
}
