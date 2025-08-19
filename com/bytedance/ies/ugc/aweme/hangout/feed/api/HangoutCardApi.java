package com.bytedance.ies.ugc.aweme.hangout.feed.api;

import com.bytedance.ies.ugc.aweme.hangout.feed.bean.CardListResponse;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;

/* loaded from: classes2.dex */
public final class HangoutCardApi {
    public static final RealApi LIZ = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RealApi.class);

    public interface RealApi {
        @GET("/aweme/v1/wanna/card/")
        ListenableFuture<CardListResponse> getCardsFuture(@QueryMap Map<String, Object> map);

        @FormUrlEncoded
        @POST("/aweme/v1/wanna/card/record/")
        Observable<BaseResponse> recordCard(@FieldMap Map<String, Object> map);
    }
}
