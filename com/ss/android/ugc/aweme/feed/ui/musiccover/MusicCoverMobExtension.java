package com.ss.android.ugc.aweme.feed.ui.musiccover;

import X.C032S;
import X.C03B7;
import X.C1025120cfr;
import X.C1328480kZ9;
import X.C1347950l4Y;
import X.InterfaceC861003Hx;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MusicCoverMobExtension extends C032S {
    public static volatile MusicCoverMobExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"like", "video_play_finish"});

    public static MusicCoverMobExtension LJ() {
        if (LIZIZ == null) {
            synchronized (MusicCoverMobExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MusicCoverMobExtension();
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
        C1025120cfr c1025120cfr;
        InterfaceC861003Hx interfaceC861003Hx;
        Boolean boolValueOf;
        Object obj;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        VideoItemParams videoItemParams = feedViewHolder.getVideoItemParams();
        boolean z = C1347950l4Y.LJJI;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (interfaceC861003Hx = (InterfaceC861003Hx) C1328480kZ9.LIZ(c1025120cfr).getAbility(InterfaceC861003Hx.class)) != null && (boolValueOf = Boolean.valueOf(interfaceC861003Hx.LLILZLL())) != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            String str2 = ProfileManager.VERSION;
            if (!zBooleanValue) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            params.LIZJ(obj, "is_music_cover_rotate", false, "default");
            if (!z) {
                str2 = "0";
            }
            params.LIZJ(str2, "is_music_cover_in_opengl", false, "default");
        }
    }
}
