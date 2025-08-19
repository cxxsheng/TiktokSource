package com.ss.android.ugc.aweme.payment.util.paymentUtil;

import X.C1693080u3D;
import X.C1695330u6q;
import X.C1695400u6x;
import X.C1695420u6z;
import X.InterfaceC1695490u76;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.android.ugc.aweme.payment.model.PreviewConfig;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.ItemPreAccessChargeInfo;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletAheadDataBuilder implements InterfaceC1695490u76 {
    public static final PlayletAheadDataBuilder LIZ = new PlayletAheadDataBuilder();

    @Override // X.InterfaceC1695490u76
    public final boolean LIZ(Set<? extends PaymentType> types) {
        Intrinsics.checkNotNullParameter(types, "types");
        return types.contains(PaymentType.PLAYLET_AHEAD);
    }

    @Override // X.InterfaceC1695490u76
    public final C1695330u6q LIZIZ(Aweme aweme, C1695330u6q paymentData) {
        long j;
        EntertainmentUIConfig entertainmentUIConfig;
        boolean z;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        if (aweme.isSeriesAweme()) {
            paymentData.LIZLLL = Integer.valueOf(VideoType.SERIES.getType());
            paymentData.LJ = aweme.getSeriesId();
        } else if (aweme.isMixAweme()) {
            paymentData.LIZLLL = Integer.valueOf(VideoType.MIX.getType());
            paymentData.LJ = aweme.getMixId();
        } else {
            paymentData.LIZLLL = Integer.valueOf(VideoType.AWEME.getType());
        }
        if (!C1693080u3D.LJFF(aweme) && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null) {
            PreviewConfig previewConfig = new PreviewConfig();
            previewConfig.LIZJ = new ALambdaS864S0100000_33(entertainmentUIConfig, 856);
            previewConfig.LIZLLL = new ALambdaS864S0100000_33(entertainmentUIConfig, 857);
            com.ss.ugc.aweme.PreviewConfig previewConfig2 = entertainmentUIConfig.previewConfig;
            if (previewConfig2 != null && previewConfig2.isPreview) {
                z = true;
            } else {
                z = false;
            }
            previewConfig.LIZ = z;
            previewConfig.LIZIZ = 0;
            paymentData.LJFF = previewConfig;
        }
        EntertainmentProductStruct entertainmentProductStruct = aweme.entertainmentProductInfo;
        if (entertainmentProductStruct != null) {
            paymentData.LJIIIZ = C1695400u6x.LIZIZ(entertainmentProductStruct);
        }
        C1695420u6z c1695420u6zLIZ = C1695400u6x.LIZ(aweme);
        ItemPreAccessChargeInfo itemPreAccessChargeInfo = aweme.preAccessChargeInfo;
        if (itemPreAccessChargeInfo != null && itemPreAccessChargeInfo.hasPaid) {
            j = 1L;
        } else {
            j = 0L;
        }
        c1695420u6zLIZ.LJIILL = j;
        paymentData.LJI = c1695420u6zLIZ;
        return paymentData;
    }
}
