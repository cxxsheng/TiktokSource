package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cast;

import com.bytedance.retrofit2.Call;
import com.ss.android.ugc.aweme.lvideo.AwemeListResp;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface CastLongVideoPlusApi {
    @GET("/aweme/v1/long/video/aweme/list")
    Call<AwemeListResp> queryAwemeList(@Query("album_id") String str, @Query("series_id") String str2, @Query("cursor") int i, @Query("count") int i2);
}
