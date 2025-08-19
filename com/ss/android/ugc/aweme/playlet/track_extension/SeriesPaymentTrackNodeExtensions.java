package com.ss.android.ugc.aweme.playlet.track_extension;

import X.C03B7;
import X.C1068800doJ;
import X.C1694880u67;
import X.C787702vg;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeriesPaymentTrackNodeExtensions implements TrackNodeExtension {
    public static volatile SeriesPaymentTrackNodeExtensions a;

    public static SeriesPaymentTrackNodeExtensions LJJIIJ() {
        if (a == null) {
            synchronized (SeriesPaymentTrackNodeExtensions.class) {
                if (a == null) {
                    a = new SeriesPaymentTrackNodeExtensions();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension
    public final void LJIILL(C03B7 params, Aweme aweme, IFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
        if (seriesStructV2 != null) {
            if (C1694880u67.LIZIZ(seriesStructV2)) {
                C1068800doJ.LIZ(params, "mix_id", seriesStructV2.seriesId, InterfaceC1992507kW.LIZ);
                C1068800doJ.LIZ(params, "mix_name", seriesStructV2.seriesName, InterfaceC1992507kW.LIZ);
                C1068800doJ.LIZ(params, "mix_category", "playlet", InterfaceC1992507kW.LIZ);
            }
            C1068800doJ.LIZ(params, "payment_status", String.valueOf(aweme.getSeriesPaidStatus()), InterfaceC1992507kW.LIZ);
        }
    }
}
