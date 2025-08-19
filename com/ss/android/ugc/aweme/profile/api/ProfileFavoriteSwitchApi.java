package com.ss.android.ugc.aweme.profile.api;

import X.C821000W2l;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes13.dex */
public interface ProfileFavoriteSwitchApi {
    public static final C821000W2l LIZ = C821000W2l.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/user/set/settings/")
    Observable<BaseResponse> switchFavoriteListOpen(@Field("field") String str, @Field("value") int i);
}
