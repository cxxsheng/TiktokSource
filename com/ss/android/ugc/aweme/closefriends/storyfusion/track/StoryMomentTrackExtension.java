package com.ss.android.ugc.aweme.closefriends.storyfusion.track;

import X.C032S;
import X.C03AH;
import X.C03B7;
import X.C03CW;
import X.C1068800doJ;
import X.C1994307ko;
import X.C21629519e6;
import X.C562730LvQ;
import X.InterfaceC1659530tB6;
import X.InterfaceC1992507kW;
import android.app.Activity;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.SocialExtentionsKt;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StoryMomentTrackExtension extends C032S {
    public static volatile StoryMomentTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "like", "like_cancel", "like_comment", "click_comment_button", "favourite_video", "share_video", "post_reply_comment", "favourite_video", "send_message", "send_message_response", "post_comment", "story_send_message", "enter_personal_detail", "share_video"});

    public static StoryMomentTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (StoryMomentTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new StoryMomentTrackExtension();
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
    public final void LIZJ(String eventName, C03B7 params, C03AH contextGetter) {
        Aweme aweme;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        super.LIZJ(eventName, params, contextGetter);
        int iHashCode = eventName.hashCode();
        if (iHashCode != -1348026953) {
            if (iHashCode != 409478171) {
                if (iHashCode != 583135403 || !eventName.equals("post_reply_comment")) {
                    return;
                }
            } else {
                if (!eventName.equals("share_video")) {
                    return;
                }
                C03CW c03cw = (C03CW) contextGetter.get(C03CW.class);
                if (c03cw != null && (aweme2 = c03cw.LIZ) != null) {
                    C1068800doJ.LIZ(params, "is_moment", SocialExtentionsKt.LIZIZ(Boolean.valueOf(C21629519e6.LJJIL(aweme2))), InterfaceC1992507kW.LIZ);
                }
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    return;
                }
                C1994307ko.b.getClass();
                FeedParam feedParamLIZ = C562730LvQ.LIZ(topActivity);
                if (!Intrinsics.areEqual(feedParamLIZ.getEventType(), "close_friends_moment")) {
                    return;
                }
                C1068800doJ.LIZ(params, "moment_enter_from", feedParamLIZ.getEnterFrom(), InterfaceC1992507kW.LIZ);
                return;
            }
        } else if (!eventName.equals("like_comment")) {
            return;
        }
        C03CW c03cw2 = (C03CW) contextGetter.get(C03CW.class);
        if (c03cw2 != null && (aweme = c03cw2.LIZ) != null) {
            C1068800doJ.LIZ(params, "is_moment", SocialExtentionsKt.LIZIZ(Boolean.valueOf(C21629519e6.LJJIL(aweme))), InterfaceC1992507kW.LIZ);
        }
        Activity topActivity2 = ActivityStack.getTopActivity();
        C562730LvQ c562730LvQ = C1994307ko.b;
        Intrinsics.checkNotNull(topActivity2);
        c562730LvQ.getClass();
        C1068800doJ.LIZ(params, "enter_moment_feed_method", C562730LvQ.LIZ(topActivity2).getEnterFrom(), InterfaceC1992507kW.LIZ);
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        String enterFrom;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedParam feedParamP;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        FeedParam feedParamP2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        C1068800doJ.LIZ(params, "is_moment", SocialExtentionsKt.LIZIZ(Boolean.valueOf(C21629519e6.LJJIL(aweme))), InterfaceC1992507kW.LIZ);
        if (Intrinsics.areEqual(str, "close_friends_moment")) {
            VideoItemParams videoItemParams = feedViewHolder.getVideoItemParams();
            String enterFrom2 = null;
            if (videoItemParams != null && (interfaceC1659530tB62 = videoItemParams.mFeedContext) != null && (feedParamP2 = interfaceC1659530tB62.getFeedParamP()) != null) {
                enterFrom = feedParamP2.getEnterFrom();
            } else {
                enterFrom = null;
            }
            C1068800doJ.LIZ(params, "enter_moment_feed_method", enterFrom, InterfaceC1992507kW.LIZ);
            switch (eventName.hashCode()) {
                case -1617968008:
                    if (!eventName.equals("video_play")) {
                        return;
                    }
                    break;
                case -1330248535:
                    if (!eventName.equals("click_comment_button")) {
                        return;
                    }
                    break;
                case -877275814:
                    if (!eventName.equals("story_send_message")) {
                        return;
                    }
                    break;
                case -624136624:
                    if (!eventName.equals("send_message")) {
                        return;
                    }
                    break;
                case -405326491:
                    if (!eventName.equals("favourite_video")) {
                        return;
                    }
                    break;
                case 3321751:
                    if (!eventName.equals("like")) {
                        return;
                    }
                    break;
                case 409478171:
                    if (!eventName.equals("share_video")) {
                        return;
                    }
                    break;
                case 1190532130:
                    if (!eventName.equals("like_cancel")) {
                        return;
                    }
                    break;
                case 1633612112:
                    if (!eventName.equals("send_message_response")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            VideoItemParams videoItemParams2 = feedViewHolder.getVideoItemParams();
            if (videoItemParams2 != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null && (feedParamP = interfaceC1659530tB6.getFeedParamP()) != null) {
                enterFrom2 = feedParamP.getEnterFrom();
            }
            C1068800doJ.LIZ(params, "moment_enter_from", enterFrom2, InterfaceC1992507kW.LIZ);
        }
    }
}
