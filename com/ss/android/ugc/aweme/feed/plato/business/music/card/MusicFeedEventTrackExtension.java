package com.ss.android.ugc.aweme.feed.plato.business.music.card;

import X.C032S;
import X.C03AH;
import X.C03B7;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class MusicFeedEventTrackExtension extends C032S {
    public static volatile MusicFeedEventTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "favourite_video", "favourite_song", "video_play_finish", UGCMonitor.EVENT_COMMENT, "post_comment", "click_comment_button", "like", "share", "share_video", "follow", "enter_personal_detail", "enter_music_detail", "dislike", "play_time"});

    public static MusicFeedEventTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (MusicFeedEventTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MusicFeedEventTrackExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.C032S
    public final void LIZJ(String eventName, C03B7 params, C03AH contextGetter) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        try {
            JSONObject videoTagsV2Json = aweme.getVideoTagsV2Json();
            if (videoTagsV2Json != null && (jSONObjectOptJSONObject = videoTagsV2Json.optJSONObject("level3")) != null && (strOptString = jSONObjectOptJSONObject.optString("tag_id")) != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                params.LIZJ(strOptString, "music_tag_id", true, "default");
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.mu.car.mus57", "apfeep", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
