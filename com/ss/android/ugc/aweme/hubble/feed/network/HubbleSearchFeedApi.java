package com.ss.android.ugc.aweme.hubble.feed.network;

import X.C1224760hrr;
import X.C778010UXc;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes20.dex */
public interface HubbleSearchFeedApi {
    public static final C1224760hrr LIZ = C1224760hrr.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/search/page_feed/stats/")
    Call<C778010UXc> getMobShowStats(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/aweme/v1/search/page_feed/feed/")
    Call<PageC2FeedResponse> getPageFeed(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/aweme/v1/search/page_feed/feed/")
    Observable<PageC2FeedResponse> getPageFeedV2(@FieldMap Map<String, Object> map);
}
