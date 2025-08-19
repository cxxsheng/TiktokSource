package com.ss.android.ugc.aweme.feed.statistics;

import X.C032S;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FamiliarFeedVideoPlayMobExtension extends C032S {
    public static volatile FamiliarFeedVideoPlayMobExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "video_play_finish"});

    public static FamiliarFeedVideoPlayMobExtension LJ() {
        if (LIZIZ == null) {
            synchronized (FamiliarFeedVideoPlayMobExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FamiliarFeedVideoPlayMobExtension();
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0166  */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    @Override // X.C032S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r9, X.C03B7 r10, com.ss.android.ugc.aweme.feed.model.Aweme r11, java.lang.String r12, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r13) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.statistics.FamiliarFeedVideoPlayMobExtension.LIZLLL(java.lang.String, X.03B7, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder):void");
    }
}
