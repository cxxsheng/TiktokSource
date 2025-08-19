package com.ss.android.ugc.aweme.goldbooster.api;

import X.C1038503v2;
import X.C1139710feg;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import retrofit2.http.Body;

/* loaded from: classes19.dex */
public interface PolarisRequest {
    @POST("/luckycat/activity/i/api/v1/i/invite/ack_invite/")
    Observable<C1139710feg<C1038503v2>> ackInvite(@Body JsonObject jsonObject);
}
