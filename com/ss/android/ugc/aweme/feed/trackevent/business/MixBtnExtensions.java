package com.ss.android.ugc.aweme.feed.trackevent.business;

import X.C03B7;
import X.C1068800doJ;
import X.C787702vg;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MixBtnExtensions implements TrackNodeExtension {
    public static volatile MixBtnExtensions a;

    public static MixBtnExtensions LJJIIJ() {
        if (a == null) {
            synchronized (MixBtnExtensions.class) {
                if (a == null) {
                    a = new MixBtnExtensions();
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
        String eventType;
        Aweme fromAweme;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
        VideoItemParams videoItemParams = viewHolder.getVideoItemParams();
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (!familiarFeedService.isFeedMixAggregatedEnabled(eventType, viewHolder.getWrappedOriginalAweme()) && (fromAweme = viewHolder.getFromAweme()) != null) {
            C1068800doJ.LIZ(params, "feed_group_id", fromAweme.getGroupIdForMob(), InterfaceC1992507kW.LIZ);
            C1068800doJ.LIZ(params, "feed_author_id", fromAweme.getAuthorUid(), InterfaceC1992507kW.LIZ);
            C1068800doJ.LIZ(params, "compilation_play_scene", "compilation_play_out", InterfaceC1992507kW.LIZ);
            C1068800doJ.LIZ(params, "compilation_play_method", "click", InterfaceC1992507kW.LIZ);
        }
    }
}
