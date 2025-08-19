package com.ss.android.ugc.aweme.feed.double_column;

import X.C03B7;
import X.C1068800doJ;
import X.C1679860tht;
import X.C787702vg;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DoubleColumnTrackExtension implements TrackNodeExtension {
    public static volatile DoubleColumnTrackExtension a;

    public static DoubleColumnTrackExtension LJJIIJ() {
        if (a == null) {
            synchronized (DoubleColumnTrackExtension.class) {
                if (a == null) {
                    a = new DoubleColumnTrackExtension();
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
        String aid = aweme.getAid();
        if (aid != null && aid.equals(C1679860tht.LJ)) {
            C1068800doJ.LIZ(params, "previous_page", "global_model", InterfaceC1992507kW.LIZ);
        }
    }
}
