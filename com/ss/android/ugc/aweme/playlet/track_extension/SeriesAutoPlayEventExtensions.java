package com.ss.android.ugc.aweme.playlet.track_extension;

import X.C032S;
import X.C03AH;
import X.C03B7;
import X.C8200032d;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SeriesAutoPlayEventExtensions extends C032S {
    public static volatile SeriesAutoPlayEventExtensions LIZJ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "play_time", "video_play_finish", "like", "follow", "dislike", "favourite_video", "share_video", "click_comment_button", "post_comment", "enter_personal_detail"});
    public C8200032d LIZIZ;

    public static SeriesAutoPlayEventExtensions LJ() {
        if (LIZJ == null) {
            synchronized (SeriesAutoPlayEventExtensions.class) {
                if (LIZJ == null) {
                    LIZJ = new SeriesAutoPlayEventExtensions();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    @Override // X.C032S
    public final void LIZJ(String eventName, C03B7 params, C03AH contextGetter) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        super.LIZJ(eventName, params, contextGetter);
        if (Intrinsics.areEqual(eventName, "play_time") || Intrinsics.areEqual(eventName, "video_play")) {
            this.LIZIZ = (C8200032d) contextGetter.get(C8200032d.class);
        }
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        C8200032d c8200032d = this.LIZIZ;
        if (c8200032d != null && (aweme2 = c8200032d.LIZ) != null) {
            aweme = aweme2;
        }
        if (aweme.isSeriesAweme()) {
            params.LIZJ(aweme.getPlaySlideMethod(), "play_video_method", false, "default");
        }
    }
}
