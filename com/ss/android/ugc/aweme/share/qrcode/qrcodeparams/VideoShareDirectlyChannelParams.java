package com.ss.android.ugc.aweme.share.qrcode.qrcodeparams;

import X.C1027220cjF;
import X.C1090390eN8;
import X.C1094560eTr;
import X.C20650815kd;
import X.C20652715kw;
import X.InterfaceC1094520eTn;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VideoShareDirectlyChannelParams extends ShareQrCodeParams {
    public static final VideoShareDirectlyChannelParams INSTANCE = new VideoShareDirectlyChannelParams();

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        List<String> urlList;
        Video video;
        UrlModel cover;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Pair[] pairArr = new Pair[2];
        Aweme aweme = ((AwemeSharePackage) sharePackage).a;
        if (aweme != null && (video = aweme.getVideo()) != null && (cover = video.getCover()) != null) {
            urlList = cover.getUrlList();
        } else {
            urlList = null;
        }
        pairArr[0] = TuplesKt.to(C20652715kw.LIZIZ(urlList), Integer.valueOf(R.id.k92));
        pairArr[1] = TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.ll8));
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
        Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(awemeSharePackage.getExtras().getString("ecom_share_track_params", ""), awemeSharePackage.getItemType());
        if (mapLIZ != null) {
            map.putAll(mapLIZ);
        }
        return new QrCodeMessageV2(-1, awemeSharePackage.a.getAid(), 0, map, new HashMap(), null);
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
        User author;
        String nickname2;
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
            if (forwardItem != null && (author = forwardItem.getAuthor()) != null && (nickname2 = author.getNickname()) != null) {
                str = nickname2;
            }
            objArr[0] = str;
            objArr[1] = aweme2.getDesc();
            desc = context2.getString(R.string.__res_0x7f113300, objArr);
            Intrinsics.checkNotNull(desc);
        } else {
            desc = aweme2.getDesc();
            if (desc != null) {
            }
            return new QrShowInfo(0, null, false, strRelease, str, null, null, 415);
        }
        str = desc;
        return new QrShowInfo(0, null, false, strRelease, str, null, null, 415);
    }

    public final void LJJI(Bundle extras, String key, HashMap metaParams) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(metaParams, "metaParams");
        metaParams.put(key, String.valueOf(extras.get(key)));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (z) {
            C1094560eTr.LIZ.get(config.LJIIJJI).LIZJ(false, config);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        List<InterfaceC1094520eTn> list = C1094560eTr.LIZ;
        list.get(config.LJIIJJI).LJ(i, config);
        if (!z) {
            list.get(config.LJIIJJI).LIZJ(true, config);
        } else {
            ShareQrCodeManager.LJFF(new ALambdaS908S0100000_24(config, 633), config);
        }
    }
}
