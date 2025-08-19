package com.ss.android.ugc.aweme.feed.tag.track;

import X.C032S;
import X.C03B7;
import X.C03UT;
import X.C1025120cfr;
import X.C812502zg;
import X.C840503Aa;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedTemplateTagTrackExt extends C032S {
    public static volatile FeedTemplateTagTrackExt LIZ;

    public static FeedTemplateTagTrackExt LJ() {
        if (LIZ == null) {
            synchronized (FeedTemplateTagTrackExt.class) {
                if (LIZ == null) {
                    LIZ = new FeedTemplateTagTrackExt();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        List<String> list = C812502zg.b;
        return C812502zg.b.contains(eventName);
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        C03UT c03ut;
        Map map;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        List<String> list = C812502zg.b;
        VideoItemParams videoItemParams = feedViewHolder.getVideoItemParams();
        C1025120cfr c1025120cfr = null;
        if (videoItemParams != null) {
            c1025120cfr = videoItemParams.feedItemFragment;
        }
        C812502zg c812502zgLIZ = C840503Aa.LIZ(c1025120cfr);
        if (c812502zgLIZ != null && (c03ut = c812502zgLIZ.a) != null && (map = (Map) ((LinkedHashMap) c03ut.LIZ).get(eventName)) != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    params.LIZJ(value, str2, false, "default");
                }
            }
        }
    }
}
