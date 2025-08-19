package com.ss.android.ugc.aweme.topic.feed.mob;

import X.C032S;
import X.C03B7;
import X.C03UZ;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedUGCTopicInflowTrackExt extends C032S {
    public static volatile FeedUGCTopicInflowTrackExt LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "play_time", "video_play_finish", "post_comment", "like", "enter_personal_detail", "share_video", "dislike", "follow", "favourite_video", "cancel_favourite_video"});

    public static FeedUGCTopicInflowTrackExt LJ() {
        if (LIZIZ == null) {
            synchronized (FeedUGCTopicInflowTrackExt.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedUGCTopicInflowTrackExt();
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

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        VideoItemParams videoItemParams = feedViewHolder.getVideoItemParams();
        if (videoItemParams == null || (fragment = videoItemParams.fragment) == null || fragment.getActivity() == null) {
            return;
        }
        try {
            C03UZ.LIZ(fragment);
            Result.m1866constructorimpl(null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.top6.f.mob.FeedUGCTopicInflowTrackExt", "apfeep", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
