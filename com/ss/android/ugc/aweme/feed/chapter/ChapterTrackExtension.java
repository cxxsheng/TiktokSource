package com.ss.android.ugc.aweme.feed.chapter;

import X.C032S;
import X.C032U;
import X.C03B7;
import X.C1068800doJ;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ChapterTrackExtension extends C032S {
    public static volatile ChapterTrackExtension LIZ;

    public static ChapterTrackExtension LJ() {
        if (LIZ == null) {
            synchronized (ChapterTrackExtension.class) {
                if (LIZ == null) {
                    LIZ = new ChapterTrackExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (!Intrinsics.areEqual(eventName, "play_time") && !Intrinsics.areEqual(eventName, "video_play")) {
            return false;
        }
        return true;
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        boolean zAreEqual = Intrinsics.areEqual(eventName, "play_time");
        String str2 = ProfileManager.VERSION;
        if (zAreEqual && C032U.LIZ) {
            C032U.LIZ = false;
            C1068800doJ.LIZ(params, "is_frm_rec_pg_full_screen_chpt_clk", ProfileManager.VERSION, InterfaceC1992507kW.LIZ);
        }
        if (Intrinsics.areEqual(eventName, "video_play")) {
            if (C032U.LIZIZ) {
                C032U.LIZIZ = false;
            } else {
                str2 = "0";
            }
            C1068800doJ.LIZ(params, "is_share_chapter", str2, InterfaceC1992507kW.LIZ);
        }
    }
}
