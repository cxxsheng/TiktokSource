package com.ss.android.ugc.aweme.profile.clonex;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.UserResponse;
import io.reactivex.Observable;

/* loaded from: classes22.dex */
public interface ICloneXApi {
    @FormUrlEncoded
    @POST("/aweme/v1/virtual/character/close/emotion/")
    Observable<BaseResponse> closeEmotion(@Field("version") int i);

    @GET("/aweme/v1/user/profile/self/")
    Observable<UserResponse> getProfileUserSelf(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("source") String str3);

    @GET("/aweme/v1/virtual/character/state/")
    Call<VirtualStateResponse> searchVirtualState(@Query("avatar_id") String str, @Query("version") int i);
}
