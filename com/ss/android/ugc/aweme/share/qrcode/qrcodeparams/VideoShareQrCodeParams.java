package com.ss.android.ugc.aweme.share.qrcode.qrcodeparams;

import X.C1027220cjF;
import X.C1090390eN8;
import X.C1094560eTr;
import X.C20650815kd;
import X.C20652715kw;
import X.C20668315nS;
import X.InterfaceC1094340eTV;
import X.InterfaceC1094520eTn;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.CommonVerQrCodeDialog;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VideoShareQrCodeParams extends ShareQrCodeParams {
    public static final VideoShareQrCodeParams INSTANCE = new VideoShareQrCodeParams();

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        C20650815kd c20650815kd;
        List<String> urlList;
        UrlModel cover;
        UrlModel urlModel;
        List<String> urlList2;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        AwemeSharePackage awemeSharePackage = (AwemeSharePackage) sharePackage;
        User author = awemeSharePackage.a.getAuthor();
        if (author != null && (urlModel = author.avatar168x168) != null && (urlList2 = urlModel.getUrlList()) != null) {
            c20650815kd = C20652715kw.LIZIZ(urlList2);
        } else {
            c20650815kd = new C20650815kd(CollectionsKt__CollectionsKt.emptyList());
        }
        Pair[] pairArr = new Pair[3];
        Video video = awemeSharePackage.a.getVideo();
        if (video != null && (cover = video.getCover()) != null) {
            urlList = cover.getUrlList();
        } else {
            urlList = null;
        }
        pairArr[0] = TuplesKt.to(C20652715kw.LIZIZ(urlList), Integer.valueOf(R.id.k92));
        pairArr[1] = TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.ll8));
        pairArr[2] = TuplesKt.to(c20650815kd, Integer.valueOf(R.id.avatar));
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        AwemeSharePackage awemeSharePackage = (AwemeSharePackage) sharePackage;
        Bundle extras = awemeSharePackage.getExtras();
        HashMap map = new HashMap();
        LJJI(extras, "anchor_sec_uid", map);
        LJJI(extras, "episode_stage", map);
        LJJI(extras, "room_id", map);
        LJJI(extras, "sec_author_id", map);
        Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(awemeSharePackage.getExtras().getString("ecom_share_track_params", ""), awemeSharePackage.getItemType());
        if (mapLIZ != null) {
            map.putAll(mapLIZ);
        }
        if (C1027220cjF.LIZIZ().getShareService().LJIJI()) {
            LJJI(extras, "bcm", map);
        }
        LJJI(extras, "life_share_ext", map);
        LJJI(extras, "life_anchor_type", map);
        String aid = awemeSharePackage.a.getAid();
        VideoHighLightIds videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(awemeSharePackage.a);
        if (videoHighLightIdsLIZ != null) {
            aid = videoHighLightIdsLIZ.getParentAid();
        }
        for (Map.Entry<String, String> entry : C20668315nS.LIZ(awemeSharePackage, "video_qr", awemeSharePackage.a.getAuthor()).toParamMap().entrySet()) {
            map.put(entry.getKey(), entry.getValue());
        }
        return new QrCodeMessageV2(-1, aid, 0, map, new HashMap(), null);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return C1094560eTr.LIZ.get(config.LJIIJJI).LIZ(config);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return C1094560eTr.LIZ.get(config.LJIIJJI).LIZLLL(config);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        String nickname;
        String desc;
        UrlModel urlModel;
        String nickname2;
        String nickname3;
        User author;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        AwemeSharePackage sharePackage2 = (AwemeSharePackage) sharePackage;
        Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
        Aweme aweme = sharePackage2.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        User author2 = aweme.getAuthor();
        String str = "";
        if (author2 == null || (nickname = author2.getNickname()) == null) {
            nickname = "";
        }
        sb.append(nickname);
        String strRelease = StringBuilderCache.release(sb);
        Aweme aweme2 = sharePackage2.a;
        if (aweme2.isForwardAweme() && aweme2.getForwardItem() != null) {
            Context context2 = UGFileUtilsKt.getContext();
            Object[] objArr = new Object[2];
            Aweme forwardItem = aweme2.getForwardItem();
            if (forwardItem == null || (author = forwardItem.getAuthor()) == null || (nickname3 = author.getNickname()) == null) {
                nickname3 = "";
            }
            objArr[0] = nickname3;
            String desc2 = aweme2.getDesc();
            if (desc2 == null) {
                desc2 = "";
            }
            objArr[1] = desc2;
            desc = context2.getString(R.string.__res_0x7f113300, objArr);
            Intrinsics.checkNotNull(desc);
        } else {
            desc = aweme2.getDesc();
            if (desc == null) {
                desc = "";
            }
        }
        Aweme aweme3 = sharePackage2.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getAuthorAvatar ");
        User author3 = aweme3.getAuthor();
        UrlModel avatarThumb = null;
        if (author3 != null) {
            urlModel = author3.avatar168x168;
        } else {
            urlModel = null;
        }
        sb2.append(urlModel);
        CrashlyticsWrapper.log("JingxuanQrcodeView", StringBuilderCache.release(sb2));
        User author4 = aweme3.getAuthor();
        if (author4 != null) {
            avatarThumb = author4.getAvatarThumb();
        }
        Bundle bundle = new Bundle();
        FragmentBundleDataDelegateKt.put(bundle, "aweme", sharePackage2.a);
        INSTANCE.getClass();
        User author5 = sharePackage2.a.getAuthor();
        if (author5 != null && (nickname2 = author5.getNickname()) != null) {
            str = nickname2;
        }
        bundle.putString("avatar_name", str);
        return new QrShowInfo(0, null, false, strRelease, desc, avatarThumb, bundle, 31);
    }

    public final void LJJI(Bundle extras, String key, HashMap metaParams) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(metaParams, "metaParams");
        metaParams.put(key, String.valueOf(extras.get(key)));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        CommonVerQrCodeDialog commonVerQrCodeDialog = new CommonVerQrCodeDialog(config.getContext(), config, C1094560eTr.LIZ.get(config.LJIIJJI).LIZIZ(), c1090390eN8);
        config.getDymModel().setDialog(commonVerQrCodeDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonVerQrCodeDialog);
        c1090390eN8.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        List<InterfaceC1094520eTn> list = C1094560eTr.LIZ;
        list.get(config.LJIIJJI).LJ(i, config);
        if (!z) {
            return;
        }
        list.get(config.LJIIJJI).LIZJ(true, config);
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
            C1094560eTr.LIZ.get(config.LJIIJJI).LIZJ(false, config);
        }
    }
}
