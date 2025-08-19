package com.ss.android.ugc.aweme.familiar.friends_story.track;

import X.C032S;
import X.C03AH;
import X.C03B7;
import X.C03CC;
import X.C1068800doJ;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowPassDiffService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FamiliarStoryFlowTrackExtension extends C032S {
    public static volatile FamiliarStoryFlowTrackExtension LIZJ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"like", "like_cancel", "video_play", "video_play_finish", "play_time", "post_comment"});
    public final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"like_comment", "click_comment_button", "enter_personal_detail", "post_reply_comment", "tap_comment", "enter_text"});

    public static FamiliarStoryFlowTrackExtension LJ() {
        if (LIZJ == null) {
            synchronized (FamiliarStoryFlowTrackExtension.class) {
                if (LIZJ == null) {
                    LIZJ = new FamiliarStoryFlowTrackExtension();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (!this.LIZ.contains(eventName) && !this.LIZIZ.contains(eventName)) {
            return false;
        }
        return true;
    }

    @Override // X.C032S
    public final void LIZJ(String eventName, C03B7 params, C03AH contextGetter) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        super.LIZJ(eventName, params, contextGetter);
        if (!this.LIZIZ.contains(eventName)) {
            return;
        }
        C1068800doJ.LIZ(params, "is_waterfall_detail", FamiliarStoryFlowPassDiffService.INSTANCE.storyFlowDetailPageMob(null, Boolean.TRUE), InterfaceC1992507kW.LIZ);
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        String str2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (!this.LIZ.contains(eventName)) {
            return;
        }
        C1068800doJ.LIZ(params, "is_waterfall_detail", C03CC.LIZIZ.LIZIZ(ObjectExtKt.tryAsFragmentActivity(feedViewHolder.getContext())), InterfaceC1992507kW.LIZ);
        if (FamiliarStoryFlowPassDiffService.INSTANCE.storyFlowPageMob(ObjectExtKt.tryAsFragmentActivity(feedViewHolder.getContext()), Boolean.FALSE)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        C1068800doJ.LIZ(params, "is_waterfall_flow", str2, InterfaceC1992507kW.LIZ);
    }
}
