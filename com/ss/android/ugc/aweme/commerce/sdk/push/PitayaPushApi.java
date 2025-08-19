package com.ss.android.ugc.aweme.commerce.sdk.push;

import X.C0NCW;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes19.dex */
public interface PitayaPushApi {
    public static final C0NCW LIZ = C0NCW.LIZ;

    @FormUrlEncoded
    @POST("/aweme_lite/growth/apply_prize")
    Observable<BaseResponse> ptayaPush(@Field("scenes") String str);
}
