package com.ss.android.ugc.aweme.sticker.api;

import X.C946510ad4;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.sticker.response.LiveNoticeSubscribeResponse;
import io.reactivex.Observable;
import java.util.HashMap;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

/* loaded from: classes16.dex */
public interface LiveNotice {
    public static final C946510ad4 LIZ = C946510ad4.LIZ;

    @GET("/webcast/anchor_appointment/subscribe_count/")
    Observable<SubscribeCountResponse> checkNoTimeReserveNums(@Query("anchor_id") long j, @Query("start_time") long j2);

    @GET("/aweme/v1/live_preview_sticker/reservation/")
    Observable<LiveNoticeSubscribeResponse> subscribe(@Query("type") int i, @Query("live_start_time") long j, @Query("anchorID") long j2, @Query("click_type") int i2, @Query("itemID") long j3);

    @POST("/webcast/anchor_appointment/make/")
    Observable<BaseResponse> subscribeNoTime(@Query("anchor_id") long j, @Query("start_time") long j2, @Query("item_id") long j3);

    @POST("/webcast/appointment/make/")
    Observable<BaseResponse> subscribeOpt(@Query("appointment_id") long j, @Query("enter_from_merge") String str, @Query("enter_method") String str2);

    @GET("/aweme/v1/live_preview_sticker/reservation/")
    Observable<LiveNoticeSubscribeResponse> subscribeWhthParams(@Query("type") int i, @Query("live_start_time") long j, @Query("anchorID") long j2, @Query("click_type") int i2, @Query("itemID") long j3, @QueryMap HashMap<String, String> map);

    @POST("/webcast/appointment/cancel/")
    Observable<BaseResponse> unSubscribeOpt(@Query("appointment_id") Long l, @Query("enter_from_merge") String str, @Query("enter_method") String str2);
}
