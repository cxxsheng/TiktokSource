package com.ss.android.ugc.aweme.closefriends.moment.api;

import X.C410850Fx2;
import com.bytedance.retrofit2.http.Field;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface CfFeedSettingsApi {
    public static final C410850Fx2 LIZ = C410850Fx2.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/cf/feed/set/settings/")
    Observable<BaseResponse> setItem(@Field("field") String str, @Field("value") int i, @Field("extra_value") String str2);
}
