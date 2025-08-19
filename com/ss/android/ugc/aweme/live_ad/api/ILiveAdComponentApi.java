package com.ss.android.ugc.aweme.live_ad.api;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdComponentResp;
import io.reactivex.Observable;

/* loaded from: classes40.dex */
public interface ILiveAdComponentApi {
    @FormUrlEncoded
    @POST("/api/ad/v1/live_cmm/")
    Observable<LiveAdComponentResp> requestLiveAdComponent(@Field("from") String str, @Field("room_id") long j, @Field("action_extra") String str2, @Field("component_extra") String str3, @Field("nature_req_id") String str4);

    @FormUrlEncoded
    @POST("/api/ad/v1/live_cmm/")
    Call<String> requestLiveAdComponentNew(@Field("from") String str, @Field("room_id") long j, @Field("action_extra") String str2, @Field("component_extra") String str3, @Field("nature_req_id") String str4);
}
