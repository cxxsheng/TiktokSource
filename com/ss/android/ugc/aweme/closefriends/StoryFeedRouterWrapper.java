package com.ss.android.ugc.aweme.closefriends;

import X.C1149180ftx;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.story.StoryFeedPageParam;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS130S0101000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class StoryFeedRouterWrapper {
    public static final /* synthetic */ int LIZ = 0;

    public static StoryFeedPageParam LIZ(MomentFeedPageParam enterParams) {
        int i;
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        StoryFeedPageParam storyFeedPageParam = enterParams.getStoryFeedPageParam();
        if (storyFeedPageParam != null) {
            return storyFeedPageParam;
        }
        if (SetsKt__SetsKt.setOf((Object[]) new String[]{"notification_notice_circle", "notification_notice_color_ring", "message_cell_circle", "chat_circle", "message_search_contact_person", "message_search_more_chat", "message_search_chat_record", "message_recent_search"}).contains(enterParams.getEnterFrom())) {
            i = 3;
        } else if (SetsKt__SetsKt.setOf((Object[]) new String[]{"message_circle", "close_friends_invitation", "close_friends_accepttance", "my_notes_cell", "others_notes_cell"}).contains(enterParams.getEnterFrom())) {
            i = 2;
        } else if (Intrinsics.areEqual(enterParams.getEnterFrom(), "widget")) {
            i = 4;
        } else {
            i = 1;
        }
        return C1149180ftx.LIZ(new ALambdaS130S0101000_29(enterParams, i, 0));
    }
}
