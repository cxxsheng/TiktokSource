package com.ss.android.ugc.aweme.topic.feed.mob;

import X.C03AH;
import X.C03B7;
import X.C03CW;
import X.C1994307ko;
import X.C2359731HIq;
import X.C562730LvQ;
import X.C928210a9Y;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedUGCTopicTrackExt implements IExtendTrackExtension {
    public static volatile FeedUGCTopicTrackExt LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "play_time", "video_play_finish", "click_comment_button", "post_comment", "like", "enter_personal_detail", "share_video", "dislike", "follow", "favourite_video", "multi_photo_slide", "like_comment", "click_more_button", "download"});

    public static FeedUGCTopicTrackExt LIZJ() {
        if (LIZIZ == null) {
            synchronized (FeedUGCTopicTrackExt.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedUGCTopicTrackExt();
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
        FeedParam feedParamLIZ;
        IFeedViewHolder iFeedViewHolder;
        Aweme aweme;
        IFeedViewHolder iFeedViewHolder2;
        VideoItemParams videoItemParams;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C03CW c03cw = (C03CW) contextGetter.get(C03CW.class);
        C928210a9Y c928210a9Y = (C928210a9Y) contextGetter.get(C928210a9Y.class);
        if (c928210a9Y == null || (iFeedViewHolder2 = c928210a9Y.LIZ) == null || (videoItemParams = iFeedViewHolder2.getVideoItemParams()) == null || (feedParamLIZ = videoItemParams.LJJ()) == null) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                C1994307ko.b.getClass();
                feedParamLIZ = C562730LvQ.LIZ(currentActivity);
            } else {
                feedParamLIZ = null;
            }
        }
        if ((c03cw == null || (aweme = c03cw.LIZ) == null) && (c928210a9Y == null || (iFeedViewHolder = c928210a9Y.LIZ) == null || (aweme = iFeedViewHolder.getAweme()) == null)) {
            return;
        }
        C2359731HIq.LIZIZ.LJIIL(aweme, feedParamLIZ, new FeedUGCTopicTrackExt$appendParams$1(params));
    }
}
