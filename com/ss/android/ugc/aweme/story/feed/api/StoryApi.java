package com.ss.android.ugc.aweme.story.feed.api;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.story.feed.model.LifeFeed;
import com.ss.android.ugc.aweme.story.feed.model.LifeOneUserModel;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes38.dex */
public final class StoryApi {
    public static final IRetrofit LIZ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://aweme.snssdk.com");
    public static final IRetrofitService LIZIZ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);

    public interface RealApi {
        @GET("/aweme/v1/life/delete/")
        Observable<BaseResponse> deleteStory(@Query("story_id") String str);

        @GET("/aweme/v1/life/story/dislike/")
        Observable<BaseResponse> dislikeUserStory(@Query("object_id") String str);

        @GET("/aweme/v1/life/feed/")
        Observable<LifeFeed> fetchLifeFeed(@Query("cursor") long j, @Query("count") int i, @Query("tab_type") int i2, @Query("insert_userid") String str);

        @GET("/aweme/v1/life/oneday/")
        Observable<LifeOneUserModel> fetchOneDayLife(@Query("max_cursor") long j, @Query("min_cursor") long j2, @Query("count") int i, @Query("story_id") String str, @Query("time_zone") String str2);

        @GET("/aweme/v1/life/user/")
        Observable<LifeOneUserModel> fetchOneUserLife(@Query("user_id") String str, @Query("max_cursor") long j, @Query("min_cursor") long j2, @Query("count") int i, @Query("time_zone") String str2, @Query("is_reverse") int i2);

        @GET("/aweme/v1/life/detail/")
        Observable<LifeOneUserModel> getStories(@Query("story_ids") String str);
    }

    public static Observable LJ() {
        return ((RealApi) LIZ.create(RealApi.class)).getStories(null);
    }

    public static Observable LIZIZ() {
        RealApi realApi = (RealApi) LIZ.create(RealApi.class);
        TextUtils.isEmpty(null);
        return realApi.fetchLifeFeed(0L, 0, 0, null);
    }

    public static Observable LIZJ() {
        return ((RealApi) LIZ.create(RealApi.class)).fetchOneDayLife(0L, 0L, 0, null, null);
    }

    public static Observable LIZLLL() {
        return ((RealApi) LIZ.create(RealApi.class)).fetchOneUserLife(null, 0L, 0L, 0, null, 0);
    }

    public static Observable<BaseResponse> LIZ(String str) {
        return ((RealApi) LIZ.create(RealApi.class)).deleteStory(str);
    }
}
