package com.ss.android.ugc.aweme.socialnotice.api;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface PushSettingsApiManager$PushUserSettingsApi {
    @FormUrlEncoded
    @POST("https://aweme.snssdk.com/aweme/v1/user/set/settings/")
    ListenableFuture<BaseResponse> setItem(@Field("field") String str, @Field("value") int i);

    @FormUrlEncoded
    @POST("https://aweme.snssdk.com/aweme/v1/user/set/settings/")
    Observable<BaseResponse> setItemObservable(@Field("field") String str, @Field("value") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/user/set/popup-settings/")
    Observable<BaseResponse> setPopupSetting(@Field("field") String str, @Field("value") int i, @Field("notice_ids") String str2);
}
