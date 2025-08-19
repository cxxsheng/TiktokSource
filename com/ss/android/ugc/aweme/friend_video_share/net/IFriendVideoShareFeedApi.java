package com.ss.android.ugc.aweme.friend_video_share.net;

import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;

/* loaded from: classes2.dex */
public interface IFriendVideoShareFeedApi {
    @GET("/aweme/v2/luckycat/friend_video_share/inner_feed")
    Object getFeed(Continuation<? super FeedItemList> continuation);
}
