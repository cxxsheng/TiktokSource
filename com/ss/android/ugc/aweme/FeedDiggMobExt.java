package com.ss.android.ugc.aweme;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.InterfaceC1659530tB6;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedDiggMobExt extends C032S {
    public static volatile FeedDiggMobExt LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsJVMKt.setOf("like");

    public static FeedDiggMobExt LJ() {
        if (LIZIZ == null) {
            synchronized (FeedDiggMobExt.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedDiggMobExt();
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
        int scrollState;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedViewPagerContext feedViewPagerContext;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        VideoItemParams videoItemParams = feedViewHolder.getVideoItemParams();
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) != null) {
            scrollState = feedViewPagerContext.a.getViewPager().getScrollState();
        } else {
            scrollState = -1;
        }
        C1068800doJ.LIZ(params, "page_scroll_state", String.valueOf(scrollState), InterfaceC1992507kW.LIZ);
    }
}
