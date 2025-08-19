package com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.api;

import com.ss.android.ugc.aweme.im.service.model.ProfileCardInfoResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* loaded from: classes38.dex */
public interface ProfileCardInfoApi {
    @GET("/aweme/v1/familiar/profile/card/info/")
    Observable<ProfileCardInfoResponse> getProfileCardInfo(@Header("x-tt-request-tag") String str, @Query("enter_source") String str2, @Query("info_type") int i, @Query("to_user_id") Long l, @Query("to_sec_uid") String str3, @Query("conv_short_id") Long l2, @Query("conv_id") String str4);
}
