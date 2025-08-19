package com.ss.android.ugc.aweme.feed.plato.business.music.card;

import X.C032S;
import X.C03B7;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.ugc.aweme.MusicCardInfo;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MusicCardTrackExtension extends C032S {
    public static volatile MusicCardTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "video_play_pause", "click_progress_bar", "video_play_finish", "play_time", "post_comment", "click_more_button", "share_video", "dislike"});

    public static MusicCardTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (MusicCardTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MusicCardTrackExtension();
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
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (MusicCardExtKt.LIZIZ(aweme)) {
            MusicCardInfo musicCardInfo = aweme.musicCardInfo;
            if (musicCardInfo != null) {
                String str2 = musicCardInfo.songId;
                if (str2 != null) {
                    params.LIZJ(str2, "meta_song_id", false, "default");
                } else {
                    params.LIZJ(-2, "meta_song_id", false, "default");
                }
            } else {
                params.LIZJ(-1, "meta_song_id", false, "default");
            }
            Music music = aweme.getMusic();
            if (music != null) {
                params.LIZJ(Long.valueOf(music.getId()), "music_id", true, "default");
            }
        }
    }
}
