package com.ss.android.ugc.aweme.payment.util.paymentUtil;

import X.InterfaceC1695490u76;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletVipCardDataBuilder implements InterfaceC1695490u76 {
    public static final PlayletVipCardDataBuilder LIZ = new PlayletVipCardDataBuilder();

    @Override // X.InterfaceC1695490u76
    public final boolean LIZ(Set<? extends PaymentType> types) {
        Intrinsics.checkNotNullParameter(types, "types");
        return types.contains(PaymentType.PLAYLET_VIP_CARD);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    @Override // X.InterfaceC1695490u76
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1695330u6q LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r5, X.C1695330u6q r6) {
        /*
            r4 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "paymentData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r5.isSeriesAweme()
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType r0 = com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType.SERIES
            int r0 = r0.getType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.LIZLLL = r0
            java.lang.String r0 = r5.getSeriesId()
            r6.LJ = r0
        L22:
            boolean r0 = X.C1693080u3D.LJFF(r5)
            if (r0 != 0) goto L57
            com.ss.ugc.aweme.EntertainmentUIConfig r2 = r5.entertainmentUiConfig
            if (r2 == 0) goto L57
            com.ss.android.ugc.aweme.payment.model.PreviewConfig r3 = new com.ss.android.ugc.aweme.payment.model.PreviewConfig
            r3.<init>()
            kotlin.jvm.internal.ALambdaS864S0100000_33 r1 = new kotlin.jvm.internal.ALambdaS864S0100000_33
            r0 = 858(0x35a, float:1.202E-42)
            r1.<init>(r2, r0)
            r3.LIZJ = r1
            kotlin.jvm.internal.ALambdaS864S0100000_33 r1 = new kotlin.jvm.internal.ALambdaS864S0100000_33
            r0 = 859(0x35b, float:1.204E-42)
            r1.<init>(r2, r0)
            r3.LIZLLL = r1
            com.ss.ugc.aweme.PreviewConfig r0 = r2.previewConfig
            r2 = 0
            if (r0 == 0) goto L68
            boolean r1 = r0.isPreview
            r0 = 1
            if (r1 != r0) goto L68
        L4d:
            r3.LIZ = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r3.LIZIZ = r0
            r6.LJFF = r3
        L57:
            com.ss.ugc.aweme.EntertainmentProductStruct r0 = r5.entertainmentProductInfo
            if (r0 == 0) goto L61
            X.0u75 r0 = X.C1695400u6x.LIZIZ(r0)
            r6.LJIIIZ = r0
        L61:
            X.0u6z r0 = X.C1695400u6x.LIZ(r5)
            r6.LJI = r0
            return r6
        L68:
            r0 = 0
            goto L4d
        L6a:
            boolean r0 = r5.isMixAweme()
            if (r0 == 0) goto L83
            com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType r0 = com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType.MIX
            int r0 = r0.getType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.LIZLLL = r0
            java.lang.String r0 = r5.getMixId()
            r6.LJ = r0
            goto L22
        L83:
            com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType r0 = com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType.AWEME
            int r0 = r0.getType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.LIZLLL = r0
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.util.paymentUtil.PlayletVipCardDataBuilder.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, X.0u6q):X.0u6q");
    }
}
