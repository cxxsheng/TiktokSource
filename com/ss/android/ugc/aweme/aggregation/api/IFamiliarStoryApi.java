package com.ss.android.ugc.aweme.aggregation.api;

import com.ss.android.ugc.aweme.familiar.feed.api.story.model.FamiliarStoryGuideInfoResponse;
import com.ss.android.ugc.aweme.familiar.feed.api.story.model.FamiliarStoryGuideInfoSettingsResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface IFamiliarStoryApi {
    @GET("/aweme/v1/familiar/story/guide/info/")
    Observable<FamiliarStoryGuideInfoResponse> fetchFamiliarStoryGuideInfo(@Header("x-tt-request-tag") String str);

    @GET("aweme/v1/familiar/story/modal/config/")
    Observable<FamiliarStoryGuideInfoSettingsResponse> fetchStoryGuideInfoSettings(@Header("x-tt-request-tag") String str, @Query("need_share_action_recommend_order") boolean z);
}
