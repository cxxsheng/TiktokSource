package com.ss.android.ugc.aweme.exifpermission;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes45.dex */
public interface ScanPermissionSettingApi$Api {
    @FormUrlEncoded
    @POST("/aweme/v1/user/set/settings/")
    Observable<BaseResponse> setSetting(@Field("field") String str, @Field("value") int i);
}
