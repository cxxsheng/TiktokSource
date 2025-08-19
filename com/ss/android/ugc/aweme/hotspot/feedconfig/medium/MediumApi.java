package com.ss.android.ugc.aweme.hotspot.feedconfig.medium;

import X.C412640Fzv;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.discover.hotspot.data.HotSpotAwemes;
import io.reactivex.Single;

/* loaded from: classes22.dex */
public interface MediumApi {
    public static final C412640Fzv LIZ = C412640Fzv.LIZ;

    @GET("/aweme/v1/medium/hot/search/list/ ")
    Single<MediumSearchListResponse> getMediumSearchList(@Query("cid") String str, @Query("offset") int i, @Query("count") int i2);

    @GET("/aweme/v1/medium/hot/search/video/list/")
    Single<HotSpotAwemes> getMediumVideoList(@Query("hotword") String str, @Query("sentence_id") String str2, @Query("offset") int i, @Query("count") int i2);
}
