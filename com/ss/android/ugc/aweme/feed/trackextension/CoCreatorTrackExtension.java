package com.ss.android.ugc.aweme.feed.trackextension;

import X.C03AH;
import X.C03B7;
import X.C21618419cJ;
import X.C928210a9Y;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoCreatorTrackExtension implements IExtendTrackExtension {
    public static volatile CoCreatorTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "play_time", "video_play_finish"});

    public static CoCreatorTrackExtension LIZJ() {
        if (LIZIZ == null) {
            synchronized (CoCreatorTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CoCreatorTrackExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final void LIZ(String eventName, C03B7 params, C03AH contextGetter) {
        Aweme aweme;
        VideoItemParams videoItemParams;
        FeedParam feedParamLJJ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C928210a9Y c928210a9Y = (C928210a9Y) contextGetter.get(C928210a9Y.class);
        if (c928210a9Y != null && (aweme = c928210a9Y.LIZ.getAweme()) != null && (videoItemParams = c928210a9Y.LIZ.getVideoItemParams()) != null && (feedParamLJJ = videoItemParams.LJJ()) != null && CoCreatorUtils.LJI(aweme) != -1) {
            params.LIZJ(C21618419cJ.LJFF(aweme, feedParamLJJ), "co_publish_author_id", false, "default");
        }
    }
}
