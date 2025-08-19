package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C15KD;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes38.dex */
public interface UserSettingApi {
    public static final C15KD LIZ = C15KD.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/user/set/settings/")
    Observable<BaseResponse> setItem(@Field("field") String str, @Field("value") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/user/set/settings/")
    Observable<BaseResponse> setItem(@Field("field") String str, @Field("value") int i, @Field("use_new_push_settings") int i2);
}
