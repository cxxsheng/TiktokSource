package com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription;

import X.C205048155f;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;

/* loaded from: classes37.dex */
public interface SubscriptionBoxApi {
    @POST("/aweme/v1/im/subscription/box/delete/")
    Observable<BaseResponse> deleteBox();

    @POST("/aweme/v1/im/subscription/card/delete/")
    Observable<BaseResponse> deleteCard(@Query("card_id") String str);

    @GET("/aweme/v1/im/subscription/card/list/")
    Observable<C205048155f> getSubscriptionList(@Query("cursor") long j, @Query("req_type") int i, @Query("limit") int i2, @Query("hint_card_id") Long l, @Query("hint_receive_time") Long l2);

    @POST("/aweme/v1/im/subscription/box/mute/set/")
    Observable<BaseResponse> setMute(@Query("is_mute") boolean z);
}
