package com.ss.android.ugc.aweme.im.face2face.group.api;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;

/* loaded from: classes24.dex */
public interface F2fGroupApi {
    @POST("/aweme/v4/f2f/group/enter/")
    Observable<F2fEnterGroupResponse> enterGroup(@Body JsonObject jsonObject);

    @POST("/aweme/v4/f2f/group/get/")
    Observable<F2fGroupUserResponse> fetchPreEnterGroupUser(@Body JsonObject jsonObject);

    @POST("/aweme/v4/f2f/group/remove/")
    Observable<BaseResponse> removeFromPreEnter(@Body JsonObject jsonObject);

    @POST("/aweme/v4/f2f/group/verify/")
    Observable<F2fCommandVerifyResponse> verifyCommand(@Body JsonObject jsonObject);
}
