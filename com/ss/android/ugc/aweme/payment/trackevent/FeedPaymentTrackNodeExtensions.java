package com.ss.android.ugc.aweme.payment.trackevent;

import X.C1693080u3D;
import X.C1694940u6D;
import X.C787702vg;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import com.ss.ugc.aweme.MixChargeStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes28.dex */
public final class FeedPaymentTrackNodeExtensions implements TrackNodeExtension {
    public static volatile FeedPaymentTrackNodeExtensions a;

    public static FeedPaymentTrackNodeExtensions LJJIIJ() {
        if (a == null) {
            synchronized (FeedPaymentTrackNodeExtensions.class) {
                if (a == null) {
                    a = new FeedPaymentTrackNodeExtensions();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    public final String LJJIIJZLJL(Aweme aweme) {
        MixChargeStruct mixChargeStruct;
        if (C1693080u3D.LJIIZILJ(aweme)) {
            ArrayList arrayList = new ArrayList();
            SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
            if (seriesStructV2 != null && C1694940u6D.LJIIJ(seriesStructV2)) {
                arrayList.add(CeContentSaleType.SERIES_VIP.getValue());
            }
            SeriesStructV2 seriesStructV22 = aweme.seriesInfo;
            if (seriesStructV22 != null && C1694940u6D.LJFF(seriesStructV22)) {
                arrayList.add(CeContentSaleType.IAA.getValue());
            } else {
                SeriesStructV2 seriesStructV23 = aweme.seriesInfo;
                if (seriesStructV23 != null && C1694940u6D.LJIIIIZZ(seriesStructV23)) {
                    arrayList.add(CeContentSaleType.IAP.getValue());
                } else {
                    SeriesStructV2 seriesStructV24 = aweme.seriesInfo;
                    if (seriesStructV24 != null && C1694940u6D.LJIIIZ(seriesStructV24)) {
                        arrayList.add(CeContentSaleType.PLAY_AHEAD.getValue());
                    } else {
                        arrayList.add(CeContentSaleType.FREE.getValue());
                    }
                }
            }
            return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        if (C1693080u3D.LJIILLIIL(aweme)) {
            ArrayList arrayList2 = new ArrayList();
            MixStruct mixInfo = aweme.getMixInfo();
            if (mixInfo != null && mixInfo.isIaa == 1) {
                arrayList2.add(CeContentSaleType.IAA.getValue());
            } else {
                MixStruct mixInfo2 = aweme.getMixInfo();
                if (mixInfo2 != null && (mixChargeStruct = mixInfo2.chargeInfo) != null && mixChargeStruct.chargeType != 0) {
                    arrayList2.add(CeContentSaleType.IAP.getValue());
                } else {
                    arrayList2.add(CeContentSaleType.FREE.getValue());
                }
            }
            return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        if (C1693080u3D.LJIIJJI(aweme)) {
            ArrayList arrayList3 = new ArrayList();
            if (C1693080u3D.LJIIJ(aweme)) {
                arrayList3.add(CeContentSaleType.IAA.getValue());
            } else if (C1693080u3D.LIZLLL(aweme)) {
                arrayList3.add(CeContentSaleType.IAP.getValue());
            } else {
                arrayList3.add(CeContentSaleType.FREE.getValue());
            }
            return CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        return "null";
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJJIIZ(com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r9, com.ss.android.ugc.aweme.feed.model.Aweme r10) {
        /*
            boolean r0 = r10.isSeriesAweme()
            if (r0 != 0) goto L36
            boolean r0 = r10.isMixAweme()
            if (r0 != 0) goto L36
            boolean r0 = r10.isCopyRightLongVideo()
            if (r0 == 0) goto L33
            boolean r0 = X.C1693080u3D.LIZLLL(r10)
            if (r0 == 0) goto L1f
            com.ss.android.ugc.aweme.payment.trackevent.CeSaleType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeSaleType.IAP
            java.lang.String r0 = r0.getValue()
            return r0
        L1f:
            boolean r0 = X.C1693080u3D.LJIIJ(r10)
            if (r0 == 0) goto L2c
            com.ss.android.ugc.aweme.payment.trackevent.CeSaleType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeSaleType.IAA
            java.lang.String r0 = r0.getValue()
            return r0
        L2c:
            com.ss.android.ugc.aweme.payment.trackevent.CeSaleType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeSaleType.FREE
            java.lang.String r0 = r0.getValue()
            return r0
        L33:
            java.lang.String r0 = ""
            return r0
        L36:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            boolean r0 = X.C1693080u3D.LJIILL(r10)
            if (r0 == 0) goto L4a
            com.ss.android.ugc.aweme.payment.trackevent.CeSaleType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeSaleType.SERIES_VIP
            java.lang.String r0 = r0.getValue()
            r2.add(r0)
        L4a:
            boolean r0 = X.C1693090u3E.LJIIL(r10)
            if (r0 == 0) goto L82
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r9.getVideoItemParams()
            if (r0 == 0) goto L80
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJ()
            if (r0 == 0) goto L80
            java.lang.String r1 = r0.getEventType()
        L60:
            java.lang.String r0 = "playlet"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L82
            com.ss.android.ugc.aweme.payment.trackevent.CeSaleType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeSaleType.IAP2IAA
            java.lang.String r0 = r0.getValue()
        L6e:
            r2.add(r0)
            java.lang.String r3 = ","
            r4 = 0
            r6 = 0
            r9 = 62
            r5 = r4
            r7 = r4
            r8 = r4
            r10 = r4
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
        L80:
            r1 = 0
            goto L60
        L82:
            boolean r0 = X.C1693080u3D.LIZLLL(r10)
            if (r0 == 0) goto L8f
            com.ss.android.ugc.aweme.payment.trackevent.CeSaleType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeSaleType.IAP
            java.lang.String r0 = r0.getValue()
            goto L6e
        L8f:
            boolean r0 = X.C1693080u3D.LIZJ(r10)
            if (r0 == 0) goto L9c
            com.ss.android.ugc.aweme.payment.trackevent.CeSaleType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeSaleType.IAA
            java.lang.String r0 = r0.getValue()
            goto L6e
        L9c:
            boolean r0 = X.C1693080u3D.LJIILJJIL(r10)
            if (r0 == 0) goto La9
            com.ss.android.ugc.aweme.payment.trackevent.CeSaleType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeSaleType.PLAY_AHEAD
            java.lang.String r0 = r0.getValue()
            goto L6e
        La9:
            com.ss.android.ugc.aweme.payment.trackevent.CeSaleType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeSaleType.FREE
            java.lang.String r0 = r0.getValue()
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackNodeExtensions.LJJIIZ(com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder, com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a2  */
    @Override // com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(X.C03B7 r23, com.ss.android.ugc.aweme.feed.model.Aweme r24, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r25) {
        /*
            Method dump skipped, instructions count: 900
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackNodeExtensions.LJIILL(X.03B7, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder):void");
    }
}
