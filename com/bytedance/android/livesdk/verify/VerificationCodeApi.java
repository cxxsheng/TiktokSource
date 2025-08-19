package com.bytedance.android.livesdk.verify;

import X.C1451790nm2;
import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface VerificationCodeApi {
    @FormUrlEncoded
    @POST("/webcast/room/identify_status/")
    Observable<C941030aUE<Void>> reportVerificationResult(@Field("id") long j, @Field("msg_id") long j2, @Field("status") int i);

    @FormUrlEncoded
    @POST("/webcast/room/identify_code/")
    Observable<C941030aUE<C1451790nm2>> requestVerificationCode(@Field("anchor_id") String str, @Field("sec_anchor_id") String str2, @Field("room_id") long j);
}
