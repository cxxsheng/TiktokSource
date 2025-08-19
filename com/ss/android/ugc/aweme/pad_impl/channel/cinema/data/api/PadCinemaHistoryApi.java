package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.api;

import bolts.Task;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.response.PadCinemaLVHistoryResponse;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.response.PadCinemaSDHistoryResponse;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface PadCinemaHistoryApi {
    @GET("/none/pad/history")
    Object getPadNoneHistoryList(@Query("count") int i, @Query("from_scene") int i2, Continuation<? super PadCinemaSDHistoryResponse> continuation);

    @GET("/none/pad/history")
    Task<PadCinemaSDHistoryResponse> getPadNoneHistorySource(@Query("count") int i, @Query("from_scene") int i2);

    @GET("/aweme/v1/series/watched/list/")
    Object getPadShortDramaHistoryList(@Query("count") int i, @Query("from_scene") int i2, Continuation<? super PadCinemaSDHistoryResponse> continuation);

    @GET("/aweme/v1/series/watched/list/")
    Task<PadCinemaSDHistoryResponse> getPadShortDramaHistorySource(@Query("count") int i, @Query("from_scene") int i2);

    @GET("/aweme/v1/lvideo/query/history/")
    Object getPadTheaterHistoryList(@Query("count") int i, Continuation<? super PadCinemaLVHistoryResponse> continuation);

    @GET("/aweme/v1/lvideo/query/history/")
    Task<PadCinemaLVHistoryResponse> getPadTheaterHistorySource(@Query("count") int i);
}
