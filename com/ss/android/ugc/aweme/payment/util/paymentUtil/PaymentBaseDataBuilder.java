package com.ss.android.ugc.aweme.payment.util.paymentUtil;

import X.C1691500u0f;
import X.C1692490u2G;
import X.C1693080u3D;
import X.C1695170u6a;
import X.C1695330u6q;
import X.C1695350u6s;
import X.InterfaceC1695490u76;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.android.ugc.aweme.payment.model.PreviewConfig;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.ItemPreAccessChargeInfo;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.SeriesBasicInfo;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PaymentBaseDataBuilder implements InterfaceC1695490u76 {
    public static final PaymentBaseDataBuilder LIZ = new PaymentBaseDataBuilder();

    @Override // X.InterfaceC1695490u76
    public final boolean LIZ(Set<? extends PaymentType> types) {
        Intrinsics.checkNotNullParameter(types, "types");
        return !types.isEmpty();
    }

    @Override // X.InterfaceC1695490u76
    public final C1695330u6q LIZIZ(Aweme aweme, C1695330u6q paymentData) {
        String imprId;
        boolean z;
        C1695350u6s c1695350u6s;
        String str;
        AlbumInfoStruct albumInfoStruct;
        String str2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        String str3 = null;
        paymentData.LIZ = aweme.getAid();
        paymentData.LIZIZ = aweme.getAuthorUid();
        LogPbBean logPbBean = aweme.logPb;
        if (logPbBean != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        paymentData.LIZJ = imprId;
        paymentData.LJIILIIL = aweme.getPlaySlideMethod();
        paymentData.LJIILJJIL = C1695170u6a.LIZIZ(aweme);
        paymentData.LJIILL = C1693080u3D.LIZLLL(aweme);
        C1691500u0f c1691500u0f = C1691500u0f.LIZIZ;
        paymentData.LJIILLIIL = c1691500u0f.LJIIJ(aweme);
        boolean z2 = true;
        if (!C1693080u3D.LIZJ(aweme) && !C1693080u3D.LJIIJ(aweme)) {
            z = false;
        } else {
            z = true;
        }
        paymentData.LJIIZILJ = z;
        paymentData.LJIJ = C1695170u6a.LIZ(aweme);
        paymentData.LJIJI = c1691500u0f.LJIILIIL(aweme);
        paymentData.LJIJJ = C1692490u2G.LIZIZ.LJIIIZ(aweme);
        ItemPreAccessChargeInfo itemPreAccessChargeInfo = aweme.preAccessChargeInfo;
        if (itemPreAccessChargeInfo != null) {
            c1695350u6s = new C1695350u6s();
            c1695350u6s.LIZ = itemPreAccessChargeInfo.hasPaid;
        } else {
            c1695350u6s = null;
        }
        paymentData.LJIJJLI = c1695350u6s;
        if (aweme.isSeriesAweme()) {
            paymentData.LIZLLL = Integer.valueOf(VideoType.SERIES.getType());
            paymentData.LJ = aweme.getSeriesId();
        } else if (aweme.isMixAweme()) {
            paymentData.LIZLLL = Integer.valueOf(VideoType.MIX.getType());
            paymentData.LJ = aweme.getMixId();
        } else if (aweme.isCopyRightLongVideo()) {
            paymentData.LIZLLL = Integer.valueOf(VideoType.LONG_VIDEO.getType());
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (str = albumInfoStruct.albumId) == null) {
                str = "";
            }
            paymentData.LJ = str;
        } else {
            paymentData.LIZLLL = Integer.valueOf(VideoType.AWEME.getType());
            paymentData.LJ = aweme.getAid();
        }
        if (aweme.isSeriesAweme()) {
            paymentData.LJIIL = aweme.getSeriesCurrentEpisode();
        }
        if (C1693080u3D.LJFF(aweme) && !C1693080u3D.LJIIJ(aweme) && aweme.entertainmentPreviewConfig != null) {
            PreviewConfig previewConfig = new PreviewConfig();
            previewConfig.LIZJ = new ALambdaS864S0100000_33(aweme, 850);
            previewConfig.LIZLLL = new ALambdaS864S0100000_33(aweme, 851);
            com.ss.ugc.aweme.PreviewConfig previewConfig2 = aweme.entertainmentPreviewConfig;
            if (previewConfig2 == null || !previewConfig2.isPreview) {
                z2 = false;
            }
            previewConfig.LIZ = z2;
            previewConfig.LIZIZ = 0;
            paymentData.LJFF = previewConfig;
        }
        paymentData.LJIL = aweme;
        SeriesBasicInfo seriesBasicInfo = aweme.seriesBasicInfo;
        if (seriesBasicInfo != null) {
            str2 = seriesBasicInfo.seriesId;
        } else {
            str2 = null;
        }
        paymentData.LJJ = str2;
        if (seriesBasicInfo != null) {
            str3 = seriesBasicInfo.seriesAuthorId;
        }
        paymentData.LJJI = str3;
        return paymentData;
    }
}
