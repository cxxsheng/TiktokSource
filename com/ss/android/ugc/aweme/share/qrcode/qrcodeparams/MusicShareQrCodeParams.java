package com.ss.android.ugc.aweme.share.qrcode.qrcodeparams;

import X.C1027220cjF;
import X.C1090390eN8;
import X.C1HGI;
import X.C20647215k3;
import X.C20650815kd;
import X.C20652715kw;
import X.C20662215mT;
import X.InterfaceC1094340eTV;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.CommonVerQrCodeDialog;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class MusicShareQrCodeParams extends ShareQrCodeParams {
    public static final MusicShareQrCodeParams INSTANCE = new MusicShareQrCodeParams();

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.ll8)));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        MusicSharePackage musicSharePackage;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if ((sharePackage instanceof MusicSharePackage) && (musicSharePackage = (MusicSharePackage) sharePackage) != null) {
            return new QrCodeMessageV2(3, musicSharePackage.a.getMid(), 0, new HashMap(), new HashMap(), null);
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
        qrCodeSaveEvent.LJIJJ = "single_song";
        qrCodeSaveEvent.LJIJJLI = channelKey;
        qrCodeSaveEvent.LJIL = "shaped";
        qrCodeSaveEvent.LJJ = "click_qr_code";
        qrCodeSaveEvent.post();
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        MusicSharePackage musicSharePackage;
        Music music;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if ((sharePackage instanceof MusicSharePackage) && (musicSharePackage = (MusicSharePackage) sharePackage) != null && (music = musicSharePackage.a) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("music_id", music.getId());
            eventMapBuilderNewBuilder.appendParam("platform", "scan");
            eventMapBuilderNewBuilder.appendParam("qr_code_type", "shaped");
            eventMapBuilderNewBuilder.appendParam("enter_from", "single_song");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_qr_code", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.MusicShareQrCodeParams", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.MusicShareQrCodeParams", "onClickMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIIZILJ(SharePackage sharePackage, String channelKey) {
        MusicSharePackage musicSharePackage;
        Music music;
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if ((sharePackage instanceof MusicSharePackage) && (musicSharePackage = (MusicSharePackage) sharePackage) != null && (music = musicSharePackage.a) != null) {
            C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(sharePackage.getExtras().getString("ecom_share_track_params"), sharePackage.getItemType(), channelKey, "qr_code", "single_song", null);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("music_id", music.getMid());
            eventMapBuilderNewBuilder.appendParam("enter_from", "single_song");
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_qr_code");
            eventMapBuilderNewBuilder.appendParam("platform", channelKey);
            eventMapBuilderNewBuilder.appendParam("share_mode", "shaped_qr_code");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_music", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.MusicShareQrCodeParams", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.MusicShareQrCodeParams", "mobChannelClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        MusicSharePackage musicSharePackage;
        Music music;
        MusicSharePackage musicSharePackage2;
        Music music2;
        String strRelease;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        boolean z = sharePackage instanceof MusicSharePackage;
        String str = null;
        if (z && (musicSharePackage = (MusicSharePackage) sharePackage) != null && (music = musicSharePackage.a) != null) {
            if (z) {
                musicSharePackage2 = (MusicSharePackage) sharePackage;
            } else {
                musicSharePackage2 = null;
            }
            if (musicSharePackage2 != null && (music2 = musicSharePackage2.a) != null) {
                if (!music2.isOriginalSound()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(music2.getMusicName());
                    sb.append('-');
                    sb.append(music2.getAuthorName());
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    try {
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.qrc1.mus74", "hamutitedi1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (JSONObjectProtectorUtils.getInt(new JSONObject(music2.getExtra()), "has_edited") == 1) {
                        strRelease = music2.getMusicName();
                        if (strRelease == null) {
                            strRelease = "";
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(music2.getOwnerNickName());
                        sb2.append("创作的原声");
                        strRelease = StringBuilderCache.release(sb2);
                    }
                }
                if (!TextUtils.isEmpty(strRelease) && StringsKt__StringsJVMKt.startsWith$default(strRelease, "@", false, 2, null)) {
                    strRelease = strRelease.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strRelease, "substring(...)");
                }
                str = strRelease;
            }
            return new QrShowInfo(0, null, false, str, context.getResources().getString(R.string.__res_0x7f1160da, C1HGI.LIZIZ(music.getUserCount())), null, null, 415);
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
