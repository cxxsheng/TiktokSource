package com.bytedance.android.shopping.anchorv3.guessulike.api;

import X.C19CU;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes40.dex */
public interface GULFeedbackDislikeApi {
    public static final C19CU LIZ = C19CU.LIZ;

    @FormUrlEncoded
    @POST("https://ad.zijieapi.com/api/ad/v1/dislike/")
    Observable<CommerceBaseResponse> postGULFeedbackDislike(@Field("creative_id") String str, @Field("dislike_id[]") String str2, @Field("dislike_name") String str3, @Field("log_extra") String str4, @Field("enter_method") String str5, @Field("dislike_ad_type") String str6, @Query("feedback_type") Integer num);
}
