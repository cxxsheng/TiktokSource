package com.ss.android.ugc.aweme.back_ground_play.helper;

import X.C032S;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class BgPlayTrackExtension extends C032S {
    public static volatile BgPlayTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play_finish", "play_time", "video_pause", "video_play_pause", "video_play"});

    public static BgPlayTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (BgPlayTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new BgPlayTrackExtension();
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

    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    @Override // X.C032S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r18, X.C03B7 r19, com.ss.android.ugc.aweme.feed.model.Aweme r20, java.lang.String r21, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r22) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.back_ground_play.helper.BgPlayTrackExtension.LIZLLL(java.lang.String, X.03B7, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder):void");
    }
}
