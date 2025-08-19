package com.ss.android.ugc.aweme.playlet.track_extension;

import X.C032S;
import X.C03AH;
import X.C03B7;
import X.C8200032d;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SeriesTabRevisitInsertEventExtensions extends C032S {
    public static volatile SeriesTabRevisitInsertEventExtensions LIZJ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "play_time", "video_play_finish", "like", "favourite_video"});
    public C8200032d LIZIZ;

    public static SeriesTabRevisitInsertEventExtensions LJ() {
        if (LIZJ == null) {
            synchronized (SeriesTabRevisitInsertEventExtensions.class) {
                if (LIZJ == null) {
                    LIZJ = new SeriesTabRevisitInsertEventExtensions();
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
        String str2;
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
            PlayletCenterSourceHolder.INSTANCE.getClass();
            HashMap mapLIZIZ = PlayletCenterSourceHolder.LIZIZ();
            if (mapLIZIZ != null && (str2 = (String) mapLIZIZ.get("first_page")) != null && StringExtKt.isNotNullOrEmpty(str2)) {
                String seriesTabInsertType = aweme.getSeriesTabInsertType();
                if (!TextUtils.isEmpty(seriesTabInsertType)) {
                    params.LIZJ(seriesTabInsertType, "barge_in_type", false, "default");
                    params.LIZJ(ProfileManager.VERSION, "is_barge_in_playlet", false, "default");
                }
            }
        }
    }
}
