package com.ss.android.ugc.aweme.story.feed.api;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public final class StoryStatsApi {
    public static final IRetrofit LIZ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://aweme.snssdk.com");

    public interface RealApi {
        @FormUrlEncoded
        @POST("https://aweme.snssdk.com/aweme/v1/story/stats/")
        Observable<BaseResponse> awemeStatsReport(@Field("item_id") String str, @Field("share_delta") int i, @Field("play_delta") int i2, @Field("source") int i3, @Field("r_type") int i4);
    }

    public static Observable LIZ() {
        return ((RealApi) LIZ.create(RealApi.class)).awemeStatsReport(null, 0, 1, 0, 0);
    }
}
