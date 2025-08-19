package com.ss.android.ugc.aweme.profile.api;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes.dex */
public interface ProfileEditServiceCardApi {
    @FormUrlEncoded
    @POST("/aweme/v1/user/service_cards/")
    Observable<BaseResponse> commitEditServiceCardMsg(@Field("service_cards_display") String str, @Field("service_cards_hide") String str2);
}
