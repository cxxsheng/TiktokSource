package com.ss.android.ugc.aweme.social.camera.mob;

import X.C032S;
import X.C03B7;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.social.camera.service.SocialCameraFollowShootService;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SocialCameraTrackExtension extends C032S {
    public static volatile SocialCameraTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsJVMKt.setOf("video_play");

    public static SocialCameraTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (SocialCameraTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SocialCameraTrackExtension();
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
        Pair<String, String> pairLJIIJJI = SocialCameraFollowShootService.LIZ.LJIIJJI(aweme);
        params.LIZJ(pairLJIIJJI.getSecond(), pairLJIIJJI.getFirst(), false, "default");
    }
}
