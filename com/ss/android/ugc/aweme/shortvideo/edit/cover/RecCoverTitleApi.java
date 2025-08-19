package com.ss.android.ugc.aweme.shortvideo.edit.cover;

import X.C1358690lLs;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes24.dex */
public interface RecCoverTitleApi {
    @GET("/aweme/v1/post/recommend/")
    Observable<C1358690lLs> getRecommendTitle(@Query("creation_id") String str, @Query("type") int i, @Query("zip_uri") String str2, @Query("PostRecommendExtraStruct") String str3);
}
