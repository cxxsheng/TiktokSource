package com.ss.android.ugc.aweme.pinch.track;

import X.C032S;
import X.C03B7;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PinchPauseExtension extends C032S {
    public static volatile PinchPauseExtension LIZ;

    public static PinchPauseExtension LJ() {
        if (LIZ == null) {
            synchronized (PinchPauseExtension.class) {
                if (LIZ == null) {
                    LIZ = new PinchPauseExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return Intrinsics.areEqual(eventName, "video_play_pause");
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (aweme.getVideo() != null) {
            params.LIZJ(String.valueOf(r0.getDuration() / 1000), "item_duration", false, "default");
        }
    }
}
