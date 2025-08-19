package com.ss.android.ugc.aweme.lvideo.theater.newui.feed;

import X.C1700970uFw;
import com.ss.android.ugc.aweme.lvideo.AwemeListResp;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes28.dex */
public interface TheaterFeedApi {
    public static final C1700970uFw LIZ = C1700970uFw.LIZ;

    @GET("/aweme/v1/long/video/aweme/list")
    Observable<AwemeListResp> queryAwemeList(@Query("album_id") String str, @Query("cursor") int i, @Query("count") int i2, @Query("request_source") String str2);

    @GET("/aweme/v1/long/video/ent/aweme_list/")
    Observable<TheaterFeedResponse> requestSingleColumnData(@Query("enter_scene") int i, @Query("offset") int i2, @Query("previous_page") String str, @Query("enter_method") String str2, @Query("aweme_ids") String str3, @Query("album_ids") String str4, @Query("episode_id") String str5, @Query("request_params") String str6, @Query(MiPushMessage.KEY_EXTRA) String str7, @Query("forbid_load_more") Boolean bool);
}
