package com.ss.android.ugc.aweme.comment.api;

import X.C1053250dPE;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes18.dex */
public interface CommentPermissionApi {
    public static final C1053250dPE LIZ = C1053250dPE.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/comment/update_permission/")
    Observable<BaseResponse> updatePermission(@Field("aweme_id") String str, @Field("comment_permission_status") int i);
}
