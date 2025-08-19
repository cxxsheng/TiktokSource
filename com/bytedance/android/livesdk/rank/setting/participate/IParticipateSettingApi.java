package com.bytedance.android.livesdk.rank.setting.participate;

import X.AbstractC19783912Ly;
import X.C12M5;
import com.bytedance.android.livesdk.rank.setting.participate.model.ParticipateSettingModel;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes27.dex */
public interface IParticipateSettingApi {
    @GET("/webcast/ranklist/get_ranklists_status/")
    Observable<C12M5<ParticipateSettingModel>> getStatusList(@Query("room_id") long j, @Query("anchor_id") long j2, @Query("anchor_open_id") String str);

    @FormUrlEncoded
    @POST("/webcast/ranklist/update_ranklist_status/")
    Observable<AbstractC19783912Ly> updateStatus(@Field("room_id") long j, @Field("anchor_id") long j2, @Field("anchor_open_id") String str, @Field("ranklist_name") String str2, @Field("status") int i);
}
