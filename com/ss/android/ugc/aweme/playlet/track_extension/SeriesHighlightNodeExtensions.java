package com.ss.android.ugc.aweme.playlet.track_extension;

import X.C03B7;
import X.C1068800doJ;
import X.C1695870u7i;
import X.C787702vg;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.ugc.aweme.SeriesHighlight;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeriesHighlightNodeExtensions implements TrackNodeExtension {
    public static volatile SeriesHighlightNodeExtensions a;

    public static SeriesHighlightNodeExtensions LJJIIJ() {
        if (a == null) {
            synchronized (SeriesHighlightNodeExtensions.class) {
                if (a == null) {
                    a = new SeriesHighlightNodeExtensions();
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
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (aweme.isSeriesAweme()) {
            String eventType = null;
            if (C1695870u7i.LIZ(aweme)) {
                String aid = aweme.getAid();
                String str2 = "";
                if (aid == null) {
                    aid = "";
                }
                C1068800doJ.LIZ(params, "highlight_id", aid, InterfaceC1992507kW.LIZ);
                SeriesHighlight seriesHighlight = aweme.seriesHighlight;
                if (seriesHighlight != null && (str = seriesHighlight.parentItemId) != null) {
                    str2 = str;
                }
                C1068800doJ.LIZ(params, "ce_item_id", str2, InterfaceC1992507kW.LIZ);
                C1068800doJ.LIZ(params, "current_group_type", "highlight", InterfaceC1992507kW.LIZ);
            } else {
                C1068800doJ.LIZ(params, "current_group_type", LiveAudienceAvatarConfig.DEFAULT, InterfaceC1992507kW.LIZ);
            }
            MobTracker mobTracker = MobTracker.INSTANCE;
            VideoItemParams videoItemParams = viewHolder.getVideoItemParams();
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            }
            mobTracker.getClass();
            Map mapLJII = MobTracker.LJII(aweme, eventType, false);
            if (mapLJII != null) {
                String str3 = (String) mapLJII.get("from_ce_item_id");
                if (str3 != null) {
                    C1068800doJ.LIZ(params, "from_ce_item_id", str3, InterfaceC1992507kW.LIZ);
                }
                String str4 = (String) mapLJII.get("from_group_type");
                if (str4 != null) {
                    C1068800doJ.LIZ(params, "from_group_type", str4, InterfaceC1992507kW.LIZ);
                }
            }
        }
    }
}
