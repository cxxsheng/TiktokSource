package com.ss.android.ugc.aweme.follow.guide.scene;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes.dex */
public interface IUGFollowGuideInterface {
    @GET("/aweme/v2/ug/follow_guide/freq_check/")
    Call<UgFollowGuideFreqResponse> getUgFollowGuideFreq(@Query("author_id") String str, @Query("guide_tag") String str2);

    @FormUrlEncoded
    @POST("/aweme/v2/ug/follow_guide/show/")
    Call<BaseResponse> reportUgFollowGuideShow(@Field("author_id") String str, @Field("guide_tag") String str2);
}
