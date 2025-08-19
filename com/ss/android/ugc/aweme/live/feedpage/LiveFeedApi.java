package com.ss.android.ugc.aweme.live.feedpage;

import X.C1125370fHY;
import X.C142W;
import com.bytedance.retrofit2.http.Field;
import io.reactivex.Observable;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* loaded from: classes19.dex */
public interface LiveFeedApi {
    public static final C1125370fHY LIZ = C1125370fHY.LIZ;

    @GET
    Observable<C142W> fetchLiveFeed(@Url String str);

    @FormUrlEncoded
    @POST
    Observable<C142W> fetchLiveFeedPost(@Url String str, @Field("real_time_feature_sequence") String str2);
}
