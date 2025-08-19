package com.ss.android.ugc.aweme.favorites.api;

import X.C10G6;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public interface AwemeFeedApi {
    public static final C10G6 LIZ = C10G6.LIZ;

    @GET("/aweme/v1/aweme/listcollection/")
    Observable<FeedItemList> getAwemeCollection(@Query("cursor") long j, @Query("count") int i, @Query("collects_id") long j2, @Query("tag_name") String str);
}
