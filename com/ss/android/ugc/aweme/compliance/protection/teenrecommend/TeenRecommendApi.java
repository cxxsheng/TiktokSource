package com.ss.android.ugc.aweme.compliance.protection.teenrecommend;

import X.C1315860kEn;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes22.dex */
public interface TeenRecommendApi {
    public static final C1315860kEn LIZ = C1315860kEn.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/teen/recommend/report/")
    Observable<BaseResponse> teenRecommendReport(@Field("item_id") long j, @Field("role_type") int i, @Field("enter_from") int i2);
}
