package com.ss.android.ugc.aweme.im.sdk.relations;

import X.C1848010y56;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes31.dex */
public interface PublicSettingApi {
    public static final C1848010y56 LIZ = C1848010y56.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/user/set/settings/")
    Observable<BaseResponse> setItem(@Field("field") String str, @Field("value") int i);
}
