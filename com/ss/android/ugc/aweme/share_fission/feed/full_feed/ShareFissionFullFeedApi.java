package com.ss.android.ugc.aweme.share_fission.feed.full_feed;

import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface ShareFissionFullFeedApi {
    @GET("/aweme/v2/taskpage/share_fission/inner_feed")
    Observable<FeedItemList> requestShareFissionFeed(@Query("aweme_id") String str);
}
