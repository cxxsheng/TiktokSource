package com.ss.android.ugc.aweme.commercialize;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import retrofit2.http.Field;

/* loaded from: classes2.dex */
public final class AdEffectFetchCouponApi {
    public static final RealApi LIZ = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);

    public interface RealApi {
        @FormUrlEncoded
        @POST("/ad/mission/openapi/activity/award")
        ListenableFuture<BaseResponse> fetchCoupon(@Field("award_method") int i, @Field("award_id") String str, @Field("award_type") int i2, @Field("activity_id") String str2, @Field("scene_id") String str3);
    }
}
