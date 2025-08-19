package com.ss.android.ugc.aweme.ad.feed.lynx.api;

import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes40.dex */
public interface LightFeedbackApi {
    @FormUrlEncoded
    @POST("/api/ad/v1/dislike/")
    Observable<BaseResponse> postAdDislike(@FieldMap Map<String, Object> map, @Query("feedback_type") int i);
}
