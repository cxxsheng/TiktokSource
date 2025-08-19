package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed;

import X.C032S;
import X.C03B7;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImMsgPost;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class IMMsgPostFeedExtendTrackExtension extends C032S {
    public static volatile IMMsgPostFeedExtendTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "play_time", "video_play_finish"});

    public static IMMsgPostFeedExtendTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (IMMsgPostFeedExtendTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new IMMsgPostFeedExtendTrackExtension();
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
        ImMsgPost imMsgPost = aweme.imMsgPost;
        if (imMsgPost != null && imMsgPost.actionType == 5) {
            params.LIZJ("hamlet", "params_for_special", false, "default");
            params.LIZJ(ProfileManager.VERSION, "is_pet_ai_msg_publish", false, "default");
        }
    }
}
