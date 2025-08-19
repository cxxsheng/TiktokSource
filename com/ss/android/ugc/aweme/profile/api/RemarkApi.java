package com.ss.android.ugc.aweme.profile.api;

import bolts.Task;
import com.ss.android.ugc.aweme.profile.model.CommitRemarkNameResponse;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes33.dex */
public interface RemarkApi {
    @FormUrlEncoded
    @POST("/aweme/v1/user/contact/book/remark/name/")
    Task<CommitRemarkNameResponse> getContackBookRemarkName(@Field("user_id") String str, @Field("sec_user_id") String str2);
}
