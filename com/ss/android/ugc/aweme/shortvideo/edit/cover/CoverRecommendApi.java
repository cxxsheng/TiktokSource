package com.ss.android.ugc.aweme.shortvideo.edit.cover;

import X.C091W;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean;
import io.reactivex.Observable;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public interface CoverRecommendApi {
    @GET("/aweme/v1/cover/recommend/")
    Observable<C091W> getImageInfo(@Query("frames_zip_url") String str, @Query("frame_selection_strategy") int i);

    @GET("/aweme/mid/video/cover/recommend")
    Object getImageInfo2(@Query("cover_tos_uri") String str, @Query("video_type") int i, @Query("cover_nums") int i2, Continuation<? super RecommendCoverBean> continuation);
}
