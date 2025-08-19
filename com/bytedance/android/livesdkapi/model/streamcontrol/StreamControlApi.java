package com.bytedance.android.livesdkapi.model.streamcontrol;

import X.C1531405sL;
import X.C390501Wy;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;

/* loaded from: classes16.dex */
public interface StreamControlApi {
    @FormUrlEncoded
    @POST("/webcast/room/stream_control/")
    Call<C390501Wy<C1531405sL>> requestStreamControl(@Field("room_id") long j, @Field("stream_id") long j2, @Field("callback_params") String str);
}
