package com.ss.android.ugc.aweme.hotspot.xtab.track;

import X.C032S;
import X.C03B7;
import X.C811902za;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.xtab.common.RefreshType;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HotSpotChannelTrackExtension extends C032S {
    public static volatile HotSpotChannelTrackExtension LIZJ;
    public final Set<String> LIZ = SetsKt__SetsJVMKt.setOf("video_play");
    public final Set<String> LIZIZ = SetsKt__SetsJVMKt.setOf("homepage_trending");

    public static HotSpotChannelTrackExtension LJ() {
        if (LIZJ == null) {
            synchronized (HotSpotChannelTrackExtension.class) {
                if (LIZJ == null) {
                    LIZJ = new HotSpotChannelTrackExtension();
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
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        String aid;
        RefreshType refreshType;
        int iIndexOf;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (CollectionsKt___CollectionsKt.contains(this.LIZIZ, str) && (aid = aweme.getAid()) != null) {
            if (((ArrayList) C811902za.LIZ).contains(aid)) {
                refreshType = RefreshType.ENTER_REFRESH;
            } else if (((ArrayList) C811902za.LIZIZ).contains(aid)) {
                refreshType = RefreshType.HAND_REFRESH;
            } else {
                refreshType = RefreshType.LOAD_MORE;
            }
            if (refreshType != null) {
                params.LIZJ(refreshType.getType(), "refreshtype_trending", false, "default");
                List<? extends Aweme> list = C811902za.LIZJ;
                int i = -1;
                if (list != null && (iIndexOf = CollectionsKt___CollectionsKt.indexOf(list, aweme)) >= 0) {
                    i = iIndexOf + 1;
                }
                params.LIZJ(Integer.valueOf(i), "position_trending", false, "default");
            }
        }
    }
}
