package com.ss.android.ugc.aweme.ml.video.channel.ug;

import X.C032S;
import X.C03B7;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes12.dex */
public final class MLPushFeedTrackExtension extends C032S {
    public static volatile MLPushFeedTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "video_play_finish", "play_time", "like", "dislike", "favourite_video", "share_video", "share_video_success", "follow", "enter_personal_detail"});

    public static MLPushFeedTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (MLPushFeedTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MLPushFeedTrackExtension();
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
        Boolean bool;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (StringsKt__StringsJVMKt.equals$default(str, "homepage_mediumvideo", false, 2, null) && Intrinsics.areEqual(aweme.getPlaySlideMethod(), "top1") && (bool = (Boolean) aweme.getOtherParam("ML_CHANNEL_IS_FROM_PUSH")) != null && bool.booleanValue()) {
            params.LIZJ(ProfileManager.VERSION, "is_from_mediumvideo_push", false, "default");
        }
    }
}
