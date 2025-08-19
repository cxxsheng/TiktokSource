package com.ss.android.ugc.aweme.ml.video.channel.pad.v2.mob;

import X.C032S;
import X.C03AH;
import X.C03B7;
import X.C03CW;
import X.C1068800doJ;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PadMLFeedMobExtension extends C032S {
    public static volatile PadMLFeedMobExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "video_play_finish", "play_time", "like", "like_cancel", "follow", "enter_personal_detail", "post_comment", "click_comment_button", "favourite_video", "share_video_success", "dislike", "dislike_cancel"});

    public static PadMLFeedMobExtension LJ() {
        if (LIZIZ == null) {
            synchronized (PadMLFeedMobExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PadMLFeedMobExtension();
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
    public final void LIZJ(String eventName, C03B7 params, C03AH contextGetter) {
        C03CW c03cw;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        if (LIZIZ(eventName) && (c03cw = (C03CW) contextGetter.get(C03CW.class)) != null && Intrinsics.areEqual(c03cw.LIZIZ, "homepage_mediumvideo_feed")) {
            for (Map.Entry entry : ((LinkedHashMap) MLVideoCommonMobExtentionsKt.LJFF(c03cw.LIZ, "homepage_mediumvideo")).entrySet()) {
                C1068800doJ.LIZ(params, (String) entry.getKey(), (String) entry.getValue(), InterfaceC1992507kW.LIZ);
            }
        }
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (Intrinsics.areEqual(str, "homepage_mediumvideo_feed")) {
            for (Map.Entry entry : ((LinkedHashMap) MLVideoCommonMobExtentionsKt.LJFF(aweme, "homepage_mediumvideo")).entrySet()) {
                C1068800doJ.LIZ(params, (String) entry.getKey(), (String) entry.getValue(), InterfaceC1992507kW.LIZ);
            }
        }
    }
}
