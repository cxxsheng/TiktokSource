package com.ss.android.ugc.aweme.social.camera.mob;

import X.C03B7;
import X.C787702vg;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import com.ss.android.ugc.aweme.social.camera.service.SocialCameraFollowShootService;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SocialCameraTrackExtensions implements TrackNodeExtension {
    public static volatile SocialCameraTrackExtensions a;

    public static SocialCameraTrackExtensions LJJIIJ() {
        if (a == null) {
            synchronized (SocialCameraTrackExtensions.class) {
                if (a == null) {
                    a = new SocialCameraTrackExtensions();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension
    public final void LJIILL(C03B7 params, Aweme aweme, IFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Pair<String, String> pairLJIIJJI = SocialCameraFollowShootService.LIZ.LJIIJJI(aweme);
        params.LIZJ(pairLJIIJJI.getSecond(), pairLJIIJJI.getFirst(), false, "default");
    }
}
