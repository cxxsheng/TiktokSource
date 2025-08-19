package com.ss.android.ugc.aweme.share.qrcode.qrcodeparams;

import X.AbstractC20650215kX;
import X.C1027220cjF;
import X.C1090390eN8;
import X.C20647215k3;
import X.C20650815kd;
import X.C20652715kw;
import X.C20662215mT;
import X.InterfaceC1094340eTV;
import android.app.Activity;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes18.dex */
public final class EmojiResourcesShareQrCodeParams extends ShareQrCodeParams {
    public static final EmojiResourcesShareQrCodeParams INSTANCE = new EmojiResourcesShareQrCodeParams();

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.ll8)));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new QrCodeMessageV2(50, String.valueOf(sharePackage.getExtras().getLong("emoji_resource_id")), 0, new HashMap(), new HashMap(), null);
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
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new QrShowInfo(0, null, false, sharePackage.getTitle(), context.getString(R.string.__res_0x7f118097, sharePackage.getTitle()), null, null, 415);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        qrCodeSaveEvent.LJIJJ = "emoji_resource_detail";
        qrCodeSaveEvent.LJIJJLI = channelKey;
        qrCodeSaveEvent.LJIL = "shaped";
        qrCodeSaveEvent.LJJ = "click_qr_code";
        qrCodeSaveEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIIZILJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(sharePackage.getExtras().getString("ecom_share_track_params"), sharePackage.getItemType(), channelKey, "qr_code", sharePackage.getExtras().getString("enter_from"), null);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", sharePackage.getExtras().getString("enter_from"));
        eventMapBuilder.appendParam("emoji_set_id", sharePackage.getExtras().getLong("emoji_resource_id", 0L));
        eventMapBuilder.appendParam("emoji_author_id", sharePackage.getExtras().getString("author_id"));
        eventMapBuilder.appendParam("platform", "qrcode");
        eventMapBuilder.appendParam("chat_type", sharePackage.getExtras().getString("chat_type"));
        eventMapBuilder.appendParam("enter_method", sharePackage.getExtras().getString("enter_method"));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_emoji_success", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.EmojiResourcesShareQrCodeParams", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.EmojiResourcesShareQrCodeParams", "mobChannelClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(final ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) throws JSONException {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        final ALambdaS247S0300000_24 aLambdaS247S0300000_24 = new ALambdaS247S0300000_24(config, c1090390eN8, sharePackage, 59);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ShareQrCodeManager.LJIIIIZZ(config, new AbstractC20650215kX() { // from class: X.0eTk
            @Override // X.AbstractC20650215kX
            public final void LIZ(int i, boolean z) {
                if (z) {
                    aLambdaS247S0300000_24.invoke(null);
                }
            }

            @Override // X.AbstractC20650215kX
            public final void LIZIZ(int i, boolean z) {
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load view time ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    CrashlyticsWrapper.log("ShareQrCodeManger", StringBuilderCache.release(sb));
                    aLambdaS247S0300000_24.invoke(ShareQrCodeManager.LJ(config));
                }
            }
        });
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
