package com.ss.android.ugc.aweme.feed.search_ai;

import X.C032S;
import X.C03B7;
import X.C1067260dlp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.search.ISearchService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SearchAiOriginalTrackExtension extends C032S {
    public static volatile SearchAiOriginalTrackExtension LIZ;

    public static SearchAiOriginalTrackExtension LJ() {
        if (LIZ == null) {
            synchronized (SearchAiOriginalTrackExtension.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiOriginalTrackExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (!Intrinsics.areEqual(eventName, "video_play") && !Intrinsics.areEqual(eventName, "play_time") && !Intrinsics.areEqual(eventName, "like") && !Intrinsics.areEqual(eventName, "like_cancel") && !Intrinsics.areEqual(eventName, "favourite_video") && !Intrinsics.areEqual(eventName, "cancel_favourite_video") && !Intrinsics.areEqual(eventName, "share_video") && !Intrinsics.areEqual(eventName, "share_video_success") && !Intrinsics.areEqual(eventName, "click_comment_button") && !Intrinsics.areEqual(eventName, "post_comment") && !Intrinsics.areEqual(eventName, "post_comment_finish")) {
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
        if (C1067260dlp.LIZ()) {
            try {
                ISearchService iSearchService = (ISearchService) AsyncService.Companion.from(ISearchService.class).ensureReady();
                if (iSearchService != null && iSearchService.LJLLLLLL(aweme)) {
                    params.LIZJ("ai_chat_original_feed_page", "page_name", false, "default");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.search_ai.SearchAiOriginalTrackExtension", "apfeep", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(e.getMessage());
            }
        }
    }
}
