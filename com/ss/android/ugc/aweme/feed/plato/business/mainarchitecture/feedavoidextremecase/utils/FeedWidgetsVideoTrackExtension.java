package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedavoidextremecase.utils;

import X.C032S;
import X.C03B7;
import X.C812702zi;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedWidgetsVideoTrackExtension extends C032S {
    public static volatile FeedWidgetsVideoTrackExtension LIZ;

    public static FeedWidgetsVideoTrackExtension LJ() {
        if (LIZ == null) {
            synchronized (FeedWidgetsVideoTrackExtension.class) {
                if (LIZ == null) {
                    LIZ = new FeedWidgetsVideoTrackExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return Intrinsics.areEqual(eventName, "video_play");
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        C812702zi c812702ziLIZ = C812702zi.b.LIZ(feedViewHolder.getVideoItemParams().feedItemFragment);
        if (c812702ziLIZ != null && (concurrentHashMap = c812702ziLIZ.a) != null) {
            for (Map.Entry<String, String> entry : concurrentHashMap.entrySet()) {
                params.LIZJ(entry.getValue(), entry.getKey(), false, "default");
            }
        }
    }
}
