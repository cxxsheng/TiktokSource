package com.ss.android.ugc.aweme.feed.cache.xiaoyi.follow;

import X.C19923012qX;
import com.bytedance.retrofit2.Call;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

/* loaded from: classes36.dex */
public interface DonationDataApi {
    public static final C19923012qX LIZ = C19923012qX.LIZ;

    @GET("/aweme/v1/user/often_watch/card/")
    Call<OftenWatchCard> getFollowFeedListNew(@QueryMap Map<String, String> map);
}
