package com.ss.android.ugc.aweme.profile.api;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.SafeInfoNoticeMsgResponse;
import io.reactivex.Single;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* loaded from: classes45.dex */
public interface UsedPhoneApi {
    @FormUrlEncoded
    @POST("/safe_info/user/confirm/notice/")
    Single<BaseResponse> confirmSafeInfoNotice(@Field("notice_id") long j, @Field("notice_type") String str, @Field("notice_tag") String str2, @Field("behavior") String str3);

    @GET("/safe_info/user/message/notice/")
    Single<SafeInfoNoticeMsgResponse> safeInfoNoticeMsg();

    @FormUrlEncoded
    @POST("/safe_info/user/confirm/mno_mobile/")
    Single<BaseResponse> usedPhoneConfirm(@Field("is_mine") boolean z);
}
