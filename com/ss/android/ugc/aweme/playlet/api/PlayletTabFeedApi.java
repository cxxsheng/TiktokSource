package com.ss.android.ugc.aweme.playlet.api;

import X.C103Z;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.playlet.model.PlayletDesktopListResponse;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

/* loaded from: classes33.dex */
public interface PlayletTabFeedApi {
    public static final C103Z LIZ = C103Z.LIZ;

    @GET
    Observable<FeedItemList> getPlayletApi(@Url String str, @QueryMap Map<String, String> map, @Header("x-tt-request-tag") String str2, @Query("force_insert_source") String str3, @Query("page_name") String str4);

    @GET("/aweme/v1/series/desktop/list/")
    Observable<PlayletDesktopListResponse> getPlayletDesktopList(@Query("cursor") long j, @Query("count") int i, @Query("data_type") int i2, @Query("widget_install_time") long j2, @Query("need_his") int i3);

    @GET("/aweme/v1/series/aweme/feed/")
    Observable<FeedItemList> getTestPlayletApi(@Query("offset") int i, @Query("count") int i2, @Query("insert_aweme_id_list") String str, @Query("force_insert_source") String str2, @Query("page_name") String str3);
}
