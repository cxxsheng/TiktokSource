package com.ss.android.ugc.aweme.closefriends.feed.track;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.C21629519e6;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MomentFeedPanelTrackExtension extends C032S {
    public static volatile MomentFeedPanelTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play_finish", "video_play", "play_time"});

    public static MomentFeedPanelTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (MomentFeedPanelTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MomentFeedPanelTrackExtension();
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
        String str2;
        String string;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (!C21629519e6.LJIL(aweme)) {
            return;
        }
        if (!C21629519e6.LJJJJLL(aweme)) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        C1068800doJ.LIZ(params, "is_host", str2, InterfaceC1992507kW.LIZ);
        C1068800doJ.LIZ(params, "moment_type", C21629519e6.LJI(aweme), InterfaceC1992507kW.LIZ);
        if (Intrinsics.areEqual(eventName, "play_time")) {
            if (Intrinsics.areEqual(str, "homepage_familiar")) {
                C1068800doJ.LIZ(params, "is_mask", "0", InterfaceC1992507kW.LIZ);
            }
            User author = aweme.getAuthor();
            if (author != null) {
                string = Integer.valueOf(author.getFollowStatus()).toString();
            } else {
                string = null;
            }
            C1068800doJ.LIZ(params, "relation_tag", string, InterfaceC1992507kW.LIZ);
        }
    }
}
