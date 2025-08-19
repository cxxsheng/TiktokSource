package com.ss.android.ugc.aweme.payment.mix;

import X.C03B7;
import X.C1068800doJ;
import X.C1694890u68;
import X.C787702vg;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MixPaymentTrackNodeExtensions implements TrackNodeExtension {
    public static volatile MixPaymentTrackNodeExtensions a;

    public static MixPaymentTrackNodeExtensions LJJIIJ() {
        if (a == null) {
            synchronized (MixPaymentTrackNodeExtensions.class) {
                if (a == null) {
                    a = new MixPaymentTrackNodeExtensions();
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
        MixStruct mixInfo = aweme.getMixInfo();
        if (mixInfo != null && C1694890u68.LIZJ(mixInfo)) {
            C1068800doJ.LIZ(params, "mix_id", mixInfo.mixId, InterfaceC1992507kW.LIZ);
            C1068800doJ.LIZ(params, "mix_category", "compilation", InterfaceC1992507kW.LIZ);
            C1068800doJ.LIZ(params, "mix_name", mixInfo.mixName, InterfaceC1992507kW.LIZ);
            C1068800doJ.LIZ(params, "payment_status", String.valueOf(aweme.getSeriesPaidStatus()), InterfaceC1992507kW.LIZ);
        }
    }
}
