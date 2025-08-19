package com.ss.android.ugc.aweme.feed.subtitle;

import X.C032S;
import X.C03B7;
import X.C23646098f;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SubtitleMobExtension extends C032S {
    public static volatile SubtitleMobExtension LIZ;

    public static SubtitleMobExtension LJ() {
        if (LIZ == null) {
            synchronized (SubtitleMobExtension.class) {
                if (LIZ == null) {
                    LIZ = new SubtitleMobExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return Intrinsics.areEqual(eventName, "play_time");
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        params.LIZJ(Integer.valueOf(C23646098f.LIZ() ? 1 : 0), "is_subtitle_open", false, "default");
        Lazy lazy = SubtitleAndTranslationMobHelper.LIZ;
        params.LIZJ(Long.valueOf(SubtitleAndTranslationMobHelper.LIZ(aweme.getAid())), "subtitle_duration", false, "default");
    }
}
